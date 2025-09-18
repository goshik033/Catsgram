package ru.yandex.practicum.catsgram.catsgram.controller;

import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.catsgram.catsgram.exception.InvalidEmailException;
import ru.yandex.practicum.catsgram.catsgram.exception.UserAlreadyExistException;
import ru.yandex.practicum.catsgram.catsgram.model.User;

import java.util.*;

@RestController
@RequestMapping("/users")
public class UserController {
    Map<String, User> users = new HashMap<>();

    @GetMapping
    public List<User> getUsers() {
        return new ArrayList<>(users.values());
    }

    @PostMapping
    public User addUser(@RequestBody User user) {
        String key = normalizeAndValidateEmail(user.getEmail());
        User prev = users.putIfAbsent(key, user);
        if (prev != null) {
            throw new UserAlreadyExistException("Пользователь с таким email уже существует");
        }
        return user;
    }

    @PutMapping
    public User updateUser(@RequestBody User user) {
        String key = normalizeAndValidateEmail(user.getEmail());

        users.put(key, user);
        return user;
    }


    // --- общие утилиты ---

    private static String normalizeAndValidateEmail(String raw) {
        String email = raw == null ? null : raw.trim().toLowerCase();
        if (email == null || email.isEmpty()) {
            throw new InvalidEmailException("Email отсутствует или пустой");
        }
        if (!email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new InvalidEmailException("Некорректный формат email");
        }
        return email;
    }


}
