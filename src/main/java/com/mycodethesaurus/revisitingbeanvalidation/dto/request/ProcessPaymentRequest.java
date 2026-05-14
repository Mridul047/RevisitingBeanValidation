package com.mycodethesaurus.revisitingbeanvalidation.dto.request;

import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.BillingAddressDto;
import com.mycodethesaurus.revisitingbeanvalidation.dto.nested.PaymentMethodDto;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCurrency;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import lombok.Data;

@Data
public class ProcessPaymentRequest {

  @NotNull(message = "Amount is required")
  @Positive(message = "Amount must be positive")
  @Digits(integer = 10, fraction = 2, message = "Amount must have max 2 decimal places")
  private BigDecimal amount;

  @NotBlank(message = "Currency is required")
  @ValidCurrency
  private String currency;

  @NotBlank(message = "Description is required")
  @Size(max = 255, message = "Description must not exceed 255 characters")
  private String description;

  @NotNull(message = "Payment method is required")
  @Valid
  private PaymentMethodDto paymentMethod;

  @NotNull(message = "Billing address is required")
  @Valid
  private BillingAddressDto billingAddress;
}
