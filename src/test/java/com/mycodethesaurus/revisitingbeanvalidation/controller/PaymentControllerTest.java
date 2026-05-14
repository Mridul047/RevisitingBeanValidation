package com.mycodethesaurus.revisitingbeanvalidation.controller;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.BillingAddressDto;
import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodDto;
import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodType;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.ProcessPaymentRequest;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.RefundRequest;
import java.math.BigDecimal;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class PaymentControllerTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void processPayment_withValidRequest_returns200() throws Exception {
    ProcessPaymentRequest request = buildValidPaymentRequest();

    mockMvc
        .perform(
            post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.transactionId").exists())
        .andExpect(jsonPath("$.status").value("SUCCESS"));
  }

  @Test
  void processPayment_withNegativeAmount_returns400() throws Exception {
    ProcessPaymentRequest request = buildValidPaymentRequest();
    request.setAmount(new BigDecimal("-10.00"));

    mockMvc
        .perform(
            post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.amount").exists())
        .andExpect(jsonPath("$.errors.amount[0]").value(containsString("positive")));
  }

  @Test
  void processPayment_withInvalidCurrency_returns400() throws Exception {
    ProcessPaymentRequest request = buildValidPaymentRequest();
    request.setCurrency("XXX");

    mockMvc
        .perform(
            post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.currency").exists());
  }

  @Test
  void processPayment_withInvalidNestedCard_returns400() throws Exception {
    ProcessPaymentRequest request = buildValidPaymentRequest();
    request.getPaymentMethod().setCardNumber("1234");

    mockMvc
        .perform(
            post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors['paymentMethod.cardNumber']").exists());
  }

  @Test
  void refundPayment_withAmountExceedingOriginal_returns400() throws Exception {
    RefundRequest request = new RefundRequest();
    request.setOriginalTransactionId("txn_12345678");
    request.setRefundAmount(new BigDecimal("150.00"));
    request.setOriginalAmount(new BigDecimal("100.00"));
    request.setCurrency("USD");
    request.setReason("Customer request");

    mockMvc
        .perform(
            post("/api/payments/refund")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest());
  }

  @Test
  void getPayment_withInvalidTransactionId_returns400() throws Exception {
    mockMvc.perform(get("/api/payments/invalid-id")).andExpect(status().isBadRequest());
  }

  @Test
  void getPayment_withValidTransactionId_returns200() throws Exception {
    mockMvc
        .perform(get("/api/payments/txn_12345678"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.transactionId").value("txn_12345678"));
  }

  private ProcessPaymentRequest buildValidPaymentRequest() {
    ProcessPaymentRequest request = new ProcessPaymentRequest();
    request.setAmount(new BigDecimal("99.99"));
    request.setCurrency("USD");
    request.setDescription("Test payment");

    PaymentMethodDto paymentMethod = new PaymentMethodDto();
    paymentMethod.setType(PaymentMethodType.CARD);
    paymentMethod.setCardNumber("4532015112830366");
    paymentMethod.setExpiryMonth(12);
    paymentMethod.setExpiryYear(2028);
    paymentMethod.setCvv("123");
    request.setPaymentMethod(paymentMethod);

    BillingAddressDto billingAddress = new BillingAddressDto();
    billingAddress.setStreet("123 Main St");
    billingAddress.setCity("New York");
    billingAddress.setPostalCode("10001");
    billingAddress.setCountry("US");
    request.setBillingAddress(billingAddress);

    return request;
  }
}
