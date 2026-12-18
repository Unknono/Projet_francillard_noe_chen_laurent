package org.formation.proxibanque.service;

import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;

public interface ProxiBanqueService {
    // client operations
    ClientDto getClient(Long id);
    ClientDto createClient(ClientCreateDto dto);
    ClientDto updateClient(Long id, ClientUpdateDto dto);
    void deleteClient(Long id);

    // payment operations

}
