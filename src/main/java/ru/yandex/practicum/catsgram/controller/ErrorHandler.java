package ru.yandex.practicum.catsgram.controller;

import org.springframework.context.MessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.validation.method.ParameterValidationResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;
import ru.yandex.practicum.catsgram.exception.IncorrectParameterException;
import ru.yandex.practicum.catsgram.exception.PostNotFoundException;
import ru.yandex.practicum.catsgram.exception.UserAlreadyExistException;
import ru.yandex.practicum.catsgram.exception.UserNotFoundException;

@RestControllerAdvice
public class ErrorHandler {
    @ExceptionHandler(PostNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIncorrectId(PostNotFoundException e) {
        return new ErrorResponse("Пост не найден ", e.getMessage());
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ErrorResponse handleIncorrectId(UserNotFoundException e) {
        return new ErrorResponse("Пользователь не найден ", e.getMessage());
    }
    @ExceptionHandler(UserAlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ErrorResponse handleIncorrectId(UserAlreadyExistException e) {
        return new ErrorResponse("Такой пользователь уже существует ", e.getMessage());
    }

    @ExceptionHandler(IncorrectParameterException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleIncorrectParameter(IncorrectParameterException e) {
        return new ErrorResponse(String.format("Некорректный параметр %s", e.getParameter()), e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleBodyValidation(MethodArgumentNotValidException e) {
        FieldError fe = e.getBindingResult().getFieldError(); // первая ошибка
        if (fe == null) {
            return new ErrorResponse("VALIDATION_FAILED", "Некорректные данные");
        }
        return buildParamError(fe.getField(), fe.getDefaultMessage(), fe.getRejectedValue());
    }

    @ExceptionHandler(HandlerMethodValidationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ErrorResponse handleParamValidation(HandlerMethodValidationException e) {
        java.util.List<ParameterValidationResult> list = e.getParameterValidationResults();
        if (list == null || list.isEmpty()) {
            return new ErrorResponse("VALIDATION_FAILED", "Некорректные параметры запроса");
        }

        ParameterValidationResult r = list.get(0);

        String field = (r.getMethodParameter() != null && r.getMethodParameter().getParameterName() != null)
                ? r.getMethodParameter().getParameterName()
                : "param";

        String message = "Некорректное значение";
        java.util.List<MessageSourceResolvable> errs = r.getResolvableErrors();
        if (errs != null && !errs.isEmpty() && errs.get(0) != null) {
            message = errs.get(0).getDefaultMessage();
        }

        Object rejected = r.getArgument();
        return buildParamError(field, message, rejected);
    }

    private ErrorResponse buildParamError(String field, String message, Object rejected) {
        String error = "Некорректный параметр " + field;
        String description = message + ". Текущее значение: " + String.valueOf(rejected);
        return new ErrorResponse(error, description);
    }


}
