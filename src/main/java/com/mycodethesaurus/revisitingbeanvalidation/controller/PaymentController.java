package com.mycodethesaurus.revisitingbeanvalidation.controller;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.ProcessPaymentRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.RefundRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.response.PaymentResponse;
import com.mycodethesaurus.revisitingbeanvalidation.service.PaymentService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Payment Controller demonstrating Bean Validation in Spring Boot.
 *
 * <p><b>Key Validation Annotations:</b>
 *
 * <ul>
 *   <li><b>@Validated</b> (class level): Enables method-level validation for @PathVariable
 *       and @RequestParam. Required for validating path variables like /{transactionId}. Without
 *       this, validation annotations on path variables are silently ignored.
 *   <li><b>@Valid</b> (parameter level): Triggers validation for @RequestBody objects. Use this
 *       (not @Validated) for request body validation to enable nested validation cascade.
 * </ul>
 *
 * <p><b>Note:</b> This implementation uses separate DTOs for different operations
 * (ProcessPaymentRequest, RefundRequest), so validation groups are not needed. If the same DTO
 * served multiple endpoints with different validation rules, we would use
 * {@code @Validated(GroupName.class)} instead of {@code @Valid}.
 */
@RestController
@RequestMapping("/api/payments")
@Validated // Required for method-level validation (path variables, query params)
public class PaymentController {

  private final PaymentService paymentService;

  public PaymentController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  /**
   * Process a payment request.
   *
   * <p>Uses @Valid to trigger validation of the request body. This validates:
   *
   * <ul>
   *   <li>Field-level constraints (amount, currency, description)
   *   <li>Nested object validation (@Valid on paymentMethod and billingAddress)
   *   <li>Custom validators (@ValidCurrency, @ValidCardNumber, @ValidIBAN)
   * </ul>
   *
   * @param request the payment request with validation annotations
   * @return payment response with transaction ID
   */
  @PostMapping("/process")
  public ResponseEntity<PaymentResponse> processPayment(
      @Valid @RequestBody ProcessPaymentRequest request) {
    PaymentResponse response = paymentService.processPayment(request);
    return ResponseEntity.ok(response);
  }

  /**
   * Process a refund request.
   *
   * <p>Demonstrates cross-field validation using class-level @ValidRefund annotation that ensures
   * refundAmount does not exceed originalAmount.
   *
   * @param request the refund request with cross-field validation
   * @return refund response with transaction ID
   */
  @PostMapping("/refund")
  public ResponseEntity<PaymentResponse> refundPayment(@Valid @RequestBody RefundRequest request) {
    PaymentResponse response = paymentService.refundPayment(request);
    return ResponseEntity.ok(response);
  }

  /**
   * Get payment details by transaction ID.
   *
   * <p>Demonstrates method-level validation on @PathVariable. The @Validated annotation at class
   * level enables validation of the transactionId path variable using @NotBlank and @Pattern.
   *
   * <p><b>Important:</b> Method-level validation throws ConstraintViolationException (not
   * MethodArgumentNotValidException), so GlobalExceptionHandler must handle both.
   *
   * @param transactionId transaction ID in format "txn_[alphanumeric]"
   * @return payment details
   */
  @GetMapping("/{transactionId}")
  public ResponseEntity<PaymentResponse> getPayment(
      @PathVariable("transactionId")
          @NotBlank(message = "Transaction ID is required")
          @Pattern(regexp = "^txn_[a-zA-Z0-9]+$", message = "Invalid transaction ID format")
          String transactionId) {
    PaymentResponse response = paymentService.getPaymentById(transactionId);
    return ResponseEntity.ok(response);
  }
}
