package br.com.condoconnect.service;

import java.util.NoSuchElementException;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.condoconnect.dto.UserRequest;
import br.com.condoconnect.dto.UserResponse;
import br.com.condoconnect.enums.SystemRole;
import br.com.condoconnect.model.User;
import br.com.condoconnect.repository.UserRepository;

/**
 * Service responsible for managing user-related business logic.
 *
 * Handles user registration, lookup operations and coordinates
 * interactions between the application and the user repository.
 */
@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Registers a new user in the system.
     *
     * Checks whether the email is already registered,
     * encodes the password and saves the new user.
     *
     * @param request user registration data
     * @return registered user information
     * @throws IllegalArgumentException if the email is already registered
     */
    @Transactional
    public UserResponse createUser(UserRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException(
                    "Email is already registered.");
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));

        user.setSystemRole(SystemRole.USER);

        User savedUser = userRepository.save(user);

        return convertToResponse(savedUser);
    }

    /**
     * Converts a User entity into a UserResponse DTO.
     *
     * @param user user entity
     * @return user response data
     */
    private UserResponse convertToResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setActive(user.getActive());
        response.setEmailVerified(user.getEmailVerified());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
    
    /**
     * Retrieves a user by its unique identifier.
     *
     * @param id user identifier
     * @return user response data
     * @throws NoSuchElementException if the user is not found
     */
    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException(
                        "User not found with ID: " + id));

        return convertToResponse(user);
    }

    /**
     * Retrieves a user by its email address.
     *
     * @param email user email address
     * @return user response data
     * @throws NoSuchElementException if the user is not found
     */
    @Transactional(readOnly = true)
    public UserResponse getUserByEmail(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new NoSuchElementException(
                        "User not found with email: " + email));

        return convertToResponse(user);
    }
    
    /**
     * Registers a new user through a valid condominium invitation.
     *
     * @param name user's full name
     * @param email invitation email address
     * @param password user's raw password
     * @return registered user entity
     */
    @Transactional
    public User createUserFromInvitation(
            String name,
            String email,
            String password) {

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "Email is already registered.");
        }

        User user = new User();

        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));
        user.setActive(true);
        user.setEmailVerified(true);
        user.setSystemRole(SystemRole.USER);

        return userRepository.save(user);
    }
}