package ru.yandex.practicum.catsgram.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.catsgram.model.Post;
import ru.yandex.practicum.catsgram.model.User;
import ru.yandex.practicum.catsgram.service.UserService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;
    private static final Logger log = LoggerFactory.getLogger(UserController.class);

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }
    @GetMapping("/{email}")
    public Optional<User> findById(@PathVariable String email) {
        return userService.findByEmail(email);
    }


    @GetMapping
    public List<User> getUsers() {
        List<User> users = userService.getUsers();
        log.debug("Количество пользователей в текущий момент:{}", users.size());
        return users;
    }

    @PostMapping
    public User addUser(@RequestBody User user) {
        userService.addUser(user);
        log.debug("Создан пользователь: email={}, name={}", user.getEmail(), user.getNickname());
        return user;
    }

    @PutMapping
    public User updateUser(@RequestBody User user) {
        userService.updateUser(user);
        return user;
    }


}
