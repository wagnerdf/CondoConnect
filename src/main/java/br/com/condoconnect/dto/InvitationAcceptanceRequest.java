package br.com.condoconnect.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Data Transfer Object for accepting a condominium invitation.
 */
public class InvitationAcceptanceRequest {

    @NotBlank(message = "Name is required.")
    @Size(max = 150, message = "Name must not exceed 150 characters.")
    private String name;

    @NotBlank(message = "Password is required.")
    @Size(min = 8, max = 100,
            message = "Password must contain between 8 and 100 characters.")
    private String password;

    public InvitationAcceptanceRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
