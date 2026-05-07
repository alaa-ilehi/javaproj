package com.eventhub.repository.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;
import com.eventhub.repository.EventRepository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
public class EventRepositoryImpl implements EventRepository {

  private final SessionFactory sessionFactory;

  @Autowired
  public EventRepositoryImpl(SessionFactory sessionFactory) {
    this.sessionFactory = sessionFactory;
  }

  private Session currentSession() {
    return sessionFactory.getCurrentSession();
  }

  @Override
  public List<Event> findAll() {
    return currentSession()
        .createQuery("FROM Event e WHERE e.active = true ORDER BY e.eventDate ASC", Event.class)
        .getResultList();
  }

  @Override
  public List<Event> search(EventSearchDto dto) {
    CriteriaBuilder builder = currentSession().getCriteriaBuilder();
    CriteriaQuery<Event> query = builder.createQuery(Event.class);
    Root<Event> root = query.from(Event.class);
    List<Predicate> predicates = new ArrayList<>();
    predicates.add(builder.isTrue(root.get("active")));

    if (dto != null && dto.getKeyword() != null && !dto.getKeyword().trim().isEmpty()) {
      String keyword = "%" + dto.getKeyword().trim().toLowerCase() + "%";
      Predicate titlePredicate = builder.like(builder.lower(root.get("title")), keyword);
      Predicate frPredicate = builder.like(builder.lower(root.get("descriptionFr")), keyword);
      Predicate enPredicate = builder.like(builder.lower(root.get("descriptionEn")), keyword);
      predicates.add(builder.or(titlePredicate, frPredicate, enPredicate));
    }

    if (dto != null && dto.getCategory() != null) {
      predicates.add(builder.equal(root.get("category"), dto.getCategory()));
    }

    if (dto != null && dto.getDateFrom() != null && !dto.getDateFrom().trim().isEmpty()) {
      LocalDate from = LocalDate.parse(dto.getDateFrom());
      predicates.add(builder.greaterThanOrEqualTo(root.get("eventDate"), LocalDateTime.of(from, LocalTime.MIN)));
    }

    if (dto != null && dto.getDateTo() != null && !dto.getDateTo().trim().isEmpty()) {
      LocalDate to = LocalDate.parse(dto.getDateTo());
      predicates.add(builder.lessThanOrEqualTo(root.get("eventDate"), LocalDateTime.of(to, LocalTime.MAX)));
    }

    query.select(root).where(predicates.toArray(Predicate[]::new));
    query.orderBy(builder.asc(root.get("eventDate")));
    return currentSession().createQuery(query).getResultList();
  }

  @Override
  public Optional<Event> findById(Long id) {
    return Optional.ofNullable(currentSession().get(Event.class, id));
  }

  @Override
  public Event save(Event event) {
    currentSession().persist(event);
    return event;
  }
}
