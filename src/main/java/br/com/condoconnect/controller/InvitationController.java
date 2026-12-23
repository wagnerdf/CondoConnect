package br.com.condoconnect.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.condoconnect.dto.CondominiumInvitationResponse;
import br.com.condoconnect.dto.InvitationAcceptanceRequest;
import br.com.condoconnect.service.CondominiumInvitationService;
import jakarta.validation.Valid;

/**
*REST controller responsible for handling public condominium invitation operations.
*
*Provides endpoints for validating invitation tokens and accepting
*invitations through user registration.
*/
@RestController
@RequestMapping("/api/invitations")
public class InvitationController {

    private final CondominiumInvitationService invitationService;

    /**
    *Creates a new invitation controller.
	*
    *@param invitationService service responsible for invitation operations
    */
    public InvitationController(
            CondominiumInvitationService invitationService) {
        this.invitationService = invitationService;
    }

    /**
    *Validates an invitation using its security token.
	*
    *@param token invitation security token
    *@return HTTP 200 response containing the invitation information
    */
    @GetMapping("/validate")
    public ResponseEntity<CondominiumInvitationResponse> validateInvitation(
            @RequestParam("token") String token) {

        CondominiumInvitationResponse response =
                invitationService.getInvitationByToken(token);

        return ResponseEntity.ok(response);
    }
    
    /**
    *Accepts an invitation and registers the invited user.
	*
    *@param token invitation security token
    *@param request user registration information
    *@return HTTP 201 response containing the accepted invitation
    */
    @PostMapping("/accept")
    public ResponseEntity<CondominiumInvitationResponse> acceptInvitation(
            @RequestParam("token") String token,
            @Valid @RequestBody InvitationAcceptanceRequest request) {

        CondominiumInvitationResponse response =
                invitationService.acceptInvitation(token, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}