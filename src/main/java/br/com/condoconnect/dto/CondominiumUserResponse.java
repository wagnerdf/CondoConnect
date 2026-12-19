package br.com.condoconnect.dto;

import java.time.LocalDateTime;
import java.util.Set;

import br.com.condoconnect.enums.CondominiumRole;

/**
 * Data Transfer Object representing a user's association
 * with a condominium.
 */
public class CondominiumUserResponse {

    private Long id;
    private Long userId;
    private String name;
    private String email;
    private Set<CondominiumRole> roles;
    private Boolean active;
    private LocalDateTime createdAt;

    public CondominiumUserResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Set<CondominiumRole> getRoles() {
        return roles;
    }

    public void setRoles(Set<CondominiumRole> roles) {
        this.roles = roles;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
