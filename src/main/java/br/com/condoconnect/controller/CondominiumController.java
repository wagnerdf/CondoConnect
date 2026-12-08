package br.com.condoconnect.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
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
    
    /**
     * Retrieves all registered condominiums.
     */
    @GetMapping
    public ResponseEntity<List<CondominiumResponse>> findAll() {

        List<CondominiumResponse> condominiums =
                condominiumService.findAll();

        return ResponseEntity.ok(condominiums);
    }
    
    /**
     * Retrieves a condominium by its ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CondominiumResponse> findById(
            @PathVariable("id") Long id) {

        CondominiumResponse response = condominiumService.findById(id);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Updates an existing condominium.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CondominiumResponse> update(
            @PathVariable("id") Long id,
            @Valid @RequestBody CondominiumRequest request) {

        CondominiumResponse response = condominiumService.update(id, request);

        return ResponseEntity.ok(response);
    }
    
    /**
     * Deletes an existing condominium by its ID.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable("id") Long id) {

        condominiumService.delete(id);

        return ResponseEntity.noContent().build();
    }
}