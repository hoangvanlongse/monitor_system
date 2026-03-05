package com.auth_service.domain.ports;

import java.util.Optional;
import java.util.UUID;

import com.auth_service.domain.model.User;

public interface UserRepository {

    Optional<User> findByEmail(String email);

    User save(User user);

    Optional<User> findById(UUID id);
}

