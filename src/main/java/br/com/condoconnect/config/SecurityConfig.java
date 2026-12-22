package br.com.condoconnect.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import br.com.condoconnect.repository.UserRepository;
import br.com.condoconnect.service.JwtService;

/**
 - Configures the application's web security settings.
 - Defines the security filter chain, authentication requirements,
 - stateless session management and JWT authentication integration.
*/
@Configuration
@EnableWebSecurity
public class SecurityConfig {

	/**
	Creates the JWT authentication filter.

	@param jwtService service responsible for JWT token operations
	@param userRepository repository used to retrieve authenticated users
	@return configured JWT authentication filter
	*/
    @Bean
    public JwtAuthenticationFilter jwtAuthenticationFilter(
            JwtService jwtService,
            UserRepository userRepository) {

        return new JwtAuthenticationFilter(jwtService, userRepository);
    }

    /**
    Configures the application's security filter chain.

    Disables CSRF protection, configures stateless sessions,
    permits public authentication and invitation endpoints,
    requires authentication for all other requests and registers
    the JWT authentication filter.

    @param http HTTP security configuration object
    @param jwtAuthenticationFilter filter responsible for JWT authentication
    @return configured security filter chain
    @throws Exception if the security configuration fails
    */
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtAuthenticationFilter jwtAuthenticationFilter)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .sessionManagement(session ->
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            .exceptionHandling(exception ->
                exception.authenticationEntryPoint(
                    new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)
                )
            )
            .authorizeHttpRequests(auth -> auth
            		.requestMatchers(
            				"/api/auth/**",
            		        "/api/invitations/validate",
            		        "/api/invitations/accept"
            		).permitAll()
                .anyRequest().authenticated()
            )
            .addFilterBefore(
                jwtAuthenticationFilter,
                UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}