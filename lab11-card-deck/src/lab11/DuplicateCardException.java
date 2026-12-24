package lab11;

/** Исключение при попытке вернуть в колоду карту, которая там уже есть. */
public class DuplicateCardException extends Exception {
    public DuplicateCardException(String message) {
        super(message);
    }
}
