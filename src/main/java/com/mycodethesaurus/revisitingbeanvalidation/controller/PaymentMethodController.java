package com.mycodethesaurus.revisitingbeanvalidation.controller;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.AddPaymentMethodRequest;
import com.mycodethesaurus.revisitingbeanvalidation.service.PaymentService;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodController {

  private final PaymentService paymentService;

  public PaymentMethodController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @PostMapping
  public ResponseEntity<Map<String, String>> addPaymentMethod(
      @Valid @RequestBody AddPaymentMethodRequest request) {
    String message = paymentService.addPaymentMethod(request);
    return ResponseEntity.ok(Map.of("message", message));
  }
}
