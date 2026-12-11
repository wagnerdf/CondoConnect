package br.com.condoconnect.dto;

import java.time.LocalDateTime;

import br.com.condoconnect.enums.CondominiumRole;
import br.com.condoconnect.enums.InvitationStatus;

/**
 * Data Transfer Object responsible for returning condominium
 * invitation information to the client.
 *
 * Does not expose the invitation security token.
 */
public class CondominiumInvitationResponse {

    private Long id;
    private String email;
    private Long condominiumId;
    private CondominiumRole role;
    private InvitationStatus status;
    private LocalDateTime expiresAt;
    private LocalDateTime createdAt;

    public CondominiumInvitationResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getCondominiumId() {
        return condominiumId;
    }

    public void setCondominiumId(Long condominiumId) {
        this.condominiumId = condominiumId;
    }

    public CondominiumRole getRole() {
        return role;
    }

    public void setRole(CondominiumRole role) {
        this.role = role;
    }

    public InvitationStatus getStatus() {
        return status;
    }

    public void setStatus(InvitationStatus status) {
        this.status = status;
    }

    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(LocalDateTime expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
