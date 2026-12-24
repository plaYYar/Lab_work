package lab05;

/**
 * Двигатель — часть автомобиля (композиция).
 * Создаётся внутри Car и не может быть передан другому автомобилю.
 */
public class Engine {
    private final String model;
    private final int powerHp;
    private boolean running;

    public Engine(String model, int powerHp) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Модель двигателя не указана");
        }
        if (powerHp <= 0) {
            throw new IllegalArgumentException("Мощность должна быть положительной");
        }
        this.model = model;
        this.powerHp = powerHp;
    }

    public void start() {
        running = true;
        System.out.println("двигатель " + model + " (" + powerHp + " л.с.) запущен");
    }

    public void stop() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }

    public String getModel() {
        return model;
    }

    public int getPowerHp() {
        return powerHp;
    }

    @Override
    public String toString() {
        return "двигатель " + model + ", " + powerHp + " л.с.";
    }
}
