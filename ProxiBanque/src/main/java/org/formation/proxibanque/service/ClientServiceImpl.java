package org.formation.proxibanque.service;

import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.controller.ControllerExceptionHandler;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;
import org.formation.proxibanque.entity.Client;
import org.formation.proxibanque.exception.ClientNotFoundException;
import org.formation.proxibanque.exception.DuplicateClientException;
import org.formation.proxibanque.mapper.ClientMapper;
import org.formation.proxibanque.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClientServiceImpl implements ClientService {

    private final ClientRepository repository;
    private final ClientMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public ClientDto getClient(Long id) {
        return mapper.toDto(findOrThrow(id));
    }

    @Override
    @Transactional
    public ClientDto createClient(ClientCreateDto dto) {
        if (repository.existsByLastNameAndFirstNameAndAddressAndPostCodeAndCityAndPhone(
                dto.lastName(), dto.firstName(), dto.address(),
                dto.postCode(), dto.city(), dto.phone())) {
            throw new DuplicateClientException("This client already exists.");
        }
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
