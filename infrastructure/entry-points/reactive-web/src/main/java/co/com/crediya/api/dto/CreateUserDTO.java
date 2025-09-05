package co.com.crediya.api.dto;

import co.com.crediya.api.validator.Date;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

import static co.com.crediya.api.constants.ValidationMessages.ADDRESS_MAX;
import static co.com.crediya.api.constants.ValidationMessages.BIRTHDATE_FIELD_NAME;
import static co.com.crediya.api.constants.ValidationMessages.EMAIL_FORMAT;
import static co.com.crediya.api.constants.ValidationMessages.IDENTIFICATION_NUMBERS;
import static co.com.crediya.api.constants.ValidationMessages.IDENTIFICATION_REQUIRED;
import static co.com.crediya.api.constants.ValidationMessages.LASTNAME_INVALID;
import static co.com.crediya.api.constants.ValidationMessages.LASTNAME_REQUIRED;
import static co.com.crediya.api.constants.ValidationMessages.MAIL_INVALID;
import static co.com.crediya.api.constants.ValidationMessages.MAIL_REQUIRED;
import static co.com.crediya.api.constants.ValidationMessages.NAME_INVALID;
import static co.com.crediya.api.constants.ValidationMessages.NAME_REQUIRED;
import static co.com.crediya.api.constants.ValidationMessages.ONLY_LETTERS_N_SPACES;
import static co.com.crediya.api.constants.ValidationMessages.ONLY_NUMBERS;
import static co.com.crediya.api.constants.ValidationMessages.PHONE_NUMBERS;
import static co.com.crediya.api.constants.ValidationMessages.SALARY_REQUIRED;

public record CreateUserDTO(
        @NotNull(message = IDENTIFICATION_REQUIRED)
        @Pattern(regexp = ONLY_NUMBERS, message = IDENTIFICATION_NUMBERS)
        String identification,

        @NotBlank(message = NAME_REQUIRED)
        @Pattern(regexp = ONLY_LETTERS_N_SPACES, message = NAME_INVALID)
        String name,

        @NotBlank(message = LASTNAME_REQUIRED)
        @Pattern(regexp = ONLY_LETTERS_N_SPACES, message = LASTNAME_INVALID)
        String lastname,

        @Date(fieldName = BIRTHDATE_FIELD_NAME)
        String birthdate,

        @Size(max = 200, message = ADDRESS_MAX)
        String address,

        @Pattern(regexp = ONLY_NUMBERS, message = PHONE_NUMBERS)
        String phone,

        @NotBlank(message = MAIL_REQUIRED)
        @Email(regexp = EMAIL_FORMAT, message = MAIL_INVALID)
        String mail,

        @NotNull(message = SALARY_REQUIRED)
        BigDecimal salary) {



}
