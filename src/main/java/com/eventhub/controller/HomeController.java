package com.eventhub.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.eventhub.entity.User;
import com.eventhub.service.EventService;
import com.eventhub.service.UserService;
import com.eventhub.util.SessionUtil;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

  private final EventService eventService;
  private final UserService userService;

  @Autowired
  public HomeController(EventService eventService, UserService userService) {
    this.eventService = eventService;
    this.userService = userService;
  }

  @GetMapping("/")
  public String index(Model model, HttpSession session) {
    if (SessionUtil.isAuthenticated(session)) {
      return "redirect:/events/search";
    }
    Optional<User> currentUser = userService.getCurrentUser(session);
    currentUser.ifPresent(user -> model.addAttribute("userFirstName", user.getFirstName()));
    model.addAttribute("suggestedEvents", eventService.getSuggested(6));
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    return "home/index";
  }
}
