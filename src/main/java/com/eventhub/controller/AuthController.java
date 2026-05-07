package com.eventhub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.eventhub.dto.LoginDto;
import com.eventhub.dto.RegisterDto;
import com.eventhub.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/auth")
public class AuthController {

  private final UserService userService;

  @Autowired
  public AuthController(UserService userService) {
    this.userService = userService;
  }

  @GetMapping("/login")
  public String loginForm(Model model, @RequestParam(value = "registered", required = false) String registered) {
    model.addAttribute("loginDto", new LoginDto());
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    if (registered != null) {
      model.addAttribute("registered", true);
    }
    return "auth/login";
  }

  @PostMapping("/login")
  public String login(@Valid @ModelAttribute("loginDto") LoginDto dto, BindingResult bindingResult, HttpSession session, Model model) {
    if (bindingResult.hasErrors()) {
      model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
      return "auth/login";
    }
    try {
      userService.login(dto, session);
      return "redirect:/events/search";
    } catch (IllegalArgumentException e) {
      bindingResult.rejectValue("email", e.getMessage());
      model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
      return "auth/login";
    }
  }

  @GetMapping("/register")
  public String registerForm(Model model) {
    model.addAttribute("registerDto", new RegisterDto());
    model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
    return "auth/register";
  }

  @PostMapping("/register")
  public String register(@Valid @ModelAttribute("registerDto") RegisterDto dto, BindingResult bindingResult, Model model) {
    if (bindingResult.hasErrors()) {
      model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
      return "auth/register";
    }
    try {
      userService.register(dto);
      return "redirect:/auth/login?registered=true";
    } catch (IllegalArgumentException e) {
      bindingResult.rejectValue("email", e.getMessage());
      model.addAttribute("currentLocale", LocaleContextHolder.getLocale().getLanguage());
      return "auth/register";
    }
  }

  @GetMapping("/logout")
  public String logout(HttpSession session) {
    userService.logout(session);
    return "redirect:/";
  }
}
