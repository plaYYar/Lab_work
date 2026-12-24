package lab14;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;
import javax.swing.SwingUtilities;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Текстовый редактор на Swing: открытие, редактирование и сохранение текстовых файлов.
 */
public class TextEditorApp extends JFrame {
    private final JTextArea textArea = new JTextArea();
    private final JFileChooser fileChooser = new JFileChooser();
    private Path currentFile;
    private boolean modified = false;
    private boolean loading = false;

    public TextEditorApp() {
        super("Текстовый редактор");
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

        fileChooser.setFileFilter(new FileNameExtensionFilter(
                "Текстовые файлы (*.txt, *.md, *.java, *.xml)", "txt", "md", "java", "xml"));

        setJMenuBar(createMenuBar());
        updateTitle();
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
        saveAsItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S,
                InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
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
        return menuBar;
    }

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

    /** Спрашивает, сохранить ли изменения. Возвращает false, если пользователь отменил действие. */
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
        setTitle((modified ? "*" : "") + name + " — Текстовый редактор");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TextEditorApp editor = new TextEditorApp();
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
