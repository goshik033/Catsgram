package ru.yandex.practicum.catsgram.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.catsgram.dao.PostDao;
import ru.yandex.practicum.catsgram.dao.impl.PostDaoImpl;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.User;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class PostService {
    private final UserService userService;
    private final PostDao postDao;
    private final List<Post> posts = new ArrayList<Post>();
    private final AtomicLong seq = new AtomicLong(0);

    public PostService(UserService userService, PostDao postDao) {
        this.userService = userService;
        this.postDao = postDao;
    }

    public List<Post> findPostsByUser(String userId) {
        User user = userService.findUserById(userId);
        return List.copyOf(postDao.findPostsByUser(user));
    }


    public List<Post> findAll(int size, String sort, int from) {
        boolean desc = "desc".equalsIgnoreCase(sort);
        Comparator<Post> cmp = Comparator.comparing(Post::getCreationDate,
                Comparator.nullsLast(Comparator.naturalOrder())).thenComparing(Post::getId);
        if (desc) cmp = cmp.reversed();
        return posts.stream().sorted(cmp)
                .skip(from).limit(size).toList();

    }

    public Optional<Post> findById(int id) {
        return posts.stream().filter(p -> p.getId() == id).findFirst();
    }


    public Post create(Post post) {
        long id = seq.incrementAndGet();
        post.setId(id);
        posts.add(post);

        return post;
    }

//    public List<Post> findAllByUserEmail(String email, int size, String sort) {
//        boolean desc = "desc".equalsIgnoreCase(sort);
//        int limit = Math.max(0, size);
//
//        Comparator<Post> cmp = Comparator
//                .comparing(Post::getCreationDate,
//                        Comparator.nullsLast(Comparator.naturalOrder()))
//                .thenComparingLong(Post::getId);
//
//        if (desc) cmp = cmp.reversed();
//
//        return posts.stream()
//                .filter(p -> email != null
//                        && p.getAuthor() != null
//                        && email.equalsIgnoreCase(p.getAuthor()))
//                .sorted(cmp)
//                .limit(limit)
//                .toList();
//    }

}

