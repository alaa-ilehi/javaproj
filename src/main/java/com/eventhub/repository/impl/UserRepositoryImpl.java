package com.eventhub.repository.impl;

import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.eventhub.entity.User;
import com.eventhub.repository.UserRepository;

@Repository
public class UserRepositoryImpl implements UserRepository {

  private final SessionFactory sessionFactory;

  @Autowired
  public UserRepositoryImpl(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  private Session currentSession() {
    return sessionFactory.getCurrentSession();
  }

  @Override
  public Optional<User> findByEmail(String email) {
    return currentSession()
        .createQuery("FROM User u WHERE u.email = :email AND u.active = true", User.class)
        .setParameter("email", email)
        .uniqueResultOptional();
  }

  @Override
  public User save(User user) {
    currentSession().persist(user);
    return user;
  }

  @Override
  public Optional<User> findById(Long id) {
    return Optional.ofNullable(currentSession().get(User.class, id));
  }

  @Override
  public void update(User user) {
    currentSession().merge(user);
  }
}
