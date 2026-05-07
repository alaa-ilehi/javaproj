package com.eventhub.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;
import com.eventhub.repository.EventRepository;
import com.eventhub.service.EventService;

@Service
@Transactional(readOnly = true)
public class EventServiceImpl implements EventService {

  private final EventRepository eventRepository;

  @Autowired
  public EventServiceImpl(EventRepository eventRepository) {
    this.eventRepository = eventRepository;
  }

  @Override
  public List<Event> search(EventSearchDto dto) {
    return eventRepository.search(dto);
  }

  @Override
  public Optional<Event> findById(Long id) {
    return eventRepository.findById(id);
  }

  @Override
  public List<Event> getSuggested(int limit) {
    return eventRepository.findAll().stream().limit(limit).collect(Collectors.toList());
  }
}
