package com.mycodethesaurus.revisitingbeanvalidation.dto.nested;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidBIC;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCardNumber;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidIBAN;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class PaymentMethodDto {

  @NotNull(message = "Payment method type is required")
  private PaymentMethodType type;

  // Card-specific fields
  @ValidCardNumber private String cardNumber;

  @Min(value = 1, message = "Expiry month must be between 1 and 12")
  @Max(value = 12, message = "Expiry month must be between 1 and 12")
  private Integer expiryMonth;

  @Min(value = 2026, message = "Card has expired")
  private Integer expiryYear;

  @Pattern(regexp = "^[0-9]{3,4}$", message = "CVV must be 3 or 4 digits")
  private String cvv;

  // Bank account-specific fields
  @ValidIBAN private String iban;

  @ValidBIC private String bic;
}
