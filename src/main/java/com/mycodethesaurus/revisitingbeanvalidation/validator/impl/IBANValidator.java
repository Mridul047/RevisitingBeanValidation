package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidIBAN;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigInteger;

public class IBANValidator implements ConstraintValidator<ValidIBAN, String> {

  @Override
  public boolean isValid(String value, ConstraintValidatorContext context) {
    if (value == null) {
      return true;
    }

    // Remove spaces and convert to uppercase
    String iban = value.replace(" ", "").toUpperCase();

    // Check length
    if (iban.length() < 15 || iban.length() > 34) {
      return false;
    }

    // Check format: 2 letters (country) + 2 digits (check) + alphanumeric
    if (!iban.matches("^[A-Z]{2}[0-9]{2}[A-Z0-9]+$")) {
      return false;
    }

    // Apply MOD-97 algorithm
    return performMod97Check(iban);
  }

  private boolean performMod97Check(String iban) {
    // Move first 4 characters to the end
    String rearranged = iban.substring(4) + iban.substring(0, 4);

    // Replace letters with numbers (A=10, B=11, ..., Z=35)
    StringBuilder numericString = new StringBuilder();
    for (char c : rearranged.toCharArray()) {
      if (Character.isLetter(c)) {
        numericString.append(c - 'A' + 10);
      } else {
        numericString.append(c);
      }
    }

    // Calculate MOD-97
    BigInteger ibanNumber = new BigInteger(numericString.toString());
    return ibanNumber.mod(BigInteger.valueOf(97)).intValue() == 1;
  }
}
