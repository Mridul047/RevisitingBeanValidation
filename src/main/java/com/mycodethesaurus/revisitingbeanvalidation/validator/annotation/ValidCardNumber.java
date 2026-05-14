package com.mycodethesaurus.revisitingbeanvalidation.validator.annotation;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.CardNumberValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = CardNumberValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidCardNumber {
  String message() default "Invalid card number";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
