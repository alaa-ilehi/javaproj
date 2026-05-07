package com.eventhub.service;

import java.util.List;
import java.util.Optional;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;

public interface EventService {

  List<Event> search(EventSearchDto dto);

  Optional<Event> findById(Long id);

  List<Event> getSuggested(int limit);
}
