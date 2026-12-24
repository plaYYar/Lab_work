package lab04;

/**
 * Абстрактная фигура. Общий контракт для всех наследников.
 */
public abstract class Shape {
    public abstract String getName();

    public abstract double area();

    public abstract double perimeter();

    public void printInfo() {
        System.out.printf("%s: площадь=%.2f, периметр=%.2f%n",
                getName(), area(), perimeter());
    }
}
