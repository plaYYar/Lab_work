package lab17;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.InputEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.BorderFactory;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Текстовый редактор с фоновой автозаменой опечаток.
 * Проверка запускается по нажатию пробела и по таймеру; анализ текста идёт
 * в отдельном потоке, а изменение документа выполняется в потоке EDT.
 */
public class SpellCheckEditor extends JFrame {
    /** Словарь опечаток: неправильное слово -> правильное. */
    private static final Map<String, String> DICTIONARY = new LinkedHashMap<>();

    static {
        DICTIONARY.put("превед", "привет");
        DICTIONARY.put("програма", "программа");
        DICTIONARY.put("програму", "программу");
        DICTIONARY.put("малако", "молоко");
        DICTIONARY.put("сабака", "собака");
        DICTIONARY.put("карова", "корова");
        DICTIONARY.put("чиловек", "человек");
        DICTIONARY.put("здраствуй", "здравствуй");
        DICTIONARY.put("пожайлуста", "пожалуйста");
        DICTIONARY.put("харашо", "хорошо");
    }

    private static final Pattern WORD_PATTERN = Pattern.compile("[А-Яа-яЁёA-Za-z]+");

    private final JTextArea textArea = new JTextArea();
    private final JLabel statusLabel = new JLabel(" Готов");
    private final JFileChooser fileChooser = new JFileChooser();
    private final AtomicBoolean checkRunning = new AtomicBoolean(false);
    private final Timer autoCheckTimer = new Timer(3000, e -> startSpellCheck("таймер"));

    private Path currentFile;
    private boolean modified = false;
    private boolean loading = false;

    public SpellCheckEditor() {
        super("Текстовый редактор с проверкой орфографии");
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                exit();
            }
        });
        setSize(800, 600);
        setLocationRelativeTo(null);

        textArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        statusLabel.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
        add(statusLabel, BorderLayout.SOUTH);

        textArea.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                markModified();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                markModified();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                markModified();
            }
        });

        // Запуск проверки по нажатию клавиши пробела
        textArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    startSpellCheck("пробел");
                }
            }
        });

        fileChooser.setFileFilter(new FileNameExtensionFilter(
                "Текстовые файлы (*.txt, *.md, *.java)", "txt", "md", "java"));

        setJMenuBar(createMenuBar());
        updateTitle();

        autoCheckTimer.setInitialDelay(3000);
        autoCheckTimer.start(); // запуск проверки по времени
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        JMenu fileMenu = new JMenu("Файл");

        JMenuItem newItem = new JMenuItem("Создать");
        newItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_N, InputEvent.CTRL_DOWN_MASK));
        newItem.addActionListener(e -> newFile());

        JMenuItem openItem = new JMenuItem("Открыть...");
        openItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_O, InputEvent.CTRL_DOWN_MASK));
        openItem.addActionListener(e -> openFile());

        JMenuItem saveItem = new JMenuItem("Сохранить");
        saveItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
        saveItem.addActionListener(e -> saveFile());

        JMenuItem saveAsItem = new JMenuItem("Сохранить как...");
        saveAsItem.addActionListener(e -> saveAsFile());

        JMenuItem exitItem = new JMenuItem("Выход");
        exitItem.addActionListener(e -> exit());

        fileMenu.add(newItem);
        fileMenu.add(openItem);
        fileMenu.addSeparator();
        fileMenu.add(saveItem);
        fileMenu.add(saveAsItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        JMenu serviceMenu = new JMenu("Сервис");

        JMenuItem checkItem = new JMenuItem("Проверить орфографию сейчас");
        checkItem.addActionListener(e -> startSpellCheck("меню"));

        JMenuItem dictionaryItem = new JMenuItem("Словарь опечаток");
        dictionaryItem.addActionListener(e -> showDictionary());

        JCheckBoxMenuItem autoCheckItem =
                new JCheckBoxMenuItem("Автопроверка по таймеру (каждые 3 с)", true);
        autoCheckItem.addActionListener(e -> {
            if (autoCheckItem.isSelected()) {
                autoCheckTimer.start();
            } else {
                autoCheckTimer.stop();
            }
        });

        serviceMenu.add(checkItem);
        serviceMenu.add(autoCheckItem);
        serviceMenu.add(dictionaryItem);
        menuBar.add(serviceMenu);

        return menuBar;
    }

    // ---------- Обработка орфографии ----------

    /**
     * Запускает проверку в отдельном потоке. Снимок текста берётся в EDT,
     * поиск ошибок выполняется в фоновом потоке, замена — снова в EDT.
     */
    private void startSpellCheck(String trigger) {
        if (!checkRunning.compareAndSet(false, true)) {
            return; // предыдущая проверка ещё выполняется
        }
        final String snapshot = textArea.getText();

        Thread worker = new Thread(new Runnable() {
            @Override
            public void run() {
                final List<Replacement> replacements = findMistakes(snapshot);
                SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run() {
                        try {
                            if (!textArea.getText().equals(snapshot)) {
                                // Пока шла проверка, пользователь изменил текст:
                                // применять устаревшие позиции нельзя, проверим заново позже.
                                statusLabel.setText(" Текст изменился во время проверки — "
                                        + "проверка будет повторена");
                                return;
                            }
                            if (!replacements.isEmpty()) {
                                applyReplacements(replacements);
                            }
                            statusLabel.setText(" Проверка (" + trigger + "): "
                                    + (replacements.isEmpty()
                                            ? "ошибок не найдено"
                                            : "исправлено слов: " + replacements.size()));
                        } finally {
                            checkRunning.set(false);
                        }
                    }
                });
            }
        }, "spell-check-worker");
        worker.setDaemon(true);
        worker.start();
    }

    /** Ищет в тексте слова из словаря опечаток. Выполняется в фоновом потоке. */
    private static List<Replacement> findMistakes(String text) {
        List<Replacement> result = new ArrayList<>();
        Matcher matcher = WORD_PATTERN.matcher(text);
        while (matcher.find()) {
            String word = matcher.group();
            String correction = DICTIONARY.get(word.toLowerCase(Locale.ROOT));
            if (correction != null) {
                if (Character.isUpperCase(word.charAt(0))) {
                    correction = Character.toUpperCase(correction.charAt(0))
                            + correction.substring(1);
                }
                result.add(new Replacement(matcher.start(), matcher.end(), correction));
            }
        }
        return result;
    }

    /** Применяет замены в документе (выполняется в EDT), сохраняя позицию курсора. */
    private void applyReplacements(List<Replacement> replacements) {
        int caret = textArea.getCaretPosition();
        int deltaBeforeCaret = 0;
        // Заменяем с конца, чтобы не сбить индексы предыдущих вхождений
        for (int i = replacements.size() - 1; i >= 0; i--) {
            Replacement r = replacements.get(i);
            textArea.replaceRange(r.correction, r.start, r.end);
            if (r.end <= caret) {
                deltaBeforeCaret += r.correction.length() - (r.end - r.start);
            }
        }
        int newCaret = caret + deltaBeforeCaret;
        newCaret = Math.max(0, Math.min(textArea.getDocument().getLength(), newCaret));
        textArea.setCaretPosition(newCaret);
    }

    private void showDictionary() {
        StringBuilder sb = new StringBuilder("Неправильное слово -> правильное:\n\n");
        for (Map.Entry<String, String> entry : DICTIONARY.entrySet()) {
            sb.append("  ").append(entry.getKey()).append(" -> ")
                    .append(entry.getValue()).append('\n');
        }
        JOptionPane.showMessageDialog(this, sb.toString(),
                "Словарь опечаток", JOptionPane.INFORMATION_MESSAGE);
    }

    // работа с файлами

    private void newFile() {
        if (!confirmDiscardChanges()) {
            return;
        }
        loading = true;
        textArea.setText("");
        loading = false;
        currentFile = null;
        modified = false;
        updateTitle();
    }

    private void openFile() {
        if (!confirmDiscardChanges()) {
            return;
        }
        if (fileChooser.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        loadFile(fileChooser.getSelectedFile().toPath());
    }

    private void loadFile(Path path) {
        try {
            String content = new String(Files.readAllBytes(path), StandardCharsets.UTF_8);
            loading = true;
            textArea.setText(content);
            loading = false;
            textArea.setCaretPosition(0);
            currentFile = path;
            modified = false;
            updateTitle();
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось открыть файл:\n" + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private boolean saveFile() {
        if (currentFile == null) {
            return saveAsFile();
        }
        return writeTo(currentFile);
    }

    private boolean saveAsFile() {
        if (currentFile != null) {
            fileChooser.setSelectedFile(currentFile.toFile());
        }
        if (fileChooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return false;
        }
        return writeTo(fileChooser.getSelectedFile().toPath());
    }

    private boolean writeTo(Path path) {
        try {
            Files.write(path, textArea.getText().getBytes(StandardCharsets.UTF_8));
            currentFile = path;
            modified = false;
            updateTitle();
            return true;
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось сохранить файл:\n" + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    private boolean confirmDiscardChanges() {
        if (!modified) {
            return true;
        }
        int choice = JOptionPane.showConfirmDialog(this,
                "Сохранить изменения в текущем документе?",
                "Несохранённые изменения",
                JOptionPane.YES_NO_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            return saveFile();
        }
        return choice == JOptionPane.NO_OPTION;
    }

    private void exit() {
        if (confirmDiscardChanges()) {
            autoCheckTimer.stop();
            dispose();
            System.exit(0);
        }
    }

    private void markModified() {
        if (loading) {
            return;
        }
        modified = true;
        updateTitle();
    }

    private void updateTitle() {
        String name = currentFile == null ? "Новый документ" : currentFile.getFileName().toString();
        setTitle((modified ? "*" : "") + name
                + " — Текстовый редактор с проверкой орфографии");
    }

    /** Результат автозамены: диапазон [start, end) и правильное слово. */
    private static final class Replacement {
        final int start;
        final int end;
        final String correction;

        Replacement(int start, int end, String correction) {
            this.start = start;
            this.end = end;
            this.correction = correction;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SpellCheckEditor editor = new SpellCheckEditor();
            if (args.length > 0) {
                Path path = Paths.get(args[0]);
                if (Files.isRegularFile(path)) {
                    editor.loadFile(path);
                }
            }
            editor.setVisible(true);
        });
    }
}
