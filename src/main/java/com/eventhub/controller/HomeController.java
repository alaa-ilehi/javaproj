package com.eventhub.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eventhub.service.EventService;

@Controller
public class HomeController {

    private final EventService eventService;

    public HomeController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/")
    public String index(Model model) {
        try {
            model.addAttribute("events", eventService.getSuggested(6));
        } catch (Exception e) {
            model.addAttribute("events", java.util.Collections.emptyList());
        }
        return "index";
    }
}