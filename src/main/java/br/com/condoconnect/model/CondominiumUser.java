package br.com.condoconnect.model;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import br.com.condoconnect.enums.CondominiumRole;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

/**
 * Represents the association between a user and a condominium.
 *
 * A user can belong to multiple condominiums and have multiple
 * roles within the same condominium.
 */
@Entity
@Table(
    name = "condominium_user",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_condominium_user",
            columnNames = {"user_id", "condominium_id"}
        )
    }
)
public class CondominiumUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "condominium_id", nullable = false)
    private Condominium condominium;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
        name = "condominium_user_roles",
        joinColumns = @JoinColumn(name = "condominium_user_id"),
        uniqueConstraints = {
            @UniqueConstraint(
                name = "uk_condominium_user_role",
                columnNames = {"condominium_user_id", "role"}
            )
        }
    )
    @Enumerated(EnumType.STRING)
    @Column(name = "role", nullable = false, length = 30)
    private Set<CondominiumRole> roles = new HashSet<>();

    @Column(name = "active", nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    /**
     * Automatically sets the association creation date before persistence.
     */
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
    }

    public CondominiumUser() {
    }

    // Getters and setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Condominium getCondominium() {
        return condominium;
    }

    public void setCondominium(Condominium condominium) {
        this.condominium = condominium;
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