package lab05;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Гараж. Агрегация: хранит ссылки на автомобили, созданные снаружи.
 * Автомобиль может уехать из гаража и продолжить существовать самостоятельно.
 */
public class Garage {
    private final String name;
    private final List<Car> cars = new ArrayList<>();

    public Garage(String name) {
        this.name = name;
    }

    public void add(Car car) {
        if (car == null) {
            throw new IllegalArgumentException("Нельзя добавить null вместо автомобиля");
        }
        if (!cars.contains(car)) {
            cars.add(car);
        }
    }

    public boolean remove(Car car) {
        return cars.remove(car);
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }

    public int size() {
        return cars.size();
    }

    public void printInfo() {
        System.out.println("Гараж «" + name + "» (автомобилей: " + cars.size() + "):");
        for (Car car : cars) {
            System.out.println("  " + car);
        }
    }
}
