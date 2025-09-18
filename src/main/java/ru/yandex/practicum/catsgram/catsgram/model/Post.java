package ru.yandex.practicum.catsgram.catsgram.model;

import java.net.URL;
import java.time.Instant;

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

    public String getAuthor() {
        return author;
    }

    public Instant getCreationDate() {
        return creationDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public URL getPhotoUrl() {
        return photoUrl;
    }

    public void setPhotoUrl(URL photoUrl) {
        this.photoUrl = photoUrl;
    }
}
