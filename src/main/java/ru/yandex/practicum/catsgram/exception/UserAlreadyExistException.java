package ru.yandex.practicum.catsgram.exception;

public class UserAlreadyExistException extends RuntimeException {
    public UserAlreadyExistException(String email) {
        super(String.format("Пользователь с email: %s", email) + " уже зарегистрирован");
    }
}