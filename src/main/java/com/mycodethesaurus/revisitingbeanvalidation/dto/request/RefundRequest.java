package com.mycodethesaurus.revisitingbeanvalidation.dto.request;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCurrency;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidRefund;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Data;

@Data
@ValidRefund
public class RefundRequest {

  @NotBlank(message = "Original transaction ID is required")
  @Pattern(regexp = "^txn_[a-zA-Z0-9]+$", message = "Invalid transaction ID format")
  private String originalTransactionId;

  @NotNull(message = "Refund amount is required")
  @Positive(message = "Refund amount must be positive")
  private BigDecimal refundAmount;

  @NotNull(message = "Original amount is required")
  @Positive(message = "Original amount must be positive")
  private BigDecimal originalAmount;

  @NotBlank(message = "Currency is required")
  @ValidCurrency
  private String currency;

  @NotBlank(message = "Reason is required")
  @Size(max = 500, message = "Reason must not exceed 500 characters")
  private String reason;
}
