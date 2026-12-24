package zoo.animals;

import zoo.model.Fish;

public class Goldfish extends Fish {
    public Goldfish(String name, int age) {
        super(name, age, true);
    }

    @Override
    public String getSpecies() {
        return "Золотая рыбка";
    }

    @Override
    public String getFavoriteFood() {
        return "корм для рыб";
    }

    @Override
    public String makeSound() {
        return "буль-буль";
    }
}
