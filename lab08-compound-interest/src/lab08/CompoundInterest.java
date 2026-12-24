package lab08;

import java.util.Scanner;

/**
 * Сложный процент: прямая и обратная задачи.
 *
 * Прямая:  S = P * (1 + r / 100)^n
 * Обратная: r = ((S / P)^(1 / n) - 1) * 100
 */
public class CompoundInterest {
    public static void main(String[] args) {
        if (args.length > 0) {
            runFromArgs(args);
            return;
        }

        Scanner scanner = new Scanner(System.in);
        try {
            System.out.println("=== Сложный процент ===");
            double initial = readDouble(scanner, "Введите Число (начальная сумма): ", true);
            double percent = readDouble(scanner, "Введите Процент (за период, %): ", false);
            int periods = readPeriods(scanner, "Введите количество периодов: ");

            double result = futureValue(initial, percent, periods);
            System.out.printf("Итоговая сумма: %.2f (прирост: %.2f)%n", result, result - initial);

            System.out.println();
            System.out.println("=== Обратная задача: какой процент нужен? ===");
            double start = readDouble(scanner, "Введите Число1 (начальная сумма): ", true);
            double target = readDouble(scanner, "Введите Число2 (целевая сумма): ", true);
            int n = readPeriods(scanner, "Введите количество периодов N: ");

            double rate = requiredRate(start, target, n);
            System.out.printf("Требуемый процент за период: %.4f%%%n", rate);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    /** Прямая задача: будущая сумма через periods периодов. */
    public static double futureValue(double initial, double percentPerPeriod, int periods) {
        if (initial <= 0) {
            throw new IllegalArgumentException("Начальная сумма должна быть положительной");
        }
        if (percentPerPeriod < 0) {
            throw new IllegalArgumentException("Процент не может быть отрицательным");
        }
        if (periods <= 0) {
            throw new IllegalArgumentException("Количество периодов должно быть положительным");
        }
        return initial * Math.pow(1 + percentPerPeriod / 100.0, periods);
    }

    /** Обратная задача: процент, с которым P1 превращается в P2 за N периодов. */
    public static double requiredRate(double start, double target, int periods) {
        if (start <= 0 || target <= 0) {
            throw new IllegalArgumentException("Суммы должны быть положительными");
        }
        if (periods <= 0) {
            throw new IllegalArgumentException("Количество периодов должно быть положительным");
        }
        return (Math.pow(target / start, 1.0 / periods) - 1) * 100;
    }

    private static void runFromArgs(String[] args) {
        try {
            if (args.length != 4) {
                throw new IllegalArgumentException(
                        "использование: forward P r n | reverse P1 P2 N");
            }
            String mode = args[0].toLowerCase();
            if (mode.equals("forward")) {
                double p = Double.parseDouble(args[1].replace(',', '.'));
                double r = Double.parseDouble(args[2].replace(',', '.'));
                int n = Integer.parseInt(args[3]);
                double result = futureValue(p, r, n);
                System.out.printf("Будущая сумма: %.2f (прирост: %.2f)%n", result, result - p);
            } else if (mode.equals("reverse")) {
                double p1 = Double.parseDouble(args[1].replace(',', '.'));
                double p2 = Double.parseDouble(args[2].replace(',', '.'));
                int n = Integer.parseInt(args[3]);
                System.out.printf("Требуемый процент за период: %.4f%%%n",
                        requiredRate(p1, p2, n));
            } else {
                throw new IllegalArgumentException("неизвестный режим: " + args[0]);
            }
        } catch (NumberFormatException e) {
            System.err.println("Ошибка: некорректное число");
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: " + e.getMessage());
            System.exit(1);
        }
    }

    private static double readDouble(Scanner scanner, String prompt, boolean mustBePositive) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new IllegalArgumentException("ввод завершён");
            }
            String text = scanner.nextLine().trim().replace(',', '.');
            try {
                double value = Double.parseDouble(text);
                if (!Double.isFinite(value)) {
                    throw new NumberFormatException();
                }
                if (mustBePositive && value <= 0) {
                    System.out.println("Ошибка: значение должно быть положительным. Повторите ввод.");
                    continue;
                }
                if (!mustBePositive && value < 0) {
                    System.out.println("Ошибка: значение не может быть отрицательным. Повторите ввод.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число (например, 100000 или 10,5).");
            }
        }
    }

    private static int readPeriods(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (!scanner.hasNextLine()) {
                throw new IllegalArgumentException("ввод завершён");
            }
            String text = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(text);
                if (value <= 0) {
                    System.out.println("Ошибка: количество периодов должно быть положительным.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }
}
