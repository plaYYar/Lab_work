package zoo.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import zoo.model.Animal;

/** Вольер (загон) — хранит животных и ограничивает их количество. */
public class Enclosure {
    private final String name;
    private final int capacity;
    private final List<Animal> animals = new ArrayList<>();

    public Enclosure(String name, int capacity) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название вольера не может быть пустым");
        }
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость вольера должна быть положительной");
        }
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean addAnimal(Animal animal) {
        if (animal == null) {
            throw new IllegalArgumentException("Животное не указано");
        }
        if (animals.size() >= capacity) {
            System.out.println("Вольер «" + name + "» переполнен: "
                    + animal.getName() + " не удалось заселить.");
            return false;
        }
        if (animals.contains(animal)) {
            return false;
        }
        animals.add(animal);
        return true;
    }

    public boolean removeAnimal(Animal animal) {
        return animals.remove(animal);
    }

    public List<Animal> getAnimals() {
        return Collections.unmodifiableList(animals);
    }

    public void printInhabitants() {
        System.out.println("Вольер «" + name + "» (" + animals.size() + "/" + capacity + "):");
        for (Animal animal : animals) {
            System.out.println("  - " + animal);
        }
    }
}
