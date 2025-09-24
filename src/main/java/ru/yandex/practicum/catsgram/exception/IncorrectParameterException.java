package ru.yandex.practicum.catsgram.exception;

import lombok.Getter;

@Getter
public class IncorrectParameterException extends RuntimeException {
    String parameter;

    public IncorrectParameterException( String parameter, String message) {
        super(message);
        this.parameter = parameter;
    }
}



