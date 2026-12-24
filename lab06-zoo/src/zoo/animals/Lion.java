package zoo.animals;

import zoo.model.Mammal;

public class Lion extends Mammal {
    public Lion(String name, int age) {
        super(name, age, "песочный");
    }

    @Override
    public String getSpecies() {
        return "Лев";
    }

    @Override
    public String getFavoriteFood() {
        return "мясо";
    }

    @Override
    public String makeSound() {
        return "Р-р-р!";
    }

    @Override
    public String howItMoves() {
        return "бегает на четырёх лапах";
    }
}
