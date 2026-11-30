/*
 * SPDX-FileCopyrightText: Copyright © 2026 WebGoat authors
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.owasp.webgoat.container.users;

import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * Error handling for {@link AdminController}. Unexpected errors are logged on the server and the
 * client only receives a generic message, so stack traces and internal details (class names, SQL,
 * connection strings) are never exposed. Scoped to the admin controller so lessons keep their
 * intentionally verbose error pages.
 */
@Slf4j
@RestControllerAdvice(assignableTypes = AdminController.class)
public class AdminExceptionHandler {

  /** Let Spring Security translate authorization failures into 403. */
  @ExceptionHandler(AccessDeniedException.class)
  public void rethrowAccessDenied(AccessDeniedException e) {
    throw e;
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<Map<String, String>> handleUnexpectedError(Exception e) {
    log.error("Unexpected error in admin endpoint", e);
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(Map.of("error", "Internal server error"));
  }
}
