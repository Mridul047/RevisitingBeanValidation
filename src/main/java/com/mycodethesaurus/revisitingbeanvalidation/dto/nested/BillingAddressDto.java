package com.mycodethesaurus.revisitingbeanvalidation.dto.nested;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class BillingAddressDto {

  @NotBlank(message = "Street is required")
  @Size(max = 100, message = "Street must not exceed 100 characters")
  private String street;

  @NotBlank(message = "City is required")
  @Size(max = 50, message = "City must not exceed 50 characters")
  private String city;

  @NotBlank(message = "Postal code is required")
  @Pattern(regexp = "^[A-Z0-9]{3,10}$", message = "Invalid postal code format")
  private String postalCode;

  @NotBlank(message = "Country is required")
  @Size(min = 2, max = 2, message = "Country must be 2-letter ISO code")
  private String country;
}
