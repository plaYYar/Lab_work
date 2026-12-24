package zoo.animals;

import zoo.model.Mammal;

public class Elephant extends Mammal {
    public Elephant(String name, int age) {
        super(name, age, "серый");
    }

    @Override
    public String getSpecies() {
        return "Слон";
    }

    @Override
    public String getFavoriteFood() {
        return "трава и фрукты";
    }

    @Override
    public String makeSound() {
        return "Ту-у-у!";
    }

    @Override
    public String howItMoves() {
        return "ходит, переставляя ноги";
    }
}
