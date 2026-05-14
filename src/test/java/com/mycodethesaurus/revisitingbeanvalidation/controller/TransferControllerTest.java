package com.mycodethesaurus.revisitingbeanvalidation.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.TransferRequest;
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
class TransferControllerTest {

  @Autowired private MockMvc mockMvc;

  @Autowired private ObjectMapper objectMapper;

  @Test
  void transfer_withValidRequest_returns200() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setSourceAccount("GB82WEST12345698765432");
    request.setDestinationAccount("DE89370400440532013000");
    request.setAmount(new BigDecimal("500.00"));
    request.setCurrency("EUR");
    request.setReference("Invoice payment");

    mockMvc
        .perform(
            post("/api/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.transferId").exists())
        .andExpect(jsonPath("$.status").value("COMPLETED"));
  }

  @Test
  void transfer_withInvalidIBAN_returns400() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setSourceAccount("INVALID");
    request.setDestinationAccount("DE89370400440532013000");
    request.setAmount(new BigDecimal("500.00"));
    request.setCurrency("EUR");

    mockMvc
        .perform(
            post("/api/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.sourceAccount").exists());
  }

  @Test
  void transfer_withSameSourceAndDestination_returns400() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setSourceAccount("GB82WEST12345698765432");
    request.setDestinationAccount("GB82WEST12345698765432");
    request.setAmount(new BigDecimal("500.00"));
    request.setCurrency("EUR");

    mockMvc
        .perform(
            post("/api/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.accountsDifferent").exists());
  }

  @Test
  void transfer_withAmountExceedingLimit_returns400() throws Exception {
    TransferRequest request = new TransferRequest();
    request.setSourceAccount("GB82WEST12345698765432");
    request.setDestinationAccount("DE89370400440532013000");
    request.setAmount(new BigDecimal("2000000.00"));
    request.setCurrency("EUR");

    mockMvc
        .perform(
            post("/api/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.errors.amount").exists());
  }
}
