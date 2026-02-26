package br.com.security.infra.security;

import br.com.security.model.User;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Optional;

@Component
public class TokenConfig {
    private String secret = "security-test-for-study";

    public String generateToken(User user){
        Algorithm algorithm = Algorithm.HMAC256(secret);

        return JWT.create()
                .withClaim("userId", user.getId())
                .withIssuer("auth0")
                .withSubject(user.getUsername())
                .withExpiresAt(Instant.now().plus(Duration.ofHours(2)))
                .sign(algorithm);
    }


    public Optional<JWTUserData> validateToken(String token) {
        Algorithm algorithm = Algorithm.HMAC256(secret);

        DecodedJWT decodedJWT = JWT.require(algorithm)
                .build().verify(token);
        try {
            return Optional.of(JWTUserData.builder()
                    .userId(decodedJWT.getClaim("userId").asString())
                    .login(decodedJWT.getSubject())
                    .build());

        } catch (JWTVerificationException exception){
            throw new RuntimeException("Erro no token");
        }
    }

    public String getUsernameFromToken(String token) {

        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);

            DecodedJWT decodedJWT = JWT.require(algorithm)
                    .withIssuer("api-security")
                    .build()
                    .verify(token);

            return decodedJWT.getSubject();

        } catch (JWTVerificationException e) {
            throw new RuntimeException("Não achamos o username");
        }
    }
}
