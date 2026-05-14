package com.mycodethesaurus.revisitingbeanvalidation.exception;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

/**
 * Global exception handler for Bean Validation errors.
 *
 * <p>Handles two types of validation exceptions:
 *
 * <ul>
 *   <li><b>MethodArgumentNotValidException</b>: Thrown when @Valid fails on @RequestBody
 *       parameters. This occurs for field-level, nested, and cross-field validation on request
 *       bodies.
 *   <li><b>ConstraintViolationException</b>: Thrown when method-level validation fails
 *       on @PathVariable or @RequestParam. This requires @Validated at class level.
 * </ul>
 *
 * <p>Both handlers return RFC 7807 ProblemDetail responses with structured error information.
 *
 * <p><b>Note:</b> Extends ResponseEntityExceptionHandler to override Spring Boot 4.x default
 * exception handling for MethodArgumentNotValidException. This ensures our custom error format is
 * used instead of Spring's default.
 */
@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

  /**
   * Handles validation errors for @Valid on @RequestBody parameters.
   *
   * <p>Triggered by:
   *
   * <ul>
   *   <li>Field-level constraint violations (@NotNull, @Size, @Pattern, etc.)
   *   <li>Nested object validation failures (objects annotated with @Valid)
   *   <li>Custom validator failures (@ValidIBAN, @ValidCardNumber, etc.)
   *   <li>Cross-field validation failures (class-level @ValidRefund)
   * </ul>
   *
   * @param ex the exception containing validation errors
   * @param headers HTTP headers
   * @param status HTTP status code
   * @param request web request
   * @return RFC 7807 ProblemDetail with grouped field errors
   */
  @Override
  protected ResponseEntity<Object> handleMethodArgumentNotValid(
      MethodArgumentNotValidException ex,
      org.springframework.http.HttpHeaders headers,
      HttpStatusCode status,
      WebRequest request) {
    ProblemDetail problemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed");

    // Group errors by field name, allowing multiple errors per field
    Map<String, List<String>> errors = new HashMap<>();

    for (FieldError error : ex.getBindingResult().getFieldErrors()) {
      String fieldName = error.getField();
      String errorMessage = error.getDefaultMessage();
      errors.computeIfAbsent(fieldName, k -> new ArrayList<>()).add(errorMessage);
    }

    problemDetail.setProperty("errors", errors);
    problemDetail.setProperty("timestamp", Instant.now());

    return ResponseEntity.badRequest().body(problemDetail);
  }

  /**
   * Handles validation errors for method-level validation.
   *
   * <p>Triggered by:
   *
   * <ul>
   *   <li>@PathVariable validation failures (e.g., @Pattern on path parameter)
   *   <li>@RequestParam validation failures
   *   <li>Requires @Validated at class level to be active
   * </ul>
   *
   * <p><b>Important:</b> Different from MethodArgumentNotValidException - this is thrown for method
   * parameters, not request bodies.
   *
   * @param ex the exception containing constraint violations
   * @return RFC 7807 ProblemDetail with constraint violation errors
   */
  @ExceptionHandler(ConstraintViolationException.class)
  public ResponseEntity<ProblemDetail> handleConstraintViolation(ConstraintViolationException ex) {
    ProblemDetail problemDetail =
        ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Constraint violation");

    Map<String, String> errors = new HashMap<>();

    for (ConstraintViolation<?> violation : ex.getConstraintViolations()) {
      String propertyPath = violation.getPropertyPath().toString();
      String message = violation.getMessage();
      errors.put(propertyPath, message);
    }

    problemDetail.setProperty("errors", errors);
    problemDetail.setProperty("timestamp", Instant.now());

    return ResponseEntity.badRequest().body(problemDetail);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ProblemDetail> handleGenericException(Exception ex) {
    ProblemDetail problemDetail =
        ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR, "An unexpected error occurred");

    problemDetail.setProperty("timestamp", Instant.now());

    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(problemDetail);
  }
}
