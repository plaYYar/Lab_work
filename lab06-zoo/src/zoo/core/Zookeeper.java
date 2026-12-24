package zoo.core;

import zoo.model.Animal;

/** Смотритель зоопарка — ухаживает за животными. */
public class Zookeeper {
    private final String name;

    public Zookeeper(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя смотрителя не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void feed(Animal animal, String food) {
        System.out.println("Смотритель " + name + " кормит " + animal.getName() + ":");
        animal.feed(food);
    }

    public void listenTo(Animal animal) {
        System.out.println("Смотритель " + name + " слышит, как " + animal.getName()
                + " издаёт: " + animal.makeSound());
    }

    public void watchMovement(Animal animal) {
        System.out.println("Смотритель " + name + " наблюдает: " + animal.getName()
                + " " + animal.howItMoves());
    }
}
