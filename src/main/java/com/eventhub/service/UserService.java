package com.eventhub.service;

import java.util.Optional;

import com.eventhub.dto.RegisterDto;
import com.eventhub.entity.User;

public interface UserService {
    User register(RegisterDto dto);
    Optional<User> findByEmail(String email);
}