package lab04;

public class PolymorphismDemo {
    public static void main(String[] args) {
        // В одном массиве хранятся объекты разных классов с общим родителем Shape.
        Shape[] shapes = {
                new Circle(5),
                new Rectangle(4, 5),
                new Triangle(3, 4, 5)
        };

        Shape largest = shapes[0];
        for (Shape shape : shapes) {
            // Полиморфизм: одна и та же строка кода вызывает "свою" реализацию
            // area(), perimeter() и getName() для каждого конкретного класса.
            shape.printInfo();
            if (shape.area() > largest.area()) {
                largest = shape;
            }
        }

        System.out.printf("Самая большая фигура: %s (%.2f)%n",
                largest.getName(), largest.area());
    }
}
