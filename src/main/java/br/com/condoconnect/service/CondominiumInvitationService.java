package br.com.condoconnect.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import br.com.condoconnect.dto.CondominiumInvitationRequest;
import br.com.condoconnect.dto.CondominiumInvitationResponse;
import br.com.condoconnect.dto.InvitationAcceptanceRequest;
import br.com.condoconnect.enums.CondominiumRole;
import br.com.condoconnect.enums.InvitationStatus;
import br.com.condoconnect.enums.SystemRole;
import br.com.condoconnect.exception.ResourceNotFoundException;
import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.model.CondominiumInvitation;
import br.com.condoconnect.model.CondominiumUser;
import br.com.condoconnect.model.User;
import br.com.condoconnect.repository.CondominiumInvitationRepository;
import br.com.condoconnect.repository.CondominiumRepository;
import br.com.condoconnect.repository.CondominiumUserRepository;

/**
 * Service responsible for managing condominium invitations.
 *
 * Handles invitation creation, authorization rules and expiration.
 */
@Service
public class CondominiumInvitationService {

    private static final int INVITATION_VALIDITY_DAYS = 7;

    private final CondominiumInvitationRepository invitationRepository;
    private final CondominiumRepository condominiumRepository;
    private final CondominiumUserRepository condominiumUserRepository;
    private final UserService userService;

    public CondominiumInvitationService(
            CondominiumInvitationRepository invitationRepository,
            CondominiumRepository condominiumRepository,
            CondominiumUserRepository condominiumUserRepository,
            UserService userService) {

        this.invitationRepository = invitationRepository;
        this.condominiumRepository = condominiumRepository;
        this.condominiumUserRepository = condominiumUserRepository;
        this.userService = userService;
    }

    /**
     * Creates a new condominium invitation.
     *
     * @param condominiumId destination condominium identifier
     * @param authorizedByUser authenticated user authorizing the invitation
     * @param request invitation data
     * @return created invitation information
     */
    @Transactional
    public CondominiumInvitationResponse createInvitation(
            Long condominiumId,
            CondominiumInvitationRequest request) {

    	Authentication authentication =
    	        SecurityContextHolder.getContext().getAuthentication();

    	if (authentication == null
    	        || !authentication.isAuthenticated()
    	        || !(authentication.getPrincipal() instanceof User)) {
    	    throw new IllegalStateException("Authenticated user not found.");
    	}

    	User authorizedByUser = (User) authentication.getPrincipal();
    	
        Condominium condominium = condominiumRepository.findById(condominiumId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Condominium not found."));

        boolean isRoot =
                authorizedByUser.getSystemRole() == SystemRole.ROOT;

        List<CondominiumUser> associations =
                condominiumUserRepository.findAllByUser_IdAndActiveTrue(
                        authorizedByUser.getId());

        boolean isAdministrator = associations.stream()
                .anyMatch(association -> association.getRoles()
                        .contains(CondominiumRole.ADMINISTRATOR));

        boolean isSyndic = condominiumUserRepository
                .findByUser_IdAndCondominium_Id(
                        authorizedByUser.getId(), condominiumId)
                .filter(CondominiumUser::getActive)
                .filter(association -> association.getRoles()
                        .contains(CondominiumRole.SYNDIC))
                .isPresent();

        if (!isRoot && !isAdministrator && !isSyndic) {
            throw new AccessDeniedException(
                    "User is not authorized to create invitations.");
        }

        LocalDateTime now = LocalDateTime.now();

        List<CondominiumInvitation> existingInvitations =
                invitationRepository.findAllByEmailAndCondominium_IdAndStatus(
                        request.getEmail(),
                        condominiumId,
                        InvitationStatus.PENDING);

        for (CondominiumInvitation invitation : existingInvitations) {

            if (!invitation.getExpiresAt().isAfter(now)) {
                invitation.setStatus(InvitationStatus.EXPIRED);
                invitationRepository.save(invitation);
            } else {
                throw new IllegalArgumentException(
                        "A pending invitation already exists for this email.");
            }
        }

        CondominiumInvitation invitation = new CondominiumInvitation();

        invitation.setEmail(request.getEmail());
        invitation.setCondominium(condominium);
        invitation.setRole(request.getRole());
        invitation.setAuthorizedBy(authorizedByUser);
        invitation.setStatus(InvitationStatus.PENDING);
        invitation.setExpiresAt(now.plusDays(INVITATION_VALIDITY_DAYS));

        CondominiumInvitation savedInvitation =
                invitationRepository.save(invitation);

        return convertToResponse(savedInvitation);
    }
    
    /**
     * Retrieves all invitations for a condominium.
     *
     * @param condominiumId destination condominium identifier
     * @return list of invitation response data
     */
    @Transactional(readOnly = true)
    public List<CondominiumInvitationResponse> getInvitations(
            Long condominiumId) {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof User)) {
            throw new IllegalStateException("Authenticated user not found.");
        }

        User authenticatedUser = (User) authentication.getPrincipal();

        condominiumRepository.findById(condominiumId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Condominium not found."));

        boolean isRoot =
                authenticatedUser.getSystemRole() == SystemRole.ROOT;

        List<CondominiumUser> associations =
                condominiumUserRepository.findAllByUser_IdAndActiveTrue(
                        authenticatedUser.getId());

        boolean isAdministrator = associations.stream()
                .anyMatch(association -> association.getRoles()
                        .contains(CondominiumRole.ADMINISTRATOR));

        boolean isSyndic = condominiumUserRepository
                .findByUser_IdAndCondominium_Id(
                        authenticatedUser.getId(), condominiumId)
                .filter(CondominiumUser::getActive)
                .filter(association -> association.getRoles()
                        .contains(CondominiumRole.SYNDIC))
                .isPresent();

        if (!isRoot && !isAdministrator && !isSyndic) {
            throw new AccessDeniedException(
                    "User is not authorized to view invitations.");
        }

        return invitationRepository.findAllByCondominium_Id(condominiumId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }
    
    /**
     * Retrieves an invitation using its security token.
     *
     * Updates the invitation status to EXPIRED if its validity period
     * has elapsed and it is still pending.
     *
     * @param token invitation security token
     * @return invitation response data
     */
    @Transactional
    public CondominiumInvitationResponse getInvitationByToken(String token) {

        CondominiumInvitation invitation = invitationRepository
                .findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Invitation not found."));

        if (invitation.getStatus() == InvitationStatus.PENDING
                && !invitation.getExpiresAt().isAfter(LocalDateTime.now())) {

            invitation.setStatus(InvitationStatus.EXPIRED);
            invitationRepository.save(invitation);
        }

        return convertToResponse(invitation);
    }

    /**
     * Converts a CondominiumInvitation entity into a response DTO.
     *
     * @param invitation invitation entity
     * @return invitation response data
     */
    private CondominiumInvitationResponse convertToResponse(
            CondominiumInvitation invitation) {

        CondominiumInvitationResponse response =
                new CondominiumInvitationResponse();

        response.setId(invitation.getId());
        response.setEmail(invitation.getEmail());
        response.setCondominiumId(
                invitation.getCondominium().getId());
        response.setRole(invitation.getRole());
        response.setStatus(invitation.getStatus());
        response.setExpiresAt(invitation.getExpiresAt());
        response.setCreatedAt(invitation.getCreatedAt());

        return response;
    }
    
    /**
     * Accepts a condominium invitation and registers the invited user.
     *
     * @param token invitation token
     * @param request user registration data
     * @return accepted invitation response
     */
    @Transactional(noRollbackFor = ResponseStatusException.class)
    public CondominiumInvitationResponse acceptInvitation(
            String token,
            InvitationAcceptanceRequest request) {

        CondominiumInvitation invitation = invitationRepository
                .findByToken(token)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Invitation not found."));

        if (invitation.getStatus() != InvitationStatus.PENDING) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This invitation is no longer pending.");
        }

        if (!invitation.getExpiresAt().isAfter(LocalDateTime.now())) {
            invitation.setStatus(InvitationStatus.EXPIRED);
            invitationRepository.save(invitation);

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This invitation has expired.");
        }

        User user;

        try {
            user = userService.createUserFromInvitation(
                    request.getName(),
                    invitation.getEmail(),
                    request.getPassword());
        } catch (IllegalArgumentException exception) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    exception.getMessage());
        }

        CondominiumUser condominiumUser = new CondominiumUser();
        condominiumUser.setUser(user);
        condominiumUser.setCondominium(invitation.getCondominium());
        condominiumUser.getRoles().add(invitation.getRole());
        condominiumUser.setActive(true);

        condominiumUserRepository.save(condominiumUser);

        invitation.setStatus(InvitationStatus.ACCEPTED);
        invitationRepository.save(invitation);

        return convertToResponse(invitation);
    }
}