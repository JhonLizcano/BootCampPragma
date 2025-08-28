package co.com.crediya.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UserEntity {

    @Id
    private Long identification;
    private String name;
    private String lastname;
    private LocalDate birthdate;
    private String address;
    private Integer phone;
    @Column(unique = true)
    private String mail;
    private BigDecimal salary;

}
