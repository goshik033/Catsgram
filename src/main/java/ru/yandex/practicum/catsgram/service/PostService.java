package ru.yandex.practicum.catsgram.service;

import org.springframework.stereotype.Service;
import ru.yandex.practicum.catsgram.model.Post;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class PostService {
    private final List<Post> posts = new ArrayList<Post>();
    private final AtomicLong seq = new AtomicLong(0);


    public List<Post> findAll(int size, String sort, int from) {
        boolean desc = "desc".equalsIgnoreCase(sort);
        Comparator<Post> cmp = Comparator.comparing(Post::getCreationDate,
                Comparator.nullsLast(Comparator.naturalOrder()));
        if (desc) cmp = cmp.reversed();
        return posts.stream().sorted(cmp)
                .skip(from).limit(size).collect(Collectors.toList());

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

    public List<Post> findAllByUserEmail(String email, int size, String sort) {
        boolean desc = "desc".equalsIgnoreCase(sort);
        int limit = Math.max(0, size);

        Comparator<Post> cmp = Comparator
                .comparing(Post::getCreationDate,
                        Comparator.nullsLast(Comparator.naturalOrder()))
                .thenComparingLong(Post::getId);

        if (desc) cmp = cmp.reversed();

        return posts.stream()
                .filter(p -> email != null
                        && p.getAuthor() != null
                        && email.equalsIgnoreCase(p.getAuthor()))
                .sorted(cmp)
                .limit(limit)
                .toList();
    }

}

