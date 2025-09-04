package ra.com.model.entity;

import lombok.*;
import ra.com.utils.validator.annotation.UniqueEmail;
import ra.com.utils.validator.annotation.UniquePhone;
import ra.com.utils.validator.annotation.UniqueUsername;

import javax.persistence.*;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    private String password;

    private String email;

    private String phone;

    private Boolean status = true;

    @Enumerated(EnumType.STRING)
    private Role role;
}
