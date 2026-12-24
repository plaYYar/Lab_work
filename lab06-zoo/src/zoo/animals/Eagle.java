package zoo.animals;

import zoo.model.Bird;

public class Eagle extends Bird {
    public Eagle(String name, int age) {
        super(name, age, 200);
    }

    @Override
    public String getSpecies() {
        return "Орёл";
    }

    @Override
    public String getFavoriteFood() {
        return "рыба";
    }

    @Override
    public String makeSound() {
        return "Кья-я!";
    }

    @Override
    public String howItMoves() {
        return "летает";
    }

    @Override
    public boolean canFly() {
        return true;
    }
}
