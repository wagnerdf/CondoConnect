package br.com.condoconnect.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.condoconnect.model.User;

/**
*Repository interface for managing User entities.
*
*Provides standard CRUD operations inherited from JpaRepository,
*along with custom query methods for retrieving users by email
*and checking whether an email is already registered.
*/
public interface UserRepository extends JpaRepository<User, Long> {

	/**
	*Finds a user by their email address.
	*
	*@param email the email address to search for
	*@return an Optional containing the user if found, or empty otherwise
	*/
    Optional<User> findByEmail(String email);

    /**
    *Checks whether a user with the specified email address exists.
    *
    *@param email the email address to check
    *@return true if a user with the email exists, false otherwise
    */
    boolean existsByEmail(String email);

}