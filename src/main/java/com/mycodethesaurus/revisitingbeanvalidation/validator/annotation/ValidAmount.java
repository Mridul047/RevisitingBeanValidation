package com.mycodethesaurus.revisitingbeanvalidation.validator.annotation;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.AmountValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = AmountValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidAmount {
  String message() default "Amount is outside allowed range";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};

  String min() default "0.01";

  String max() default "999999999.99";
}
