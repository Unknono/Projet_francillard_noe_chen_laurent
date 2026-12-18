package org.formation.proxibanque.dto;

import jakarta.validation.constraints.Positive;

public record ClientUpdateDto(
        String lastName,
        String firstName,
        String address,
        @Positive(message = "Postcode should be positive and 5-digits long.")
        Integer postCode,
        String city,
        String phone) { }
