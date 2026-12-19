package br.com.condoconnect.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.condoconnect.dto.CondominiumUserResponse;
import br.com.condoconnect.enums.CondominiumRole;
import br.com.condoconnect.enums.SystemRole;
import br.com.condoconnect.exception.ResourceNotFoundException;
import br.com.condoconnect.model.CondominiumUser;
import br.com.condoconnect.model.User;
import br.com.condoconnect.repository.CondominiumRepository;
import br.com.condoconnect.repository.CondominiumUserRepository;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@Service
public class CondominiumUserService {

    private final CondominiumUserRepository condominiumUserRepository;
    private final CondominiumRepository condominiumRepository;

    public CondominiumUserService(
            CondominiumUserRepository condominiumUserRepository,
            CondominiumRepository condominiumRepository) {

        this.condominiumUserRepository = condominiumUserRepository;
        this.condominiumRepository = condominiumRepository;
    }

    /**
     * Returns all users associated with a condominium.
     *
     * @param condominiumId condominium identifier
     * @return list of condominium users
     */
    @Transactional(readOnly = true)
    public List<CondominiumUserResponse> getCondominiumUsers(
            Long condominiumId) {

        condominiumRepository.findById(condominiumId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Condominium not found."));

        User authenticatedUser = getAuthenticatedUser();

        if (!hasManagementPermission(authenticatedUser, condominiumId)) {
            throw new AccessDeniedException(
                    "You are not authorized to manage users in this condominium.");
        }

        return condominiumUserRepository
                .findAllByCondominium_Id(condominiumId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private User getAuthenticatedUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    private boolean hasManagementPermission(
            User user, Long condominiumId) {

        if (user.getSystemRole() == SystemRole.ROOT) {
            return true;
        }

        List<CondominiumUser> associations =
                condominiumUserRepository
                        .findAllByUser_IdAndActiveTrue(user.getId());

        for (CondominiumUser association : associations) {

            if (association.getRoles().contains(
                    CondominiumRole.ADMINISTRATOR)) {
                return true;
            }

            if (association.getCondominium().getId().equals(condominiumId)
                    && association.getRoles().contains(
                            CondominiumRole.SYNDIC)) {
                return true;
            }
        }

        return false;
    }

    private CondominiumUserResponse convertToResponse(
            CondominiumUser condominiumUser) {

        CondominiumUserResponse response =
                new CondominiumUserResponse();

        response.setId(condominiumUser.getId());
        response.setUserId(condominiumUser.getUser().getId());
        response.setName(condominiumUser.getUser().getName());
        response.setEmail(condominiumUser.getUser().getEmail());
        response.setRoles(condominiumUser.getRoles());
        response.setActive(condominiumUser.getActive());
        response.setCreatedAt(condominiumUser.getCreatedAt());

        return response;
    }
}