package com.eventhub.controller;

import java.util.Locale;

import org.springframework.stereotype.Controller;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.i18n.CookieLocaleResolver;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Controller
public class LocaleController {

  @GetMapping("/locale")
  public String locale(@RequestParam("lang") String lang,
                       HttpServletRequest request,
                       HttpServletResponse response) {

    Locale locale = StringUtils.hasText(lang)
            ? Locale.forLanguageTag(lang)
            : Locale.FRENCH;

    new CookieLocaleResolver().setLocale(request, response, locale);

    String referer = request.getHeader("Referer");
    return "redirect:" + (referer != null ? referer : "/");
  }
}