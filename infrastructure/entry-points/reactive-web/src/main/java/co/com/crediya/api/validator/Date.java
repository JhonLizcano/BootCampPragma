package co.com.crediya.api.validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static co.com.crediya.api.constants.ValidationMessages.DEFAULT_DATE;
import static co.com.crediya.api.constants.ValidationMessages.DEFAULT_FIELD_NAME;

@Documented
@Constraint(validatedBy = DateValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Date {

    String message() default DEFAULT_DATE;
    String fieldName() default DEFAULT_FIELD_NAME;
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};

}
