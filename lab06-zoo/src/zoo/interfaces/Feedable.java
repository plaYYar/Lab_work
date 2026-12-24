package zoo.interfaces;

/** Интерфейс для животных, которых можно кормить. */
public interface Feedable {
    void feed(String food);

    boolean isHungry();
}
