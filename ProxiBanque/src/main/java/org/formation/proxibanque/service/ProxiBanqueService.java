package org.formation.proxibanque.service;

import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;

import java.util.Optional;

public interface ProxiBanqueService {
    Optional<ClientDto> getClient(Long id);
    ClientDto createClient(ClientCreateDto dto);
    Optional<ClientDto> updateClient(Long id, ClientUpdateDto dto); // attention
    void deleteClient(Long id);
}
