package lab03;

/**
 * Базовый класс «Сотрудник». Содержит общие для всех сотрудников поля и методы.
 */
public class Employee {
    private final String name;
    private final double baseSalary;

    public Employee(String name, double baseSalary) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя сотрудника не может быть пустым");
        }
        if (baseSalary < 0) {
            throw new IllegalArgumentException("Зарплата не может быть отрицательной");
        }
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    /** Итоговая зарплата. Наследники могут переопределить расчёт. */
    public double calculateSalary() {
        return baseSalary;
    }

    /** Общие обязанности сотрудника. */
    public void work() {
        System.out.println("  " + name + " выполняет общие обязанности сотрудника.");
    }

    @Override
    public String toString() {
        return name + ", базовая зарплата " + String.format("%.2f", baseSalary)
                + " руб., итого " + String.format("%.2f", calculateSalary()) + " руб.";
    }
}
