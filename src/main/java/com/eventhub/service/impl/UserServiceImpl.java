package com.eventhub.service.impl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventhub.dto.LoginDto;
import com.eventhub.dto.RegisterDto;
import com.eventhub.entity.User;
import com.eventhub.repository.UserRepository;
import com.eventhub.service.UserService;
import com.eventhub.util.PasswordUtil;
import com.eventhub.util.SessionUtil;

import jakarta.servlet.http.HttpSession;

@Service
@Transactional
public class UserServiceImpl implements UserService {

  private final UserRepository userRepository;

  @Autowired
  public UserServiceImpl(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  @Override
  public User register(RegisterDto dto) {
    Optional<User> existing = userRepository.findByEmail(dto.getEmail());
    if (existing.isPresent()) {
      throw new IllegalArgumentException("error.email.exists");
    }
    User user = new User();
    user.setFirstName(dto.getFirstName());
    user.setLastName(dto.getLastName());
    user.setEmail(dto.getEmail());
    user.setPasswordHash(PasswordUtil.hash(dto.getPassword()));
    return userRepository.save(user);
  }

  @Override
  public User login(LoginDto dto, HttpSession session) {
    User user = userRepository.findByEmail(dto.getEmail())
        .orElseThrow(() -> new IllegalArgumentException("error.auth.invalid"));
    if (!user.isActive() || !PasswordUtil.verify(dto.getPassword(), user.getPasswordHash())) {
      throw new IllegalArgumentException("error.auth.invalid");
    }
    SessionUtil.setUser(session, user);
    return user;
  }

  @Override
  public void logout(HttpSession session) {
    session.invalidate();
  }

  @Override
  public Optional<User> getCurrentUser(HttpSession session) {
    Long id = SessionUtil.getUserId(session);
    if (id == null) {
      return Optional.empty();
    }
    return userRepository.findById(id);
  }
}
