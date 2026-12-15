package br.com.condoconnect.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.condoconnect.model.User;
import br.com.condoconnect.repository.UserRepository;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    /**
     * Authenticates a user using email and password.
     *
     * @param email the user's email
     * @param password the raw password
     * @return the generated JWT token
     */
    public String login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid email or password."));

        if (!user.getActive()) {
            throw new IllegalArgumentException("User account is inactive.");
        }

        if (!user.getEmailVerified()) {
            throw new IllegalArgumentException("Email address is not verified.");
        }

        if (!passwordEncoder.matches(password, user.getPassword())) {
            throw new IllegalArgumentException("Invalid email or password.");
        }

        return jwtService.generateToken(user);
    }
}