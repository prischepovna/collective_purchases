package com.purchases.collectivepurchases.controller;

import com.purchases.collectivepurchases.dto.UserShortDTO;
import com.purchases.collectivepurchases.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    /**
     * Получение текущего пользователя
     */
    @GetMapping("/me")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserShortDTO> getCurrentUser(Principal principal) {
        // TODO: получить пользователя из principal
        return ResponseEntity.ok(null);
    }

    /**
     * Обновление профиля
     */
    @PutMapping("/profile")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserShortDTO> updateProfile(
            @RequestParam(required = false) String firstName,
            @RequestParam(required = false) String lastName,
            @RequestParam(required = false) String phone,
            Principal principal) {
        Long userId = 1L; // TODO: получить из principal
        UserShortDTO user = userService.updateProfile(userId, firstName, lastName, phone);
        return ResponseEntity.ok(user);
    }

    /**
     * Получение всех пользователей (только админ)
     */
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserShortDTO>> getAllUsers() {
        List<UserShortDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    /**
     * Получение пользователя по ID
     */
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<UserShortDTO> getUserById(@PathVariable Long id) {
        UserShortDTO user = userService.getUserById(id);
        return ResponseEntity.ok(user);
    }
}