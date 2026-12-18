package br.com.condoconnect.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.condoconnect.dto.CondominiumInvitationResponse;
import br.com.condoconnect.service.CondominiumInvitationService;

/**
 * Controller responsible for public invitation operations.
 */
@RestController
@RequestMapping("/api/invitations")
public class InvitationController {

    private final CondominiumInvitationService invitationService;

    public InvitationController(
            CondominiumInvitationService invitationService) {
        this.invitationService = invitationService;
    }

    @GetMapping("/validate")
    public ResponseEntity<CondominiumInvitationResponse> validateInvitation(
            @RequestParam("token") String token) {

        CondominiumInvitationResponse response =
                invitationService.getInvitationByToken(token);

        return ResponseEntity.ok(response);
    }
}