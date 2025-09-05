package co.com.crediya.api.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import static co.com.crediya.api.constants.ValidationMessages.DATE_FORMAT;
import static co.com.crediya.api.constants.ValidationMessages.VALID_DATE;
import static co.com.crediya.api.constants.ValidationMessages.VALID_DATE_FORMAT;

public class DateValidator implements ConstraintValidator<Date, String> {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private String fieldName;

    @Override
    public void initialize(Date constraintAnnotation) {
        this.fieldName = constraintAnnotation.fieldName();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }

        context.disableDefaultConstraintViolation();

        if (!value.matches(DATE_FORMAT)) {
            context.buildConstraintViolationWithTemplate(String.format(VALID_DATE_FORMAT, fieldName))
                    .addConstraintViolation();
            return false;
        }

        try {
            LocalDate.parse(value, FORMATTER);
        } catch (DateTimeParseException e) {
            context.buildConstraintViolationWithTemplate(String.format(VALID_DATE, fieldName))
                    .addConstraintViolation();
            return false;
        }

        return true;
    }

}
