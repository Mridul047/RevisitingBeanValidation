package com.mycodethesaurus.revisitingbeanvalidation.validator.annotation;

import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.RefundValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = RefundValidator.class)
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRefund {
  String message() default "Refund amount cannot exceed original transaction amount";

  Class<?>[] groups() default {};

  Class<? extends Payload>[] payload() default {};
}
