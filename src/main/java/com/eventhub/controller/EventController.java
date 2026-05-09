package com.eventhub.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;
import com.eventhub.service.EventService;

@Controller
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public String list(@ModelAttribute("searchDto") EventSearchDto dto, Model model) {
        model.addAttribute("searchDto", dto);
        model.addAttribute("events", eventService.search(dto));
        return "events/search";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Optional<Event> optionalEvent = eventService.findById(id);
        if (optionalEvent.isEmpty()) {
            return "redirect:/events";
        }
        model.addAttribute("event", optionalEvent.get());
        return "events/detail";
    }
}