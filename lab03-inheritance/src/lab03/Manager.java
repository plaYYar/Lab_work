package lab03;

/**
 * Наследник Employee — менеджер. Добавляет надбавку и руководит командой.
 */
public class Manager extends Employee {
    private final double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary); // вызов конструктора родительского класса
        if (bonus < 0) {
            throw new IllegalArgumentException("Надбавка не может быть отрицательной");
        }
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    @Override
    public double calculateSalary() {
        return super.calculateSalary() + bonus;
    }

    @Override
    public void work() {
        super.work(); // выполняем общие обязанности сотрудника
        System.out.println("  " + getName() + " руководит командой и распределяет задачи.");
    }
}
