package ru.yandex.practicum.catsgram.model;

import ru.yandex.practicum.catsgram.exception.IncorrectParameterException;

public enum SortOrder {
    ASC, DESC;

    public static SortOrder from(String raw) {
        try {
            return SortOrder.valueOf(raw.toUpperCase());
        } catch (Exception e) {
            throw new IncorrectParameterException(
                    "sort",
                    "Допустимо: asc|desc. Текущее значение: " + raw
            );
        }
    }
}