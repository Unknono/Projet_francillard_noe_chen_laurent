package org.formation.proxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.exception.ClientNotFoundException;
import org.formation.proxibanque.mapper.ClientMapper;
import org.formation.proxibanque.repository.ProxiBanqueRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProxiBanqueServiceImpl implements ProxiBanqueService {

    private final ProxiBanqueRepository repository;
    private final ClientMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public List<ClientDto> allClients() {
        return repository.findAll().stream().map(mapper::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ClientDto getClient(Long id) {
        return mapper.toDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public ClientDto createClient(ClientCreateDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Override
    @Transactional
    public ClientDto updateClient(Long id, ClientUpdateDto dto) {
        Client existing = findOrThrow(id);
        mapper.updateEntity(existing, dto);
        return mapper.toDto(existing);
    }

    @Override
    @Transactional
    public void deleteClient(Long id) {
        repository.delete(findOrThrow(id));
    }

    private Client findOrThrow(Long id) {
        return repository.findById(id).orElseThrow(() -> new ClientNotFoundException(id));
    }
}
