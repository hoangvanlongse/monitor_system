package com.auth_service.application;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.auth_service.domain.model.User;
import com.auth_service.domain.ports.UserRepository;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final String passwordPepper;

    public AuthService(UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            String passwordPepper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.passwordPepper = passwordPepper;
    }

    public User register(String email, String rawPassword) {
        Optional<User> existing = userRepository.findByEmail(email);
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Email is already in use");
        }

        String hash = passwordEncoder.encode(rawPassword + passwordPepper);
        User user = new User(UUID.randomUUID(), email, hash, Instant.now());
        return userRepository.save(user);
    }

    public User login(String email, String rawPassword) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));

        if (!passwordEncoder.matches(rawPassword + passwordPepper, user.getPasswordHash())) {
            throw new IllegalArgumentException("Invalid credentials");
        }

        return user;
    }
}
