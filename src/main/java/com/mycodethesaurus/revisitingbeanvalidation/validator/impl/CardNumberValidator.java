package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidCardNumber;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CardNumberValidator implements ConstraintValidator<ValidCardNumber, String> {

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    // Remove spaces and dashes
    String cardNumber = value.replace(" ", "").replace("-", "");

    // Check if it contains only digits
    if (!cardNumber.matches("^[0-9]+$")) {
      return false;
    }

    // Check length (13-19 digits)
    if (cardNumber.length() < 13 || cardNumber.length() > 19) {
      return false;
    }

    // Apply Luhn algorithm
    return performLuhnCheck(cardNumber);
  }

  private boolean performLuhnCheck(String cardNumber) {
    int sum = 0;
    boolean alternate = false;

    // Process digits from right to left
    for (int i = cardNumber.length() - 1; i >= 0; i--) {
      int digit = Character.getNumericValue(cardNumber.charAt(i));

      if (alternate) {
        digit *= 2;
        if (digit > 9) {
          digit -= 9;
        }
      }

      sum += digit;
      alternate = !alternate;
    }

    return sum % 10 == 0;
  }
}
