package ru.yandex.practicum.catsgram.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.net.URL;
import java.time.Instant;

@Data
public class Post {
    private final String author;
    private final Instant creationDate = Instant.now();
    private String description;
    private URL photoUrl;
    public Post(String author,String description, URL photoUrl) {
        this.author = author;
        this.description = description;
        this.photoUrl = photoUrl;
    }

}
