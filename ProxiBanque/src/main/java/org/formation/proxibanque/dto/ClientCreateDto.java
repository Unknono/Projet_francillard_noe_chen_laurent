package org.formation.proxibanque.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record ClientCreateDto(
        @NotBlank(message = "Last name cannot be null.")
        String lastName,
        @NotBlank(message = "First name cannot be null.")
        String firstName,
        @NotBlank(message = "Address cannot be null.")
        String address,
        @Positive(message = "Postcode should be positive and 5-digits long.")
        Integer postCode,
        @NotBlank(message = "City cannot be null.")
        String city,
        @NotBlank(message = "Phone cannot be null.")
        String phone) { }
