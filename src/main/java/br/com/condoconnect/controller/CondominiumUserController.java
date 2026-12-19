package br.com.condoconnect.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.condoconnect.dto.CondominiumUserResponse;
import br.com.condoconnect.service.CondominiumUserService;

@RestController
@RequestMapping("/api/condominiums/{condominiumId}/users")
public class CondominiumUserController {

    private final CondominiumUserService condominiumUserService;

    public CondominiumUserController(
            CondominiumUserService condominiumUserService) {
        this.condominiumUserService = condominiumUserService;
    }

    /**
     * Returns all users associated with a condominium.
     *
     * @param condominiumId condominium identifier
     * @return list of condominium users
     */
    @GetMapping
    public ResponseEntity<List<CondominiumUserResponse>> getCondominiumUsers(
            @PathVariable("condominiumId") Long condominiumId) {

        List<CondominiumUserResponse> users =
                condominiumUserService.getCondominiumUsers(condominiumId);

        return ResponseEntity.ok(users);
    }
}