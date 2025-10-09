package ru.yandex.practicum.catsgram.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.net.URL;
import java.time.Instant;
import java.time.LocalDate;

@Data
public class Post {
    private long id;
    private User author;
    private  LocalDate creationDate;
    private String description;
    private String photoUrl; ;

    public Post(int id, User author, String description, String photoUrl,LocalDate creationDate) {
        this.id = id;
        this.author = author;
        this.description = description;
        this.photoUrl = photoUrl;
        this.creationDate = creationDate;
    }

}
