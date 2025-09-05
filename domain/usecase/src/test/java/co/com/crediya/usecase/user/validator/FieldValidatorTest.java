package co.com.crediya.usecase.user.validator;

import co.com.crediya.usecase.user.exceptions.BusinessException;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

import java.math.BigDecimal;
import java.time.LocalDate;

import static co.com.crediya.usecase.user.constants.BussinessMessages.BIRTHDATE_PAST;
import static co.com.crediya.usecase.user.constants.BussinessMessages.VALID_SALARY;

public class FieldValidatorTest {

    @Test
    void validateBirthDate_shouldPass_whenDateIsPast() {
        LocalDate pastDate = LocalDate.now().minusYears(5);

        StepVerifier.create(FieldValidator.validateBirthDate(pastDate)).verifyComplete();
    }

    @Test
    void validateBirthDate_shouldFail_whenDateIsTodayOrFuture() {
        LocalDate today = LocalDate.now();

        StepVerifier.create(FieldValidator.validateBirthDate(today)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(BIRTHDATE_PAST))
                .verify();
    }

    @Test
    void validateSalary_shouldPass_whenSalaryWithinRange() {
        BigDecimal validSalary = BigDecimal.valueOf(5_000_000);

        StepVerifier.create(FieldValidator.validateSalary(validSalary)).verifyComplete();
    }

    @Test
    void validateSalary_shouldFail_whenSalaryIsNegative() {
        BigDecimal invalidSalary = BigDecimal.valueOf(-1);

        StepVerifier.create(FieldValidator.validateSalary(invalidSalary)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(VALID_SALARY))
                .verify();
    }

    @Test
    void validateSalary_shouldFail_whenSalaryIsTooHigh() {
        BigDecimal invalidSalary = BigDecimal.valueOf(20_000_000);

        StepVerifier.create(FieldValidator.validateSalary(invalidSalary)).expectErrorMatches(throwable ->
                        throwable instanceof BusinessException && throwable.getMessage().equals(VALID_SALARY))
                .verify();
    }

}
