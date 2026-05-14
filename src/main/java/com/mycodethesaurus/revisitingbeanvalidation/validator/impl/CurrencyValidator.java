package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCurrency;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.Set;

public class CurrencyValidator implements ConstraintValidator<ValidCurrency, String> {

  private static final Set<String> VALID_CURRENCIES =
      Set.of(
          "USD", "EUR", "GBP", "JPY", "CHF", "CAD", "AUD", "CNY", "SEK", "NZD", "MXN", "SGD", "HKD",
          "NOK", "KRW", "TRY", "RUB", "INR", "BRL", "ZAR", "DKK", "PLN", "THB", "IDR", "HUF", "CZK",
          "ILS", "CLP", "PHP", "AED");

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    if (value.length() != 3) {
      return false;
    }

    if (!value.matches("^[A-Z]{3}$")) {
      return false;
    }

    return VALID_CURRENCIES.contains(value);
  }
}
