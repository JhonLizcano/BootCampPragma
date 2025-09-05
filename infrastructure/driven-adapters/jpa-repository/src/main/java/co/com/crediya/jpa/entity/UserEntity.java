package co.com.crediya.jpa.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = "User")
public class UserEntity {

    @Id
    private Long id;
    private Long identification;
    private String name;
    private String lastname;
    private LocalDate birthdate;
    private String address;
    private Integer phone;
    private String mail;
    private BigDecimal salary;

}
