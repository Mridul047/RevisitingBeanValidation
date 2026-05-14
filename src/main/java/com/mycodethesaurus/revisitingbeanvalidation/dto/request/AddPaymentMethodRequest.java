package com.mycodethesaurus.revisitingbeanvalidation.dto.request;

import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodType;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidBIC;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCardNumber;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidIBAN;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddPaymentMethodRequest {

  @NotNull(message = "Payment method type is required")
  private PaymentMethodType type;

  // Card-specific fields
  @ValidCardNumber private String cardNumber;

  @Min(value = 1, message = "Expiry month must be between 1 and 12")
  @Max(value = 12, message = "Expiry month must be between 1 and 12")
  private Integer expiryMonth;

  @Min(value = 2026, message = "Card has expired")
  private Integer expiryYear;

  @NotBlank(message = "Card holder name is required for card payments")
  @Size(max = 100, message = "Card holder name must not exceed 100 characters")
  private String cardHolderName;

  // Bank account-specific fields
  @ValidIBAN private String iban;

  @ValidBIC private String bic;

  @NotBlank(message = "Account holder name is required for bank transfers")
  @Size(max = 100, message = "Account holder name must not exceed 100 characters")
  private String accountHolderName;
}
