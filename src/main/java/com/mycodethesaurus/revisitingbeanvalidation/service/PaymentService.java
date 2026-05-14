package com.mycodethesaurus.revisitingbeanvalidation.service;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.AddPaymentMethodRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.ProcessPaymentRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.RefundRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.TransferRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.response.PaymentResponse;
import com.mycodethesaurus.revisitingbeanvalidation.dto.response.TransferResponse;
import java.time.Instant;
import java.util.UUID;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

  public PaymentResponse processPayment(ProcessPaymentRequest request) {
    String transactionId = "txn_" + UUID.randomUUID().toString().substring(0, 8);
    return new PaymentResponse(
        transactionId,
        "SUCCESS",
        request.getAmount(),
        request.getCurrency(),
        Instant.now(),
        "Payment processed successfully");
  }

  public PaymentResponse refundPayment(RefundRequest request) {
    String transactionId = "ref_" + UUID.randomUUID().toString().substring(0, 8);
    return new PaymentResponse(
        transactionId,
        "REFUNDED",
        request.getRefundAmount(),
        request.getCurrency(),
        Instant.now(),
        "Refund processed successfully");
  }

  public TransferResponse transferFunds(TransferRequest request) {
    String transferId = "trf_" + UUID.randomUUID().toString().substring(0, 8);
    return new TransferResponse(
        transferId,
        "COMPLETED",
        request.getSourceAccount(),
        request.getDestinationAccount(),
        request.getAmount(),
        request.getCurrency(),
        "Transfer completed successfully");
  }

  public String addPaymentMethod(AddPaymentMethodRequest request) {
    String methodId = "pm_" + UUID.randomUUID().toString().substring(0, 8);
    return "Payment method added successfully with ID: " + methodId;
  }

  public PaymentResponse getPaymentById(String transactionId) {
    return new PaymentResponse(
        transactionId, "SUCCESS", null, "USD", Instant.now(), "Mock payment details");
  }
}
