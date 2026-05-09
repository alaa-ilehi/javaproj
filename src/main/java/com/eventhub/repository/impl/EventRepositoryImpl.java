package com.eventhub.repository.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;
import com.eventhub.repository.EventRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Repository
@Transactional
public class EventRepositoryImpl implements EventRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Event> findAll() {
        return entityManager
            .createQuery("FROM Event e WHERE e.active = true ORDER BY e.eventDate ASC", Event.class)
            .getResultList();
    }

    @Override
    public List<Event> search(EventSearchDto dto) {
        CriteriaBuilder builder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Event> query = builder.createQuery(Event.class);
        Root<Event> root = query.from(Event.class);
        List<Predicate> predicates = new ArrayList<>();

        predicates.add(builder.isTrue(root.get("active")));

        if (dto != null && dto.getKeyword() != null && !dto.getKeyword().trim().isEmpty()) {
            String keyword = "%" + dto.getKeyword().trim().toLowerCase() + "%";
            predicates.add(builder.or(
                builder.like(builder.lower(root.get("title")), keyword),
                builder.like(builder.lower(root.get("descriptionFr")), keyword),
                builder.like(builder.lower(root.get("descriptionEn")), keyword)
            ));
        }

        if (dto != null && dto.getCategory() != null) {
    predicates.add(builder.equal(root.get("category"), dto.getCategory()));
}

        if (dto != null && dto.getDateFrom() != null && !dto.getDateFrom().trim().isEmpty()) {
            LocalDate from = LocalDate.parse(dto.getDateFrom());
            predicates.add(builder.greaterThanOrEqualTo(root.get("eventDate"),
                LocalDateTime.of(from, LocalTime.MIN)));
        }

        if (dto != null && dto.getDateTo() != null && !dto.getDateTo().trim().isEmpty()) {
            LocalDate to = LocalDate.parse(dto.getDateTo());
            predicates.add(builder.lessThanOrEqualTo(root.get("eventDate"),
                LocalDateTime.of(to, LocalTime.MAX)));
        }

        query.select(root).where(predicates.toArray(Predicate[]::new));
        query.orderBy(builder.asc(root.get("eventDate")));

        return entityManager.createQuery(query).getResultList();
    }

    @Override
    public Optional<Event> findById(Long id) {
        return Optional.ofNullable(entityManager.find(Event.class, id));
    }

    @Override
    @Transactional
    public Event save(Event event) {
        entityManager.persist(event);
        return event;
    }
}