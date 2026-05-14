package com.mycodethesaurus.revisitingbeanvalidation.validator;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;

import com.mycodethesaurus.revisitingbeanvalidation.dto.request.RefundRequest;
import com.mycodethesaurus.revisitingbeanvalidation.validator.impl.RefundValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RefundValidatorTest {
  private RefundValidator validator;
  private ConstraintValidatorContext context;

  @BeforeEach
  void setUp() {
    validator = new RefundValidator();
    context = mock(ConstraintValidatorContext.class);
  }

  @Test
  void refundLessThanOriginal_shouldReturnTrue() {
    RefundRequest request = new RefundRequest();
    request.setRefundAmount(new BigDecimal("50.00"));
    request.setOriginalAmount(new BigDecimal("100.00"));

    assertTrue(validator.isValid(request, context));
  }

  @Test
  void refundEqualToOriginal_shouldReturnTrue() {
    RefundRequest request = new RefundRequest();
    request.setRefundAmount(new BigDecimal("100.00"));
    request.setOriginalAmount(new BigDecimal("100.00"));

    assertTrue(validator.isValid(request, context));
  }

  @Test
  void refundExceedsOriginal_shouldReturnFalse() {
    RefundRequest request = new RefundRequest();
    request.setRefundAmount(new BigDecimal("150.00"));
    request.setOriginalAmount(new BigDecimal("100.00"));

    assertFalse(validator.isValid(request, context));
  }

  @Test
  void nullRefundAmount_shouldReturnTrue() {
    RefundRequest request = new RefundRequest();
    request.setRefundAmount(null);
    request.setOriginalAmount(new BigDecimal("100.00"));

    assertTrue(validator.isValid(request, context));
  }

  @Test
  void nullOriginalAmount_shouldReturnTrue() {
    RefundRequest request = new RefundRequest();
    request.setRefundAmount(new BigDecimal("50.00"));
    request.setOriginalAmount(null);

    assertTrue(validator.isValid(request, context));
  }

  @Test
  void nullRequest_shouldReturnTrue() {
    assertTrue(validator.isValid(null, context));
  }
}
