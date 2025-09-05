package co.com.crediya.usecase.user.validator;

import co.com.crediya.usecase.user.exceptions.BusinessException;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.time.LocalDate;

import static co.com.crediya.usecase.user.constants.BussinessMessages.BIRTHDATE_PAST;
import static co.com.crediya.usecase.user.constants.BussinessMessages.VALID_SALARY;

public class FieldValidator {

    public static Mono<Void> validateBirthDate(LocalDate birthDate) {
        if (!birthDate.isBefore(LocalDate.now())) {
            return Mono.error(new BusinessException(BIRTHDATE_PAST));
        }
        return Mono.empty();
    }

    public static Mono<Void> validateSalary(BigDecimal salary) {
        if (salary.compareTo(BigDecimal.ZERO) < 0 || salary.compareTo(BigDecimal.valueOf(15_000_000)) > 0) {
            return Mono.error(new BusinessException(VALID_SALARY));
        }
        return Mono.empty();
    }

}
