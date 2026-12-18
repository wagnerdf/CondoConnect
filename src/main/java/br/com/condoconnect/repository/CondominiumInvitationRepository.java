package br.com.condoconnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import br.com.condoconnect.enums.InvitationStatus;
import br.com.condoconnect.model.CondominiumInvitation;

/**
 * Repository responsible for persistence operations
 * related to the CondominiumInvitation entity.
 */
@Repository
public interface CondominiumInvitationRepository
        extends JpaRepository<CondominiumInvitation, Long> {

    /**
     * Finds invitations by email, condominium ID and status.
     *
     * @param email invitation email address
     * @param condominiumId condominium identifier
     * @param status invitation status
     * @return a list of matching invitations
     */
    List<CondominiumInvitation> findAllByEmailAndCondominium_IdAndStatus(
            String email,
            Long condominiumId,
            InvitationStatus status);
    
    /**
     * Finds all invitations associated with a condominium.
     *
     * @param condominiumId condominium identifier
     * @return a list of condominium invitations
     */
    List<CondominiumInvitation> findAllByCondominium_Id(Long condominiumId);
    
    /**
     * Finds an invitation by its security token.
     *
     * @param token invitation security token
     * @return the matching invitation, if found
     */
    Optional<CondominiumInvitation> findByToken(String token);
    
}