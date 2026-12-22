package br.com.condoconnect.config;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import br.com.condoconnect.model.User;
import br.com.condoconnect.repository.UserRepository;
import br.com.condoconnect.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
Filter responsible for authenticating incoming requests using JWT tokens.

Extracts the Bearer token from the Authorization header, validates it,
retrieves the associated user and establishes the authentication context
for the current request.

Only active and email-verified users are authenticated.
*/
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserRepository userRepository;

    /**
    Creates a new JWT authentication filter.
    
    @param jwtService service responsible for JWT token operations
    @param userRepository repository used to retrieve users by email
    */
    public JwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    /**
    Processes each request and authenticates the user when a valid JWT
    Bearer token is provided.

    Requests without a valid token, or associated with inactive or
    unverified users, continue through the filter chain without
    establishing an authenticated security context.

    @param request current HTTP request
    @param response current HTTP response
    @param filterChain filter chain used to continue request processing
    @throws ServletException if a servlet-related error occurs
    @throws IOException if an input or output error occurs
    */
    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader = request.getHeader("Authorization");

        if (authorizationHeader == null
                || !authorizationHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authorizationHeader.substring(7);

        if (!jwtService.validateToken(token)) {
            filterChain.doFilter(request, response);
            return;
        }

        String email = jwtService.extractEmail(token);

        User user = userRepository.findByEmail(email).orElse(null);

        if (user == null || !user.getActive() || !user.getEmailVerified()) {
            filterChain.doFilter(request, response);
            return;
        }

        List<SimpleGrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority(
                        "ROLE_" + user.getSystemRole().name()
                )
        );

        UsernamePasswordAuthenticationToken authentication =
                new UsernamePasswordAuthenticationToken(
                        user,
                        null,
                        authorities
                );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        filterChain.doFilter(request, response);
    }
}