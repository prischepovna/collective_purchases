package com.purchases.collectivepurchases.dto;

import com.purchases.collectivepurchases.entity.User;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterDTO {

    @NotBlank(message = "Имя пользователя обязательно")
    @Size(min = 3, max = 50, message = "Имя пользователя должно быть от 3 до 50 символов")
    private String username;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Некорректный формат email")
    private String email;

    @NotBlank(message = "Пароль обязателен")
    @Size(min = 6, max = 100, message = "Пароль должен быть от 6 до 100 символов")
    private String password;

    @Size(max = 50, message = "Имя должно быть не более 50 символов")
    private String firstName;

    @Size(max = 50, message = "Фамилия должна быть не более 50 символов")
    private String lastName;

    @Size(max = 20, message = "Телефон должен быть не более 20 символов")
    private String phone;

    // Роль пользователя (USER, SELLER или ADMIN)
    private User.Role role = User.Role.USER;
}