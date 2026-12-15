package br.com.condoconnect.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.condoconnect.dto.CondominiumInvitationRequest;
import br.com.condoconnect.dto.CondominiumInvitationResponse;
import br.com.condoconnect.enums.CondominiumRole;
import br.com.condoconnect.enums.InvitationStatus;
import br.com.condoconnect.model.Condominium;
import br.com.condoconnect.model.CondominiumInvitation;
import br.com.condoconnect.model.CondominiumUser;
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

    public CondominiumInvitationService(
            CondominiumInvitationRepository invitationRepository,
            CondominiumRepository condominiumRepository,
            CondominiumUserRepository condominiumUserRepository) {

        this.invitationRepository = invitationRepository;
        this.condominiumRepository = condominiumRepository;
        this.condominiumUserRepository = condominiumUserRepository;
    }

    /**
     * Creates a new condominium invitation.
     *
     * @param condominiumId destination condominium identifier
     * @param authorizedByUserId identifier of the user authorizing the invitation
     * @param request invitation data
     * @return created invitation information
     */
    @Transactional
    public CondominiumInvitationResponse createInvitation(
            Long condominiumId,
            Long authorizedByUserId,
            CondominiumInvitationRequest request) {

        Condominium condominium = condominiumRepository.findById(condominiumId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Condominium not found."));

        List<CondominiumUser> associations =
                condominiumUserRepository.findAllByUser_IdAndActiveTrue(
                        authorizedByUserId);

        CondominiumUser authorizedBy = associations.stream()
                .filter(association -> association.getRoles()
                        .contains(CondominiumRole.ADMINISTRATOR))
                .findFirst()
                .orElse(null);

        if (authorizedBy == null) {
            authorizedBy = condominiumUserRepository
                    .findByUser_IdAndCondominium_Id(
                            authorizedByUserId, condominiumId)
                    .filter(CondominiumUser::getActive)
                    .filter(association -> association.getRoles()
                            .contains(CondominiumRole.SYNDIC))
                    .orElseThrow(() -> new IllegalArgumentException(
                            "User is not authorized to create invitations."));
        }

        LocalDateTime now = LocalDateTime.now();

        List<CondominiumInvitation> existingInvitations =
                invitationRepository
                        .findAllByEmailAndCondominium_IdAndStatus(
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
        invitation.setAuthorizedBy(authorizedBy);
        invitation.setStatus(InvitationStatus.PENDING);
        invitation.setExpiresAt(now.plusDays(INVITATION_VALIDITY_DAYS));

        CondominiumInvitation savedInvitation =
                invitationRepository.save(invitation);

        return convertToResponse(savedInvitation);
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
}