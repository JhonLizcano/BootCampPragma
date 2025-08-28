package co.com.crediya.api.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record EditUserDTO(Long identification, String name, String lastname, LocalDate birthdate, String address,
                          Integer phone, String mail, BigDecimal salary) {



}
