package ru.yandex.practicum.catsgram.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.catsgram.exception.PostNotFoundException;
import ru.yandex.practicum.catsgram.exception.IncorrectParameterException;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.SortOrder;
import ru.yandex.practicum.catsgram.service.PostService;

import java.util.List;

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
    public Post findById(@PathVariable int postId) {
        if (postId <= 0)
            throw new IncorrectParameterException("postId", "Должен быть положительным. Текущее значение: " + postId);
        return postService.findById(postId)
                .orElseThrow(() -> new PostNotFoundException(postId));
    }

//
//    @GetMapping
//    public List<Post> findAll(@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "desc") String sort, @RequestParam(defaultValue = "0") int page) {
//        SortOrder order = SortOrder.from(sort);
//        if (size <= 0) {
//            throw new IncorrectParameterException("size", "Должно быть положительным. Текущее значение: " + size);
//        }
//        if (page < 0) {
//            throw new IncorrectParameterException("page", "Должно быть неотрицательным. Текущее значение: " + page);
//        }
//        List<Post> posts = postService.findAll(size, order.name().toLowerCase(), page * size);
//        log.debug("Текущее количество постов:{}", posts.size());
//        return posts;
//    }
    @GetMapping
    public List<Post> findAll(@RequestParam String userId) {
        return  postService.findPostsByUser(userId);
    }

    @PostMapping
    public Post create(@RequestBody Post post) {

        post = postService.create(post);
        log.debug(post.toString());
        return post;
    }

}
