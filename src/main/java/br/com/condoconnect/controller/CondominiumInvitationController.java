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

@RestController
@RequestMapping("/api/condominiums/{condominiumId}/invitations")
public class CondominiumInvitationController {

    private final CondominiumInvitationService invitationService;

    public CondominiumInvitationController(
            CondominiumInvitationService invitationService) {
        this.invitationService = invitationService;
    }

    @PostMapping
    public ResponseEntity<CondominiumInvitationResponse> createInvitation(
    		@PathVariable("condominiumId") Long condominiumId,
            @Valid @RequestBody CondominiumInvitationRequest request) {

        CondominiumInvitationResponse response =
                invitationService.createInvitation(condominiumId, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    
    @GetMapping
    public ResponseEntity<List<CondominiumInvitationResponse>> getInvitations(
            @PathVariable("condominiumId") Long condominiumId) {

        List<CondominiumInvitationResponse> invitations =
                invitationService.getInvitations(condominiumId);

        return ResponseEntity.ok(invitations);
    }
}
