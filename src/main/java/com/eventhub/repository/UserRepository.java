package com.eventhub.repository;

import java.util.Optional;

import com.eventhub.entity.User;

public interface UserRepository {

  Optional<User> findByEmail(String email);

  User save(User user);

  Optional<User> findById(Long id);

  void update(User user);
}
