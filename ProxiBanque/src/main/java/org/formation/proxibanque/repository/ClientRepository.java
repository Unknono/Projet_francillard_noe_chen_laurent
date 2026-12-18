package org.formation.proxibanque.repository;

import org.formation.proxibanque.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {
    boolean existsByLastNameAndFirstNameAndAddressAndPostCodeAndCityAndPhone(
            String lastName, String firstName, String address,
            Integer postCode, String city, String phone);
}
