package ru.yandex.practicum.catsgram.model;

import lombok.Data;

@Data
public class Follow {
    private int id;
    private String authorId;
    private String followerId;
}
