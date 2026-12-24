package zoo.model;

/** Абстрактный класс «Млекопитающее». */
public abstract class Mammal extends Animal {
    private final String furColor;

    protected Mammal(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }

    public String getFurColor() {
        return furColor;
    }

    /** Млекопитающие теплокровные — общее свойство для всех наследников. */
    public String getBloodType() {
        return "теплокровное";
    }
}
