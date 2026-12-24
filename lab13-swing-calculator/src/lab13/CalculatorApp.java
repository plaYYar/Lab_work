package lab13;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.math.BigDecimal;
import java.math.RoundingMode;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

/**
 * Калькулятор с графическим интерфейсом (AWT + Swing).
 * Четыре арифметических действия: +, -, *, /.
 */
public class CalculatorApp extends JFrame {
    private static final int MAX_DIGITS = 16;

    private final JTextField display = new JTextField("0");
    private BigDecimal accumulator;
    private String pendingOperator;
    private boolean startNewNumber = true;
    private boolean errorState = false;

    public CalculatorApp() {
        super("Калькулятор");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360, 460);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("SansSerif", Font.BOLD, 28));
        display.setBackground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(display, BorderLayout.NORTH);

        JPanel buttons = new JPanel(new GridLayout(5, 4, 6, 6));
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));

        String[][] labels = {
                {"C", "←", "±", "/"},
                {"7", "8", "9", "*"},
                {"4", "5", "6", "-"},
                {"1", "2", "3", "+"},
                {"0", ".", "=", ""}
        };

        for (String[] row : labels) {
            for (String label : row) {
                JButton button = new JButton(label);
                button.setFont(new Font("SansSerif", Font.BOLD, 18));
                button.setFocusPainted(false);
                if (label.isEmpty()) {
                    button.setEnabled(false);
                } else {
                    button.addActionListener(this::onButtonClick);
                }
                buttons.add(button);
            }
        }
        add(buttons, BorderLayout.CENTER);
    }

    private void onButtonClick(ActionEvent event) {
        String command = ((JButton) event.getSource()).getText();
        switch (command) {
            case "C":
                clearAll();
                break;
            case "←":
                backspace();
                break;
            case "±":
                toggleSign();
                break;
            case ".":
                appendDecimalPoint();
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                handleOperator(command);
                break;
            case "=":
                handleEquals();
                break;
            default:
                appendDigit(command);
                break;
        }
    }

    private void clearAll() {
        display.setText("0");
        accumulator = null;
        pendingOperator = null;
        startNewNumber = true;
        errorState = false;
    }

    private void appendDigit(String digit) {
        if (errorState) {
            clearAll();
        }
        if (startNewNumber) {
            display.setText(digit);
            startNewNumber = false;
        } else if (display.getText().length() < MAX_DIGITS) {
            display.setText(display.getText() + digit);
        }
    }

    private void appendDecimalPoint() {
        if (errorState) {
            clearAll();
        }
        if (startNewNumber) {
            display.setText("0.");
            startNewNumber = false;
        } else if (!display.getText().contains(".")) {
            display.setText(display.getText() + ".");
        }
    }

    private void backspace() {
        if (errorState) {
            clearAll();
            return;
        }
        if (startNewNumber) {
            return;
        }
        String text = display.getText();
        text = text.substring(0, text.length() - 1);
        if (text.isEmpty() || text.equals("-")) {
            display.setText("0");
            startNewNumber = true;
        } else {
            display.setText(text);
        }
    }

    private void toggleSign() {
        if (errorState) {
            return;
        }
        String text = display.getText();
        if (text.equals("0")) {
            return;
        }
        if (text.startsWith("-")) {
            display.setText(text.substring(1));
        } else {
            display.setText("-" + text);
        }
    }

    private void handleOperator(String operator) {
        if (errorState) {
            return;
        }
        BigDecimal current = new BigDecimal(display.getText());
        if (pendingOperator != null && !startNewNumber) {
            BigDecimal result = apply(accumulator, current, pendingOperator);
            if (result == null) {
                return;
            }
            accumulator = result;
            display.setText(format(result));
        } else {
            accumulator = current;
        }
        pendingOperator = operator;
        startNewNumber = true;
    }

    private void handleEquals() {
        if (errorState || pendingOperator == null) {
            return;
        }
        BigDecimal current = new BigDecimal(display.getText());
        BigDecimal result = apply(accumulator, current, pendingOperator);
        if (result == null) {
            return;
        }
        accumulator = null;
        pendingOperator = null;
        startNewNumber = true;
        display.setText(format(result));
    }

    /** Возвращает результат или null при ошибке (деление на ноль). */
    private BigDecimal apply(BigDecimal left, BigDecimal right, String operator) {
        switch (operator) {
            case "+":
                return left.add(right);
            case "-":
                return left.subtract(right);
            case "*":
                return left.multiply(right);
            case "/":
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    showError("Деление на ноль невозможно");
                    return null;
                }
                return left.divide(right, 10, RoundingMode.HALF_UP);
            default:
                return null;
        }
    }

    private void showError(String message) {
        display.setText("Ошибка");
        errorState = true;
        accumulator = null;
        pendingOperator = null;
        startNewNumber = true;
        JOptionPane.showMessageDialog(this, message, "Ошибка",
                JOptionPane.WARNING_MESSAGE);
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp().setVisible(true));
    }
}
