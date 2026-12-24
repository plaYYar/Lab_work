package lab10;

import java.util.Scanner;

/**
 * Проверка, является ли введённый год високосным.
 * При неверном вводе выбрасывается и обрабатывается InvalidYearException.
 */
public class LeapYear {
    public static void main(String[] args) {
        if (args.length > 0) {
            for (String arg : args) {
                processInput(arg);
            }
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите год (exit — выход):");
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                break;
            }
            processInput(line);
        }
        scanner.close();
    }

    private static void processInput(String text) {
        try {
            int year = parseYear(text);
            if (isLeapYear(year)) {
                System.out.println(year + " — високосный год.");
            } else {
                System.out.println(year + " — не високосный год.");
            }
        } catch (InvalidYearException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    /**
     * Преобразует строку в год и проверяет диапазон.
     *
     * @throws InvalidYearException если введено не целое число или год вне диапазона 1..9999
     */
    public static int parseYear(String text) throws InvalidYearException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidYearException("год не введён");
        }
        int year;
        try {
            year = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidYearException("«" + text.trim() + "» — не целое число");
        }
        if (year < 1 || year > 9999) {
            throw new InvalidYearException(
                    "год должен быть в диапазоне 1..9999, получено: " + year);
        }
        return year;
    }

    /**
     * Проверяет, является ли год високосным.
     *
     * @throws InvalidYearException если год вне диапазона 1..9999
     */
    public static boolean isLeapYear(int year) throws InvalidYearException {
        if (year < 1 || year > 9999) {
            throw new InvalidYearException(
                    "год должен быть в диапазоне 1..9999, получено: " + year);
        }
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }
}
