package seguridad.servicio;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import seguridad.modelo.Usuario;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

/**
 * Crea los JWT (JSON Web Token). Un token tiene tres partes: encabezado, datos (claims) y firma.
 * La firma se hace con una clave secreta que solo conoce el servidor: si alguien cambia
 * el rol dentro del token, la firma deja de coincidir y Spring Security lo rechaza.
 */
@Service
public class TokenService {

    private final JwtEncoder encoder;
    private final long minutos;

    public TokenService(JwtEncoder encoder, @Value("${app.jwt.minutos}") long minutos) {
        this.encoder = encoder;
        this.minutos = minutos;
    }

    public String generar(Usuario usuario) {
        Instant ahora = Instant.now();
        JwtClaimsSet datos = JwtClaimsSet.builder()
                .issuer("ministerio-seguridad")
                .subject(usuario.getNombreUsuario())         // quién es
                .claim("rol", usuario.getRol().name())         // qué puede hacer
                .issuedAt(ahora)
                .expiresAt(ahora.plus(minutos, ChronoUnit.MINUTES)) // cuándo vence
                .build();
        JwsHeader encabezado = JwsHeader.with(MacAlgorithm.HS256).build();
        return encoder.encode(JwtEncoderParameters.from(encabezado, datos)).getTokenValue();
    }

    public long getMinutos() { return minutos; }
}
