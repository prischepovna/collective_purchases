package com.purchases.collectivepurchases.service;

import com.purchases.collectivepurchases.dto.UserShortDTO;
import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.mapper.UserMapper;
import com.purchases.collectivepurchases.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    /**
     * Получение пользователя по ID
     */
    @Transactional(readOnly = true)
    public UserShortDTO getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        return userMapper.toShortDTO(user);
    }

    /**
     * Обновление профиля
     */
    @Transactional
    public UserShortDTO updateProfile(Long userId, String firstName, String lastName, String phone) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден"));

        if (firstName != null) {
            user.setFirstName(firstName);
        }
        if (lastName != null) {
            user.setLastName(lastName);
        }
        if (phone != null) {
            user.setPhone(phone);
        }

        userRepository.save(user);
        return userMapper.toShortDTO(user);
    }

    /**
     * Получение всех пользователей
     */
    @Transactional(readOnly = true)
    public List<UserShortDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toShortDTO)
                .toList();
    }
}