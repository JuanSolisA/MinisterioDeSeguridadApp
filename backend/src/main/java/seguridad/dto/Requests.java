package seguridad.dto;

import jakarta.validation.constraints.*;
import seguridad.modelo.Rol;

import java.time.LocalDate;

/**
 * Datos que manda el front para crear cosas (records = clases inmutables de solo datos).
 * Las anotaciones validan los datos antes de llegar al servicio.
 */
public final class Requests {

    private Requests() { }

    public record EntidadRequest(@NotBlank String codigo, @NotBlank String domicilioCentral) { }

    public record SucursalRequest(@NotBlank String codigo, @NotBlank String domicilio,
                                  @PositiveOrZero int cantidadEmpleados) { }

    public record VigilanteRequest(@NotBlank String codigo, @Min(18) @Max(99) int edad) { }

    public record ContratacionRequest(@NotNull Long vigilanteId, @NotNull Long sucursalId,
                                      @NotNull LocalDate fecha, boolean conArma) { }

    public record BandaRequest(@Positive int numero, @Positive int cantidadMiembros) { }

    /** Para editar solo la cantidad de miembros de una banda que ya existe. */
    public record MiembrosRequest(@Positive int cantidadMiembros) { }

    /** bandaId es opcional: null si la persona no pertenece a una banda. */
    public record PersonaRequest(@NotBlank String codigo, @NotBlank String nombreCompleto, Long bandaId) { }

    public record AsaltoRequest(@NotNull Long personaId, @NotNull Long sucursalId,
                                @NotNull @PastOrPresent LocalDate fecha) { }

    public record CasoRequest(@NotNull Long asaltoId, @NotNull Long juezId,
                              boolean condenado, @PositiveOrZero int mesesCondena) { }
    
    public record CasoEdicionRequest(@NotNull Long juezId, boolean condenado, @PositiveOrZero int mesesCondena){ }

    public record JuezRequest(@NotBlank String claveInterna, @NotBlank String nombre,
                              @PositiveOrZero int aniosServicio) { }

    /** Lo que manda el front en la pantalla de login. */
    public record LoginRequest(@NotBlank String nombreUsuario, @NotBlank String password) { }

    /** vigilanteId solo hace falta si el rol es VIGILANTE. */
    public record UsuarioRequest(@NotBlank String nombreUsuario, @NotBlank @Size(min = 6) String password,
                                 @NotNull Rol rol, Long vigilanteId) { }
}
