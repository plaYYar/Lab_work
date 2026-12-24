package zoo.model;

/** Абстрактный класс «Птица». */
public abstract class Bird extends Animal {
    private final double wingspanCm;

    protected Bird(String name, int age, double wingspanCm) {
        super(name, age);
        this.wingspanCm = wingspanCm;
    }

    public double getWingspanCm() {
        return wingspanCm;
    }

    /** Умеет ли птица летать. */
    public abstract boolean canFly();
}
