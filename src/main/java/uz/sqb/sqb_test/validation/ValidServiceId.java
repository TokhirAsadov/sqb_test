package uz.sqb.sqb_test.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import uz.sqb.sqb_test.validation.handler.ValidServiceIdHandler;

import java.lang.annotation.*;

@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = ValidServiceIdHandler.class)
public @interface ValidServiceId {

    String message() default "Service is not found";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

}
