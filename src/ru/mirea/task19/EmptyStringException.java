package ru.mirea.task19;

import java.io.Serial;

// исключение для пустой строки
public class EmptyStringException extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;

    public EmptyStringException(String errorMessage) {
        super(errorMessage);
    }

    public EmptyStringException(String errorMessage, Throwable err) {
        super(errorMessage, err);
    }
}