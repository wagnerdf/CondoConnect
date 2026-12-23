package br.com.condoconnect.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.condoconnect.dto.CondominiumUserResponse;
import br.com.condoconnect.service.CondominiumUserService;

/**
*REST controller responsible for managing condominium user associations.
*
*Provides endpoints for retrieving users associated with a specific
*condominium.
*/
@RestController
@RequestMapping("/api/condominiums/{condominiumId}/users")
public class CondominiumUserController {

    private final CondominiumUserService condominiumUserService;

    /**
    *Creates a new condominium user controller.
	*
    *@param condominiumUserService service responsible for condominium user operations
    */
    public CondominiumUserController(
            CondominiumUserService condominiumUserService) {
        this.condominiumUserService = condominiumUserService;
    }

    /**
     * Returns all users associated with a condominium.
     *
     *@param condominiumId identifier of the condominium
	 *@return HTTP 200 response containing the list of condominium users
     */
    @GetMapping
    public ResponseEntity<List<CondominiumUserResponse>> getCondominiumUsers(
            @PathVariable("condominiumId") Long condominiumId) {

        List<CondominiumUserResponse> users =
                condominiumUserService.getCondominiumUsers(condominiumId);

        return ResponseEntity.ok(users);
    }
}