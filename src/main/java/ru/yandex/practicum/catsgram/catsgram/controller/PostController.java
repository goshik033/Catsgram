package ru.yandex.practicum.catsgram.catsgram.controller;

import jakarta.annotation.PostConstruct;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.yandex.practicum.catsgram.catsgram.model.Post;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PostController {
    private List<Post> posts = new ArrayList<Post>();
    @GetMapping("/posts")
    public List<Post> findAll() {
        return posts;
    }
    @PostMapping("/posts")
    public Post create(@RequestBody Post post) {
        posts.add(post);
        return post;
    }
}
