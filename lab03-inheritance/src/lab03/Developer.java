package lab03;

/**
 * Наследник Employee — разработчик. Добавляет знание языка программирования.
 */
public class Developer extends Employee {
    private final String language;

    public Developer(String name, double baseSalary, String language) {
        super(name, baseSalary);
        if (language == null || language.trim().isEmpty()) {
            throw new IllegalArgumentException("Язык программирования не указан");
        }
        this.language = language;
    }

    public String getLanguage() {
        return language;
    }

    @Override
    public void work() {
        System.out.println("  " + getName() + " пишет код на " + language + ".");
    }
}
