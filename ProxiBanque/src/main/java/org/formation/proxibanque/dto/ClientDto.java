package org.formation.proxibanque.dto;

public record ClientDto(
        Long id,
        String lastName,
        String firstName,
        String address,
        Integer postCode,
        String city,
        String phone) { }
