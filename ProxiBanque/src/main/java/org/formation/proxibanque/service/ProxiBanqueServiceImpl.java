package org.formation.proxibanque.service;

import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProxiBanqueServiceImpl implements ProxiBanqueService {
    @Override
    public Optional<ClientDto> getClient(Long id) {
        return Optional.empty();
    }

    @Override
    public ClientDto createClient(ClientCreateDto dto) {
        return null;
    }

    @Override
    public Optional<ClientDto> updateClient(Long id, ClientUpdateDto dto) {
        return Optional.empty();
    }

    @Override
    public void deleteClient(Long id) {

    }
}
