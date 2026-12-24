package zoo.model;

/** Абстрактный класс «Рыба». */
public abstract class Fish extends Animal {
    private final boolean freshwater;

    protected Fish(String name, int age, boolean freshwater) {
        super(name, age);
        this.freshwater = freshwater;
    }

    public boolean isFreshwater() {
        return freshwater;
    }

    /** Все рыбы плавают — общая реализация для наследников. */
    @Override
    public String howItMoves() {
        return "плавает";
    }
}
