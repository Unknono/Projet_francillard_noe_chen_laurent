package org.formation.proxibanque.controller;

import jakarta.validation.Valid;
import org.formation.proxibanque.dto.ClientCreateDto;
import org.formation.proxibanque.dto.ClientDto;
import org.formation.proxibanque.dto.ClientUpdateDto;
import org.formation.proxibanque.service.ProxiBanqueService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

public class ProxiBanqueController {
    private final ProxiBanqueService service;

    @PostMapping
    ClientDto createClient(@RequestBody @Valid ClientCreateDto dto) {
        return service.createClient(dto);
    }

    @GetMapping("{id}")
    ResponseEntity<ClientDto> getClient(@PathVariable Long id) {
        return service.getClient(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("{id}")
    ResponseEntity<ClientDto> updateClient(@PathVariable Long id, @RequestBody @Valid ClientUpdateDto dto) {
        return service.updateClient(id, dto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> deleteClient(@PathVariable Long id) {
        service.deleteClient(id);
        return ResponseEntity.noContent().build();
    }
}
