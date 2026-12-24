package lab10;

/** Исключение для некорректно введённого года. */
public class InvalidYearException extends Exception {
    public InvalidYearException(String message) {
        super(message);
    }
}
