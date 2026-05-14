package com.mycodethesaurus.revisitingbeanvalidation.validator.annotation;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.BICValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = BICValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidBIC {
  String message() default "Invalid BIC/SWIFT code";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
