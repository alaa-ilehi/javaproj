package com.eventhub.service;

import java.util.Optional;

import com.eventhub.dto.LoginDto;
import com.eventhub.dto.RegisterDto;
import com.eventhub.entity.User;

import jakarta.servlet.http.HttpSession;

public interface UserService {

  User register(RegisterDto dto);

  User login(LoginDto dto, HttpSession session);

  void logout(HttpSession session);

  Optional<User> getCurrentUser(HttpSession session);
}
