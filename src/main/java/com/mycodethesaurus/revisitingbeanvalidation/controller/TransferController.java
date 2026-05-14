package com.mycodethesaurus.revisitingbeanvalidation.controller;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.TransferRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.response.TransferResponse;
import com.mycodethesaurus.revisitingbeanvalidation.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Transfer Controller demonstrating multi-level validation.
 *
 * <p>This controller demonstrates:
 *
 * <ul>
 *   <li>Field-level validation: @ValidIBAN on sourceAccount and destinationAccount
 *   <li>Method-level validation: @AssertTrue for cross-field check (accounts must differ)
 *   <li>Custom validator: @ValidAmount with min/max range
 * </ul>
 *
 * <p><b>Note:</b> Uses @Valid (not @Validated) because this is request body validation without
 * validation groups. No @Validated at class level needed because no path variables are validated.
 */
@RestController
@RequestMapping("/api/transfers")
public class TransferController {

  private final PaymentService paymentService;

  public TransferController(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  /**
   * Transfer funds between bank accounts.
   *
   * <p>Validates that source and destination accounts are different using @AssertTrue on
   * TransferRequest.isAccountsDifferent() method.
   *
   * @param request transfer request with IBAN validation and cross-field checks
   * @return transfer response with transfer ID
   */
  @PostMapping
  public ResponseEntity<TransferResponse> transfer(@Valid @RequestBody TransferRequest request) {
    TransferResponse response = paymentService.transferFunds(request);
    return ResponseEntity.ok(response);
  }
}
