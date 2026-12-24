package zoo.core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import zoo.model.Animal;

/** Зоопарк — состоит из вольеров. */
public class Zoo {
    private final String name;
    private final List<Enclosure> enclosures = new ArrayList<>();

    public Zoo(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название зоопарка не может быть пустым");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addEnclosure(Enclosure enclosure) {
        if (enclosure != null && !enclosures.contains(enclosure)) {
            enclosures.add(enclosure);
        }
    }

    public List<Enclosure> getEnclosures() {
        return Collections.unmodifiableList(enclosures);
    }

    /** Все животные зоопарка, независимо от вольера. */
    public List<Animal> getAllAnimals() {
        List<Animal> result = new ArrayList<>();
        for (Enclosure enclosure : enclosures) {
            result.addAll(enclosure.getAnimals());
        }
        return result;
    }

    public int getAnimalCount() {
        return getAllAnimals().size();
    }

    public void printReport() {
        System.out.println("=== Зоопарк «" + name + "» (животных: "
                + getAnimalCount() + ") ===");
        for (Enclosure enclosure : enclosures) {
            enclosure.printInhabitants();
        }
    }
}
