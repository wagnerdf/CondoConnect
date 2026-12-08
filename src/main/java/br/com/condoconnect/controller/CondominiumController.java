package br.com.condoconnect.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

import br.com.condoconnect.dto.CondominiumRequest;
import br.com.condoconnect.dto.CondominiumResponse;
import br.com.condoconnect.service.CondominiumService;

/**
 * Handles REST API requests for condominium operations.
 */
@RestController
@RequestMapping("/api/condominiums")
public class CondominiumController {

    private final CondominiumService condominiumService;

    public CondominiumController(CondominiumService condominiumService) {
        this.condominiumService = condominiumService;
    }

    /**
     * Creates a new condominium.
     */
    @PostMapping
    public ResponseEntity<CondominiumResponse> create(
            @Valid @RequestBody CondominiumRequest request) {

        CondominiumResponse response = condominiumService.create(request);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(response.getId())
                .toUri();

        return ResponseEntity.created(location).body(response);
    }
}