package com.purchases.collectivepurchases.config;

import com.purchases.collectivepurchases.entity.User;
import com.purchases.collectivepurchases.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Создаём админа
        if (!userRepository.existsByUsername("admin")) {
            User admin = User.builder()
                    .username("admin")
                    .email("admin@platform.by")
                    .passwordHash(passwordEncoder.encode("admin123"))
                    .firstName("Админ")
                    .lastName("Системный")
                    .role(User.Role.ADMIN)
                    .isActive(true)
                    .build();
            userRepository.save(admin);
            System.out.println("✅ Админ создан: admin / admin123");
        }

        // Создаём продавца
        if (!userRepository.existsByUsername("seller1")) {
            User seller = User.builder()
                    .username("seller1")
                    .email("seller@platform.by")
                    .passwordHash(passwordEncoder.encode("seller123"))
                    .firstName("Иван")
                    .lastName("Продавцов")
                    .role(User.Role.SELLER)
                    .isActive(true)
                    .build();
            userRepository.save(seller);
            System.out.println("✅ Продавец создан: seller1 / seller123");
        }

        // Создаём пользователя
        if (!userRepository.existsByUsername("user1")) {
            User user = User.builder()
                    .username("user1")
                    .email("user@platform.by")
                    .passwordHash(passwordEncoder.encode("user123"))
                    .firstName("Пётр")
                    .lastName("Покупатель")
                    .role(User.Role.USER)
                    .isActive(true)
                    .build();
            userRepository.save(user);
            System.out.println("✅ Пользователь создан: user1 / user123");
        }
    }
}