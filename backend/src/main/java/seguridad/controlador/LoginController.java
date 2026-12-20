package seguridad.controlador;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import seguridad.dto.Requests.LoginRequest;
import seguridad.servicio.LoginService;

import java.util.Map;

/** Único endpoint público: recibe usuario y contraseña y devuelve el JWT. */
@RestController
@RequestMapping("/api")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public Map<String, Object> login(@Valid @RequestBody LoginRequest datos) {
        return loginService.ingresar(datos.nombreUsuario(), datos.password());
    }
}
