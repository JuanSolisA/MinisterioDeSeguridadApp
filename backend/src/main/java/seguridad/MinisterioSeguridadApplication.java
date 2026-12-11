package seguridad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/** Punto de entrada del backend. Levanta el servidor web en el puerto 8080. */
@SpringBootApplication
public class MinisterioSeguridadApplication {

    public static void main(String[] args) {
        SpringApplication.run(MinisterioSeguridadApplication.class, args);
    }
}
