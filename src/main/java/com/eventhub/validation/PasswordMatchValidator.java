package com.eventhub.validation;

import com.eventhub.dto.RegisterDto;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PasswordMatchValidator implements ConstraintValidator<PasswordMatch, RegisterDto> {

  @Override
  public boolean isValid(RegisterDto dto, ConstraintValidatorContext context) {
    if (dto == null) {
      return true;
    }
    if (dto.getPassword() == null || !dto.getPassword().equals(dto.getConfirmPassword())) {
      context.disableDefaultConstraintViolation();
      context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
          .addPropertyNode("confirmPassword")
          .addConstraintViolation();
      return false;
    }
    return true;
  }
}
