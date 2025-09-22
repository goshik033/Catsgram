package ru.yandex.practicum.catsgram.service;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import ru.yandex.practicum.catsgram.exception.UserAlreadyExistException;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.User;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {
    private final Map<String, User> users = new ConcurrentHashMap<>();

    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> findByEmail(String email) {
        if (email == null) return Optional.empty();
        return Optional.ofNullable(users.get(email));
    }

    public User addUser(User user) {
        User prev = users.putIfAbsent(user.getEmail(), user);
        if (prev != null) {
            throw new UserAlreadyExistException("Пользователь с таким email уже существует");
        }
        return user;
    }

    public User updateUser(User user) {

        users.put(user.getEmail(), user);
        return user;
    }


}
