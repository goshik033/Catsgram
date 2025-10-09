package ru.yandex.practicum.catsgram.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import ru.yandex.practicum.catsgram.service.PostService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/feed")
public class PostFeedController {
    private final PostService postService;
    private final ObjectMapper mapper;

    @Autowired
    public PostFeedController(PostService postService, ObjectMapper mapper) {
        this.postService = postService;
        this.mapper = mapper;
    }

    //    @PostMapping("/friends")
//    public List<Post> postFriends(@RequestBody String params) {
//        FriendsParams fp = parseParams(params);
//
//        String sort = fp.getSort() == null ? "desc" : fp.getSort().trim().toLowerCase();
//        int size = fp.getSize() == null ? 10 : Math.max(1, fp.getSize());
//        List<String> friends = fp.getFriends();
//        if (friends == null || friends.isEmpty()) {
//            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "поле 'friends' обязательно");
//        }
//        List<Post> all = new ArrayList<>();
//
//        for (String email : friends) {
//            all.addAll(postService.findAllByUserEmail(email, size, sort));
//        }
//        return all;
//    }
    private FriendsParams parseParams(String raw) {
        try {
            String s = raw == null ? "" : raw.trim();
            if (!s.isEmpty() && s.charAt(0) == '"') {
                s = mapper.readValue(s, String.class);
            }
            return mapper.readValue(s, FriendsParams.class);
        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "невалидный формат json", e);

        }
    }

    @Getter
    @Setter
    public static class FriendsParams {
        private String sort;
        private Integer size;
        private List<String> friends;
    }

}
