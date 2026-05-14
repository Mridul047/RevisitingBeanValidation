package com.mycodethesaurus.revisitingbeanvalidation.dto.request;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidAmount;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCurrency;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidIBAN;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class TransferRequest {

  @NotBlank(message = "Source account is required")
  @ValidIBAN
  private String sourceAccount;

  @NotBlank(message = "Destination account is required")
  @ValidIBAN
  private String destinationAccount;

  @NotNull(message = "Amount is required")
  @ValidAmount(
      min = "0.01",
      max = "1000000.00",
      message = "Transfer amount must be between 0.01 and 1,000,000")
  private BigDecimal amount;

  @NotBlank(message = "Currency is required")
  @ValidCurrency
  private String currency;

  @Size(max = 140, message = "Reference must not exceed 140 characters")
  private String reference;

  @AssertTrue(message = "Source and destination accounts must be different")
  public boolean isAccountsDifferent() {
    if (sourceAccount == null || destinationAccount == null) {
      return true;
    }
    return !sourceAccount.equals(destinationAccount);
  }
}
