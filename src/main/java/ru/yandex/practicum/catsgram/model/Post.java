package ru.yandex.practicum.catsgram.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.net.URL;
import java.time.Instant;

@Getter
@Setter
public class Post {
    private long id;
    private final String author;
    private final Instant creationDate = Instant.now();
    private String description;
    private URL photoUrl;

    public Post(int id, String author, String description, URL photoUrl) {
        this.id = id;
        this.author = author;
        this.description = description;
        this.photoUrl = photoUrl;
    }

}
