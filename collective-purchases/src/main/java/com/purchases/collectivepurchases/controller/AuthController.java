package com.purchases.collectivepurchases.controller;

import com.purchases.collectivepurchases.dto.JwtTokenDTO;
import com.purchases.collectivepurchases.dto.LoginDTO;
import com.purchases.collectivepurchases.dto.RegisterDTO;
import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Для разработки
public class AuthController {

    private final AuthService authService;

    /**
     * Регистрация пользователя
     */
    @PostMapping("/register")
    public ResponseEntity<User> register(@Valid @RequestBody RegisterDTO dto) {
        User user = authService.register(dto);
        return ResponseEntity.ok(user);
    }

    /**
     * Вход в систему
     */
    @PostMapping("/login")
    public ResponseEntity<JwtTokenDTO> login(@Valid @RequestBody LoginDTO dto) {
        JwtTokenDTO tokens = authService.login(dto);
        return ResponseEntity.ok(tokens);
    }

    /**
     * Обновление токена
     */
    @PostMapping("/refresh")
    public ResponseEntity<JwtTokenDTO> refreshToken(@RequestParam String refreshToken) {
        JwtTokenDTO tokens = authService.refreshToken(refreshToken);
        return ResponseEntity.ok(tokens);
    }
}