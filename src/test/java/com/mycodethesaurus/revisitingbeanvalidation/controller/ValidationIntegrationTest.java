package com.mycodethesaurus.revisitingbeanvalidation.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.BillingAddressDto;
import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodDto;
import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodType;
import com.mycodethesaurus.revisitingbeanvalidation.dto.request.ProcessPaymentRequest;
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
class ValidationIntegrationTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void processPayment_withMultipleValidationErrors_returnsAllErrors() throws Exception {
    ProcessPaymentRequest request = new ProcessPaymentRequest();
    request.setAmount(new BigDecimal("-10.00"));
    request.setCurrency("XXX");
    request.setDescription("");

    PaymentMethodDto paymentMethod = new PaymentMethodDto();
    paymentMethod.setType(PaymentMethodType.CARD);
    paymentMethod.setCardNumber("1234");
    paymentMethod.setExpiryMonth(13);
    paymentMethod.setExpiryYear(2020);
    paymentMethod.setCvv("12");
    request.setPaymentMethod(paymentMethod);

    BillingAddressDto billingAddress = new BillingAddressDto();
    billingAddress.setStreet("");
    billingAddress.setCity("");
    billingAddress.setPostalCode("INVALID");
    billingAddress.setCountry("USA");
    request.setBillingAddress(billingAddress);

    mockMvc
        .perform(
            post("/api/payments/process")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors").exists())
        .andExpect(jsonPath("$.errors.amount").exists())
        .andExpect(jsonPath("$.errors.currency").exists())
        .andExpect(jsonPath("$.errors.description").exists())
        .andExpect(jsonPath("$.errors['paymentMethod.cardNumber']").exists())
        .andExpect(jsonPath("$.errors['billingAddress.street']").exists())
        .andExpect(jsonPath("$.errors['billingAddress.city']").exists());
  }
}
