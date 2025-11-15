package uz.sqb.sqb_test.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import uz.sqb.sqb_test.validation.handler.ValidAmountHandler;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ValidAmountHandler.class)
public @interface ValidAmount {

    String message() default "VALID_AMOUNT_ERROR: amount value is not valid";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
