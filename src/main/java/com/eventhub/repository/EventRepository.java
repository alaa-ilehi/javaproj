package com.eventhub.repository;

import java.util.List;
import java.util.Optional;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;

public interface EventRepository {

  List<Event> findAll();

  List<Event> search(EventSearchDto dto);

  Optional<Event> findById(Long id);

  Event save(Event event);
}
