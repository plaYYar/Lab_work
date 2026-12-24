package lab12;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Сжатие текстового файла путём удаления дублирующихся строк
 * и восстановление исходного файла из сжатой версии.
 *
 * Формат сжатого файла (UTF-8):
 *   #COMPRESSED v1
 *   #removed=<кол-во удалённых дублирующихся строк>
 *   #unique=<кол-во уникальных строк>
 *   #indexes=<номера строк словаря через пробел>
 *   <уникальная строка 1>
 *   ...
 *   <уникальная строка N>
 */
public class TextFileCompressor {
    private static final String MAGIC = "#COMPRESSED v1";
    private static final String REMOVED_PREFIX = "#removed=";
    private static final String UNIQUE_PREFIX = "#unique=";
    private static final String INDEXES_PREFIX = "#indexes=";

    public static void main(String[] args) {
        if (args.length != 3) {
            printUsage();
            return;
        }
        String mode = args[0].toLowerCase();
        Path source = Paths.get(args[1]);
        Path destination = Paths.get(args[2]);

        try {
            if (mode.equals("compress")) {
                int removed = compress(source, destination);
                System.out.println("Файл сжат: " + destination);
                System.out.println("Удалено дублирующихся строк: " + removed);
            } else if (mode.equals("restore")) {
                int lines = restore(source, destination);
                System.out.println("Файл восстановлен: " + destination);
                System.out.println("Строк в восстановленном файле: " + lines);
            } else {
                printUsage();
            }
        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printUsage() {
        System.out.println("Использование:");
        System.out.println("  java lab12.TextFileCompressor compress <исходный> <сжатый>");
        System.out.println("  java lab12.TextFileCompressor restore <сжатый> <восстановленный>");
    }

    /**
     * Сжимает файл: убирает дублирующиеся строки, записывая в заголовок
     * количество удалённых строк и последовательность индексов.
     *
     * @return количество удалённых дублирующихся строк
     */
    public static int compress(Path source, Path destination) throws IOException {
        List<String> originalLines = Files.readAllLines(source, StandardCharsets.UTF_8);

        Map<String, Integer> indexByLine = new LinkedHashMap<>();
        List<String> uniqueLines = new ArrayList<>();
        List<Integer> indexes = new ArrayList<>();

        for (String line : originalLines) {
            Integer index = indexByLine.get(line);
            if (index == null) {
                uniqueLines.add(line);
                index = uniqueLines.size(); // нумерация с 1
                indexByLine.put(line, index);
            }
            indexes.add(index);
        }

        int removedDuplicates = originalLines.size() - uniqueLines.size();

        List<String> compressed = new ArrayList<>();
        compressed.add(MAGIC);
        compressed.add(REMOVED_PREFIX + removedDuplicates);
        compressed.add(UNIQUE_PREFIX + uniqueLines.size());
        compressed.add(INDEXES_PREFIX + joinIntegers(indexes));
        compressed.addAll(uniqueLines);

        writeLines(destination, compressed);
        return removedDuplicates;
    }

    /**
     * Восстанавливает исходный файл из сжатой версии.
     *
     * @return количество строк в восстановленном файле
     * @throws IOException если сжатый файл повреждён или имеет неверный формат
     */
    public static int restore(Path source, Path destination) throws IOException {
        List<String> lines = Files.readAllLines(source, StandardCharsets.UTF_8);
        if (lines.size() < 4 || !MAGIC.equals(lines.get(0))) {
            throw new IOException("Некорректный формат сжатого файла: нет заголовка «"
                    + MAGIC + "»");
        }

        int removed = parseHeaderInt(lines.get(1), REMOVED_PREFIX);
        int uniqueCount = parseHeaderInt(lines.get(2), UNIQUE_PREFIX);
        String indexesLine = lines.get(3);
        if (!indexesLine.startsWith(INDEXES_PREFIX)) {
            throw new IOException("Некорректный формат сжатого файла: ожидалась строка «"
                    + INDEXES_PREFIX + "...»");
        }
        if (lines.size() < 4 + uniqueCount) {
            throw new IOException("Сжатый файл повреждён: не хватает строк словаря");
        }

        List<Integer> indexes = parseIndexes(indexesLine.substring(INDEXES_PREFIX.length()));
        List<String> uniqueLines = lines.subList(4, 4 + uniqueCount);

        int expectedRemoved = indexes.size() - uniqueCount;
        if (expectedRemoved != removed) {
            throw new IOException("Сжатый файл повреждён: в заголовке указано "
                    + removed + " удалённых строк, а по индексам получается " + expectedRemoved);
        }

        List<String> restored = new ArrayList<>(indexes.size());
        for (int index : indexes) {
            if (index < 1 || index > uniqueCount) {
                throw new IOException("Сжатый файл повреждён: индекс " + index
                        + " вне диапазона 1.." + uniqueCount);
            }
            restored.add(uniqueLines.get(index - 1));
        }

        writeLines(destination, restored);
        return restored.size();
    }

    /** Записывает строки через '\n' (LF), чтобы файл не зависел от ОС. */
    private static void writeLines(Path destination, List<String> lines) throws IOException {
        StringBuilder sb = new StringBuilder();
        for (String line : lines) {
            sb.append(line).append('\n');
        }
        Files.write(destination, sb.toString().getBytes(StandardCharsets.UTF_8));
    }

    private static int parseHeaderInt(String line, String prefix) throws IOException {
        if (!line.startsWith(prefix)) {
            throw new IOException("Некорректный формат сжатого файла: ожидалась строка «"
                    + prefix + "...»");
        }
        try {
            int value = Integer.parseInt(line.substring(prefix.length()).trim());
            if (value < 0) {
                throw new NumberFormatException();
            }
            return value;
        } catch (NumberFormatException e) {
            throw new IOException("Некорректное число в заголовке: " + line);
        }
    }

    private static List<Integer> parseIndexes(String text) throws IOException {
        List<Integer> result = new ArrayList<>();
        String trimmed = text.trim();
        if (trimmed.isEmpty()) {
            return result;
        }
        for (String part : trimmed.split("\\s+")) {
            try {
                result.add(Integer.parseInt(part));
            } catch (NumberFormatException e) {
                throw new IOException("Некорректный индекс строки: " + part);
            }
        }
        return result;
    }

    private static String joinIntegers(List<Integer> values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(values.get(i));
        }
        return sb.toString();
    }
}
