package com.mycodethesaurus.revisitingbeanvalidation.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {

  private String transactionId;
  private String status;
  private BigDecimal amount;
  private String currency;
  private Instant timestamp;
  private String message;
}
