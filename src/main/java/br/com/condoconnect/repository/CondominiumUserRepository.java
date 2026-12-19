package br.com.condoconnect.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import br.com.condoconnect.model.CondominiumUser;

/**
 * Repository responsible for persistence operations
 * related to the CondominiumUser entity.
 */
@Repository
public interface CondominiumUserRepository extends JpaRepository<CondominiumUser, Long> {

    /**
     * Finds a condominium user association by user ID and condominium ID.
     *
     * @param userId user identifier
     * @param condominiumId condominium identifier
     * @return an Optional containing the association, if found
     */
    Optional<CondominiumUser> findByUser_IdAndCondominium_Id(
            Long userId, Long condominiumId);
    
    /**
     * Finds all active condominium associations belonging to a user.
     *
     * @param userId user identifier
     * @return a list of active condominium associations
     */
    List<CondominiumUser> findAllByUser_IdAndActiveTrue(Long userId);
    
    @Query("""
    	    SELECT DISTINCT cu
    	    FROM CondominiumUser cu
    	    JOIN FETCH cu.user
    	    LEFT JOIN FETCH cu.roles
    	    WHERE cu.condominium.id = :condominiumId
    	    """)
    	List<CondominiumUser> findAllByCondominium_Id(
    	        @Param("condominiumId") Long condominiumId);

}