package com.mycodethesaurus.revisitingbeanvalidation.dto.response;

import java.math.BigDecimal;
import java.time.Instant;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TransferResponse {

  private String transferId;
  private String status;
  private String sourceAccount;
  private String destinationAccount;
  private BigDecimal amount;
  private String currency;
  private Instant timestamp;
  private String message;

  public TransferResponse(
      String transferId,
      String status,
      String sourceAccount,
      String destinationAccount,
      BigDecimal amount,
      String currency,
      String message) {
    this.transferId = transferId;
    this.status = status;
    this.sourceAccount = sourceAccount;
    this.destinationAccount = destinationAccount;
    this.amount = amount;
    this.currency = currency;
    this.timestamp = Instant.now();
    this.message = message;
  }
}
