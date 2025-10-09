package ru.yandex.practicum.catsgram.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import ru.yandex.practicum.catsgram.exception.UserNotFoundException;
import ru.yandex.practicum.catsgram.model.User;
import ru.yandex.practicum.catsgram.service.UserService;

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

    @Validated
    @GetMapping("/by-email")
    public User findByEmail(@RequestParam @NotBlank(message = "E-mail обязателен")
                            @Email(message = "Введите корректный e-mail") String email) {
        return userService.findByEmail(email).orElseThrow(() -> new UserNotFoundException(email));
    }

//    @GetMapping("/{login}")
//    public Optional<User> getUser(@PathVariable String login) {
//        return userService.findUserById(login);
//    }
//
//
//    @GetMapping
//    public List<User> getUsers() {
//        List<User> users = userService.getUsers();
//        log.debug("Количество пользователей в текущий момент:{}", users.size());
//        return users;
//    }
//
//    @PostMapping
//    public User addUser(@Valid @RequestBody User user) {
//        userService.addUser(user);
//        log.debug("Создан пользователь: email={}, name={}", user.getEmail(), user.getNickname());
//        return user;
//    }
//
//    @PutMapping
//    public User updateUser(@Valid @RequestBody User user) {
//        userService.updateUser(user);
//        return user;
//    }


}
