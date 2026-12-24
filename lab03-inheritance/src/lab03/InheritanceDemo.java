package lab03;

public class InheritanceDemo {
    public static void main(String[] args) {
        // Наследников можно хранить в массиве базового типа (польза наследования —
        // единая обработка разных сотрудников).
        Employee[] employees = {
                new Employee("Анна Смирнова", 50_000),
                new Manager("Пётр Иванов", 80_000, 15_000),
                new Developer("Ольга Кузнецова", 70_000, "Java")
        };

        for (Employee e : employees) {
            System.out.println("Сотрудник: " + e);
            e.work(); // вызовется переопределённая версия work() для наследников
        }
    }
}
