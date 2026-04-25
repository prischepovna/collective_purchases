package com.purchases.collectivepurchases.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginDTO {

    @NotBlank(message = "Логин или email обязательны")
    private String usernameOrEmail;

    @NotBlank(message = "Пароль обязателен")
    private String password;
}