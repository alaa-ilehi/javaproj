package com.eventhub.util;

import com.eventhub.entity.User;

import jakarta.servlet.http.HttpSession;

public final class SessionUtil {

  private SessionUtil() {
  }

  public static void setUser(HttpSession session, User user) {
    session.setAttribute("userId", user.getId());
    session.setAttribute("userFirstName", user.getFirstName());
  }

  public static Long getUserId(HttpSession session) {
    Object value = session.getAttribute("userId");
    return value instanceof Long ? (Long) value : null;
  }

  public static String getUserFirstName(HttpSession session) {
    Object value = session.getAttribute("userFirstName");
    return value instanceof String ? (String) value : null;
  }

  public static boolean isAuthenticated(HttpSession session) {
    return getUserId(session) != null;
  }
}
