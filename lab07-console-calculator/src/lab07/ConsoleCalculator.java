package lab07;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Консольный калькулятор для четырёх арифметических действий.
 * Принимает строку вида "2 * 6.5" и печатает результат.
 */
public class ConsoleCalculator {
    /** число, пробелы, операция, пробелы, число (запятая и точка как разделитель). */
    private static final Pattern EXPRESSION = Pattern.compile(
            "^\\s*([+-]?\\d+(?:[.,]\\d+)?)\\s*([+\\-*/])\\s*([+-]?\\d+(?:[.,]\\d+)?)\\s*$");

    public static void main(String[] args) {
        if (args.length == 3) {
            // Режим: java lab07.ConsoleCalculator "2 * 6.5"
            String left = args[0];
            String operator = args[1];
            String right = args[2];
            try {
                System.out.println(left + " " + operator + " " + right + " = "
                        + calculate(left, operator, right));
            } catch (IllegalArgumentException e) {
                System.err.println("Ошибка: " + e.getMessage());
                System.exit(1);
            }
            return;
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Калькулятор: введите выражение вида «2 * 6.5» (exit — выход)");
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break; // конец ввода
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            if (line.equalsIgnoreCase("exit") || line.equalsIgnoreCase("выход")) {
                break;
            }
            try {
                Matcher matcher = EXPRESSION.matcher(line);
                if (!matcher.matches()) {
                    throw new IllegalArgumentException(
                            "ожидается «число операция число», например: 2 * 6.5");
                }
                System.out.println(line + " = " + calculate(
                        matcher.group(1), matcher.group(2), matcher.group(3)));
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        scanner.close();
    }

    /**
     * Вычисляет выражение «левое число, операция, правое число».
     *
     * @throws IllegalArgumentException при неверном числе, неизвестной операции
     *                                  или делении на ноль
     */
    public static String calculate(String left, String operator, String right) {
        BigDecimal a = parseNumber(left);
        BigDecimal b = parseNumber(right);
        BigDecimal result;

        switch (operator) {
            case "+":
                result = a.add(b);
                break;
            case "-":
                result = a.subtract(b);
                break;
            case "*":
                result = a.multiply(b);
                break;
            case "/":
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("деление на ноль невозможно");
                }
                // 10 знаков после запятой, округление по правилам арифметики
                result = a.divide(b, 10, RoundingMode.HALF_UP);
                break;
            default:
                throw new IllegalArgumentException("неизвестная операция: " + operator);
        }
        return format(result);
    }

    private static BigDecimal parseNumber(String text) {
        try {
            return new BigDecimal(text.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("некорректное число: " + text);
        }
    }

    private static String format(BigDecimal value) {
        if (value.compareTo(BigDecimal.ZERO) == 0) {
            return "0";
        }
        BigDecimal stripped = value.stripTrailingZeros();
        if (stripped.scale() < 0) {
            stripped = stripped.setScale(0);
        }
        return stripped.toPlainString();
    }
}
