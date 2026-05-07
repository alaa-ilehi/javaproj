package com.eventhub.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.NoHandlerFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

  private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

  @ExceptionHandler(NoHandlerFoundException.class)
  public String handleNotFound(NoHandlerFoundException ex, Model model) {
    model.addAttribute("statusCode", 404);
    return "error/404";
  }

  @ExceptionHandler(Exception.class)
  public String handleException(Exception ex, Model model) {
    log.error(ex.getMessage(), ex);
    model.addAttribute("message", ex.getMessage());
    return "error/403";
  }
}
