package br.com.condoconnect.dto;

import br.com.condoconnect.enums.CondominiumRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object responsible for receiving the data
 * required to request an invitation to join a condominium.
 *
 * Contains the guest's email address and the authorized role.
 * Other invitation details are defined by the backend.
 */
public class CondominiumInvitationRequest {

	/** Email address of the person receiving the invitation. */
    @NotNull(message = "O e-mail é obrigatório")
    @Email(message = "Informe um e-mail válido")
    @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres")
    private String email;

    /** Role authorized to join the condominium. */
    @NotNull(message = "O perfil é obrigatório")
    private CondominiumRole role;

    public CondominiumInvitationRequest() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CondominiumRole getRole() {
        return role;
    }

    public void setRole(CondominiumRole role) {
        this.role = role;
    }
}
