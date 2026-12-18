package org.formation.proxibanque.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;
import org.formation.proxibanque.service.ProxiBanqueService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("clients")
@RequiredArgsConstructor
public class ProxiBanqueController {

    private final ProxiBanqueService service;

    @GetMapping
    List<ClientDto> getClients() {
        return service.allClients();
    }

    @GetMapping("{id}")
    ClientDto getClient(@PathVariable Long id) {
        return service.getClient(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    ClientDto createClient(@RequestBody @Valid ClientCreateDto dto) {
        return service.createClient(dto);
    }

    @PatchMapping("{id}")
    ClientDto updateClient(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.updateClient(id, dto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteClient(@PathVariable Long id) {
        service.deleteClient(id);
    }
}
