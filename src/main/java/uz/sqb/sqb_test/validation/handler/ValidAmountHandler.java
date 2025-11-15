package uz.sqb.sqb_test.validation.handler;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import uz.sqb.sqb_test.validation.ValidAmount;

import java.util.Objects;

public class ValidAmountHandler implements ConstraintValidator<ValidAmount, Long> {
    @Override
    public boolean isValid(Long amount, ConstraintValidatorContext constraintValidatorContext) {
        return Objects.nonNull(amount) && amount > 0 && amount <= 124500000;
    }
}
