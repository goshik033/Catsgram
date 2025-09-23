package ru.yandex.practicum.catsgram.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.service.PostService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/posts")
public class PostController {
    private final PostService postService;
    private static final Logger log = LoggerFactory.getLogger(PostController.class);


    @Autowired
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping("/{postId}")
    public Optional<Post> findById(@PathVariable int postId) {
        return postService.findById(postId);
    }


    @GetMapping
    public List<Post> findAll(@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "desc") String sort, @RequestParam(defaultValue = "0") int page) {
        if (!"asc".equalsIgnoreCase(sort) && !"desc".equalsIgnoreCase(sort)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "sort must be asc|desc");
        }
        if (page < 0 || size <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "page>=0, size>0");
        }
        List<Post> posts = postService.findAll(size, sort, page * size);
        log.debug("Текущее количество постов:{}", posts.size());
        return posts;
    }

    @PostMapping
    public Post create(@RequestBody Post post) {

        post = postService.create(post);
        log.debug(post.toString());
        return post;
    }

}
