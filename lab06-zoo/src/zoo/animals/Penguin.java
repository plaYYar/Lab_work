package zoo.animals;

import zoo.model.Bird;

public class Penguin extends Bird {
    public Penguin(String name, int age) {
        super(name, age, 60);
    }

    @Override
    public String getSpecies() {
        return "Пингвин";
    }

    @Override
    public String getFavoriteFood() {
        return "рыба";
    }

    @Override
    public String makeSound() {
        return "Га-га!";
    }

    @Override
    public String howItMoves() {
        return "плавает и ходит вразвалку";
    }

    @Override
    public boolean canFly() {
        return false;
    }
}
