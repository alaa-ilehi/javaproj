package com.eventhub.controller;

import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.eventhub.dto.EventSearchDto;
import com.eventhub.entity.Event;
import com.eventhub.entity.EventCategory;
import com.eventhub.service.EventService;
import com.eventhub.util.SessionUtil;

import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/events")
public class EventController {

  private final EventService eventService;

  @Autowired
  public EventController(EventService eventService) {
    this.eventService = eventService;
  }

  private boolean requireAuth(HttpSession session, HttpServletResponse response) throws IOException {
    if (!SessionUtil.isAuthenticated(session)) {
      response.sendRedirect("/auth/login");
      return false;
    }
    return true;
  }

  @GetMapping("/search")
  public String searchForm(Model model, HttpSession session, HttpServletResponse response) throws IOException {
    if (!requireAuth(session, response)) {
      return null;
    }
    EventSearchDto dto = new EventSearchDto();
    model.addAttribute("dto", dto);
    model.addAttribute("events", eventService.search(dto));
    model.addAttribute("categories", EventCategory.values());
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    model.addAttribute("userFirstName", SessionUtil.getUserFirstName(session));
    return "events/search";
  }

  @PostMapping("/search")
  public String search(EventSearchDto dto, Model model, HttpSession session, HttpServletResponse response) throws IOException {
    if (!requireAuth(session, response)) {
      return null;
    }
    model.addAttribute("dto", dto);
    model.addAttribute("events", eventService.search(dto));
    model.addAttribute("categories", EventCategory.values());
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    model.addAttribute("userFirstName", SessionUtil.getUserFirstName(session));
    return "events/search";
  }

  @GetMapping("/{id}")
  public String detail(@PathVariable("id") Long id, Model model, HttpSession session, HttpServletResponse response) throws IOException {
    if (!requireAuth(session, response)) {
      return null;
    }
    Optional<Event> optionalEvent = eventService.findById(id);
    if (optionalEvent.isEmpty()) {
      return "redirect:/events/search";
    }
    model.addAttribute("event", optionalEvent.get());
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    model.addAttribute("userFirstName", SessionUtil.getUserFirstName(session));
    return "events/detail";
  }
}
