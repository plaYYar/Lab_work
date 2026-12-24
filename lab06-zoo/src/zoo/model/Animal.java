package zoo.model;

import zoo.interfaces.Feedable;
import zoo.interfaces.Movable;
import zoo.interfaces.Soundable;

/**
 * Абстрактный класс «Животное» — общая основа для всех обитателей зоопарка.
 * Реализует интерфейсы Soundable, Movable, Feedable; часть методов остаётся
 * абстрактной и должна быть реализована в конкретных классах.
 */
public abstract class Animal implements Soundable, Movable, Feedable {
    private final String name;
    private final int age;
    private int satiety; // сытость: 0 — голоден, 100 — сыт

    protected Animal(String name, int age) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя животного не может быть пустым");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.name = name;
        this.age = age;
        this.satiety = 30;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getSatiety() {
        return satiety;
    }

    @Override
    public boolean isHungry() {
        return satiety < 50;
    }

    @Override
    public void feed(String food) {
        if (food == null || food.trim().isEmpty()) {
            throw new IllegalArgumentException("Название корма не может быть пустым");
        }
        if (!food.equalsIgnoreCase(getFavoriteFood())) {
            System.out.println("  " + name + " не ест «" + food
                    + "» — ему нужно: " + getFavoriteFood());
            return;
        }
        satiety = Math.min(100, satiety + 40);
        System.out.println("  " + name + " поел(а) " + food + ". Сытость: " + satiety + "%");
    }

    /** Вид животного (конкретный класс). */
    public abstract String getSpecies();

    /** Любимый корм животного. */
    public abstract String getFavoriteFood();

    // makeSound() из Soundable и howItMoves() из Movable остаются абстрактными:
    // каждый конкретный класс отвечает на них по-своему.

    @Override
    public String toString() {
        return getSpecies() + " " + name + " (возраст " + age + ")";
    }
}
