package org.formation.proxibanque.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "Client cannot be null.")
    @OneToOne // we only implemented current accounts
    private Client client;
    @PositiveOrZero(message = "Balance must be superior or equal to zero.")
    private Integer balance;
    @NotBlank(message = "Date cannot be null.")
    private Date openingDate;
}
