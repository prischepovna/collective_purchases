package com.purchases.collectivepurchases.service;

import com.purchases.collectivepurchases.dto.JwtTokenDTO;
import com.purchases.collectivepurchases.dto.LoginDTO;
import com.purchases.collectivepurchases.dto.RegisterDTO;
import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.mapper.UserMapper;
import com.purchases.collectivepurchases.repository.UserRepository;
import com.purchases.collectivepurchases.security.JwtProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final AuthenticationManager authenticationManager;
    private final UserMapper userMapper;

    @Transactional
    public User register(RegisterDTO dto) {
        // Проверка на существование
        if (userRepository.existsByUsername(dto.getUsername())) {
            throw new RuntimeException("Пользователь с таким именем уже существует");
        }
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email уже зарегистрирован");
        }

        // Определяем роль (USER, SELLER или ADMIN)
        User.Role role = dto.getRole();
        if (role == null) {
            role = User.Role.USER;
        }

        // Маппинг DTO → Entity
        User user = userMapper.toEntity(dto);
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setRole(role);
        user.setIsActive(true);

        return userRepository.save(user);
    }

    public JwtTokenDTO login(LoginDTO dto) {
        // Аутентификация
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getUsernameOrEmail(),
                        dto.getPassword()
                )
        );

        // Получаем имя пользователя из аутентификации
        String usernameOrEmail = authentication.getName();

        // Загружаем нашу сущность из БД (не кастим!)
        User user = userRepository.findByUsername(usernameOrEmail)
                .or(() -> userRepository.findByEmail(usernameOrEmail))
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        // Генерация токенов
        String accessToken = jwtProvider.generateAccessToken(user);
        String refreshToken = jwtProvider.generateRefreshToken(user);

        return JwtTokenDTO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(jwtProvider.getAccessTokenExpiration())
                .build();
    }

    public JwtTokenDTO refreshToken(String refreshToken) {
        if (jwtProvider.validateToken(refreshToken)) {
            String username = jwtProvider.getUsernameFromToken(refreshToken);
            User user = userRepository.findByUsername(username)
                    .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

            String newAccessToken = jwtProvider.generateAccessToken(user);

            return JwtTokenDTO.builder()
                    .accessToken(newAccessToken)
                    .refreshToken(refreshToken)
                    .tokenType("Bearer")
                    .expiresIn(jwtProvider.getAccessTokenExpiration())
                    .build();
        }
        throw new RuntimeException("Невалидный refresh токен");
    }
}