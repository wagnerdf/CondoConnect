package br.com.condoconnect.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.condoconnect.dto.CondominiumInvitationRequest;
import br.com.condoconnect.dto.CondominiumInvitationResponse;
import br.com.condoconnect.service.CondominiumInvitationService;
import jakarta.validation.Valid;

/**
*REST controller responsible for managing condominium invitations.
*
*Provides endpoints for creating new invitations and retrieving
*invitations associated with a specific condominium.
*/
@RestController
@RequestMapping("/api/condominiums/{condominiumId}/invitations")
public class CondominiumInvitationController {

    private final CondominiumInvitationService invitationService;

    /**
    *Creates a new condominium invitation controller.
	*
    *@param invitationService service responsible for invitation operations
    */
    public CondominiumInvitationController(
            CondominiumInvitationService invitationService) {
        this.invitationService = invitationService;
    }

    /**
    *Creates a new invitation for a condominium.
	*
    *@param condominiumId identifier of the destination condominium
    *@param request invitation data submitted by the client
    *@return HTTP 201 response containing the created invitation
    */
    @PostMapping
    public ResponseEntity<CondominiumInvitationResponse> createInvitation(
    		@PathVariable("condominiumId") Long condominiumId,
            @Valid @RequestBody CondominiumInvitationRequest request) {

        CondominiumInvitationResponse response =
                invitationService.createInvitation(condominiumId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    /**
    *Retrieves all invitations associated with a condominium.
	*
    *@param condominiumId identifier of the condominium
    *@return HTTP 200 response containing the list of invitations
    */
    @GetMapping
    public ResponseEntity<List<CondominiumInvitationResponse>> getInvitations(
            @PathVariable("condominiumId") Long condominiumId) {

        List<CondominiumInvitationResponse> invitations =
                invitationService.getInvitations(condominiumId);

        return ResponseEntity.ok(invitations);
    }
}
