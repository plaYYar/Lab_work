package lab05;

/**
 * Автомобиль. Композиция: двигатель создаётся внутри конструктора,
 * хранится в private final-поле и не заменяется извне.
 */
public class Car {
    private final String name;
    private final Engine engine; // часть автомобиля, сильная связь

    public Car(String name, String engineModel, int enginePowerHp) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название автомобиля не указано");
        }
        this.name = name;
        this.engine = new Engine(engineModel, enginePowerHp); // создаём часть здесь
    }

    public String getName() {
        return name;
    }

    /** Доступ только для чтения: заменить двигатель извне нельзя. */
    public Engine getEngine() {
        return engine;
    }

    public void start() {
        System.out.print(name + ": ");
        engine.start();
    }

    @Override
    public String toString() {
        return name + " [" + engine + "]";
    }
}
