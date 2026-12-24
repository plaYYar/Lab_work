package lab04;

public class Triangle extends Shape {
    private final double a;
    private final double b;
    private final double c;

    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            throw new IllegalArgumentException("Стороны треугольника должны быть положительными");
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Нарушено неравенство треугольника");
        }
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public String getName() {
        return String.format("Треугольник %.2fx%.2fx%.2f", a, b, c);
    }

    @Override
    public double area() {
        double p = perimeter() / 2; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c)); // формула Герона
    }

    @Override
    public double perimeter() {
        return a + b + c;
    }
}
