package org.formation.proxibanque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Entity
@Table(
        name = "client",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_client_identity",
                columnNames = {"last_name", "first_name", "address", "post_code", "city", "phone"}
        )
)
@Data
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Last name cannot be null.")
    private String lastName;
    @NotBlank(message = "First name cannot be null.")
    private String firstName;
    @NotBlank(message = "Address cannot be null.")
    private String address;
    @Positive(message = "Postcode should be positive and 5-digits long.")
    private Integer postCode;
    @NotBlank(message = "City cannot be null.")
    private String city;
    @NotBlank(message = "Phone cannot be null.")
    private String phone;
}
