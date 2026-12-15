package br.com.condoconnect.service;

import java.nio.charset.StandardCharsets;
import java.util.Date;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import br.com.condoconnect.model.User;

import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;

/**
 * Service responsible for generating and validating JWT tokens.
 */
@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration-ms:3600000}")
    private long expirationMs;

    /**
     * Generates a JWT token for an authenticated user.
     *
     * @param user the authenticated user
     * @return the generated JWT token
     */
    public String generateToken(User user) {

        try {
            Date now = new Date();
            Date expiration = new Date(now.getTime() + expirationMs);

            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(user.getEmail())
                    .claim("userId", user.getId())
                    .claim("systemRole", user.getSystemRole().name())
                    .issueTime(now)
                    .expirationTime(expiration)
                    .build();

            SignedJWT signedJWT = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.HS256),
                    claims
            );

            signedJWT.sign(new MACSigner(getSecretKey()));

            return signedJWT.serialize();

        } catch (JOSEException e) {
            throw new IllegalStateException("Error generating JWT token.", e);
        }
    }

    /**
     * Validates a JWT token.
     *
     * @param token the JWT token
     * @return true if the token is valid
     */
    public boolean validateToken(String token) {

        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            if (!signedJWT.verify(new MACVerifier(getSecretKey()))) {
                return false;
            }

            Date expiration = signedJWT.getJWTClaimsSet().getExpirationTime();

            return expiration != null && expiration.after(new Date());

        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Extracts the email address from a valid JWT token.
     *
     * @param token the JWT token
     * @return the user's email address
     */
    public String extractEmail(String token) {

        try {
            SignedJWT signedJWT = SignedJWT.parse(token);

            if (!signedJWT.verify(new MACVerifier(getSecretKey()))) {
                throw new IllegalArgumentException("Invalid JWT signature.");
            }

            JWTClaimsSet claims = signedJWT.getJWTClaimsSet();

            if (claims.getExpirationTime() == null
                    || !claims.getExpirationTime().after(new Date())) {
                throw new IllegalArgumentException("JWT token has expired.");
            }

            return claims.getSubject();

        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid JWT token.", e);
        }
    }

    /**
     * Returns the secret key used to sign and verify tokens.
     *
     * @return the secret key as a byte array
     */
    private byte[] getSecretKey() {

        byte[] key = secret.getBytes(StandardCharsets.UTF_8);

        if (key.length < 32) {
            throw new IllegalStateException(
                    "JWT secret must contain at least 32 bytes."
            );
        }

        return key;
    }
}