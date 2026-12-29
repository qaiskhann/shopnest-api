package com.shopnest.api.config;

import com.shopnest.api.entity.Role;
import com.shopnest.api.entity.User;
import com.shopnest.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByEmail("admin@shopnest.com")) {
            User admin = User.builder()
                    .name("Admin")
                    .email("admin@shopnest.com")
                    .password(passwordEncoder.encode("admin123"))
                    .role(Role.ADMIN)
                    .build();
            userRepository.save(admin);
            System.out.println("✅ Default admin created: admin@shopnest.com / admin123");
        }
    }
}