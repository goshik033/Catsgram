package ru.yandex.practicum.catsgram.catsgram.exception;

public class InvalidEmailException extends RuntimeException {
    public InvalidEmailException(String message) {
        super(message);
    }
}