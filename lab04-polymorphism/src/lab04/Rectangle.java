package lab04;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны прямоугольника должны быть положительными");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public String getName() {
        return String.format("Прямоугольник %.2fx%.2f", width, height);
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public double perimeter() {
        return 2 * (width + height);
    }
}
