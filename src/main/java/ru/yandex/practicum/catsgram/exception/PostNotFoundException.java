package ru.yandex.practicum.catsgram.exception;

public class PostNotFoundException extends RuntimeException {
    public PostNotFoundException(int postId) {
        super(String.format("Пост с postId: %s", postId) + " не найден");
    }

}
