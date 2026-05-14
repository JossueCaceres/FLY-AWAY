package utec.flyaway.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class JwtService {

    @Value("${jwt.secret}")
    private String secret;

    private Algorithm getAlgorithm() {
        return Algorithm.HMAC256(secret);
    }

    public String generateToken(UUID userId) {
        return JWT.create()
                  .withSubject(userId.toString())
                  .withIssuedAt(new Date())
                  .withExpiresAt(new Date(System.currentTimeMillis() + 86_400_000L))
                  .sign(getAlgorithm());
    }

    public UUID validateTokenAndGetUserId(String token) {
        var decoded = JWT.require(getAlgorithm()).build().verify(token);
        return UUID.fromString(decoded.getSubject());
    }
}


