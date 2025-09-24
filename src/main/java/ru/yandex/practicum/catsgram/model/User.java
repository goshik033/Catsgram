package ru.yandex.practicum.catsgram.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @EqualsAndHashCode.Include
    @Email(message = "Введите корректный e-mail")
    @NotBlank(message = "E-mail обязателен")
    private String email;

    @NotBlank(message = "nickname обязателен")
    private String nickname;

    @Past(message = "Дата рождения должна быть в прошлом")
    private LocalDate birthday;

}
