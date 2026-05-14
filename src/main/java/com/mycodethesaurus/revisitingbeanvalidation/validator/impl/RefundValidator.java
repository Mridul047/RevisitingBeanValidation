package com.mycodethesaurus.revisitingbeanvalidation.validator.impl;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.RefundRequest;
import com.mycodethesaurus.revisitingbeanvalidation.validator.annotation.ValidRefund;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RefundValidator implements ConstraintValidator<ValidRefund, RefundRequest> {

  @Override
  public boolean isValid(RefundRequest request, ConstraintValidatorContext context) {
    if (request == null) {
      return true;
    }

    if (request.getRefundAmount() == null || request.getOriginalAmount() == null) {
      return true;
    }

    // Check that refund amount does not exceed original amount
    return request.getRefundAmount().compareTo(request.getOriginalAmount()) <= 0;
  }
}
