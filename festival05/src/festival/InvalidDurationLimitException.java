package festival;

public class InvalidDurationLimitException extends Exception {
    private static final long serialVersionUID = 1L;

    public InvalidDurationLimitException(int maxDuration) {
        super("Предел длительности должен быть от 60 до 240 минут: " + maxDuration);
    }
}
