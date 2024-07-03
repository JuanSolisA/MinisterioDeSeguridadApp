package seguridad;



import java.util.ArrayList;

public class AdministradorUsuario extends Usuario {
    private static final long serialVersionUID = 1L;

    public AdministradorUsuario(String usuario, String password) {
        super(usuario, password, "Administrador");
    }

    @Override
    public void mostrarMenu(Sistema sistema) {
        boolean continuar = true;
        while (continuar) {
            EntradaSalida.mostrarMensaje("===== Menú Administrador =====");
            EntradaSalida.mostrarMensaje("1. Agregar entidad");
            EntradaSalida.mostrarMensaje("2. Agregar usuario");
            EntradaSalida.mostrarMensaje("3. Consultar entidades");
            EntradaSalida.mostrarMensaje("4. Consultar usuarios");
            EntradaSalida.mostrarMensaje("5. Agregar sucursal a una entidad");
            EntradaSalida.mostrarMensaje("6. Consultar sucursales de una entidad");
            EntradaSalida.mostrarMensaje("7. Contratar vigilante para una sucursal");
            EntradaSalida.mostrarMensaje("8. Registrar asalto en una sucursal");
            EntradaSalida.mostrarMensaje("9. Consultar asaltos en una sucursal");
            EntradaSalida.mostrarMensaje("10. Agregar juez");
            EntradaSalida.mostrarMensaje("11. Consultar jueces");
            EntradaSalida.mostrarMensaje("12. Registrar caso");
            EntradaSalida.mostrarMensaje("13. Salir");
            EntradaSalida.mostrarMensaje("==============================");
            int opcion = EntradaSalida.leerInt("Seleccione una opción:");
            switch (opcion) {
                case 1:
                    agregarEntidad(sistema);
                    break;
                case 2:
                    agregarUsuario(sistema);
                    break;
                case 3:
                    consultarEntidades(sistema);
                    break;
                case 4:
                    consultarUsuarios(sistema);
                    break;
                case 5:
                    agregarSucursalAEntidad(sistema);
                    break;
                case 6:
                    consultarSucursalesDeEntidad(sistema);
                    break;
                case 7:
                    contratarVigilanteParaSucursal(sistema);
                    break;
                case 8:
                    registrarAsaltoEnSucursal(sistema);
                    break;
                case 9:
                    consultarAsaltosEnSucursal(sistema);
                    break;
                case 10:
                    agregarJuez(sistema);
                    break;
                case 11:
                    consultarJueces(sistema);
                    break;
                case 12:
                    registrarCaso(sistema);
                    break;
                case 13:
                    continuar = false;
                    break;
                default:
                    EntradaSalida.mostrarMensaje("Opción no válida");
                    break;
            }
        }
    }

    private void agregarEntidad(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        if (buscarEntidad(sistema, codigoEntidad) != null) {
            EntradaSalida.mostrarMensaje("El código de la entidad ya existe.");
            return;
        }
        String domicilioEntidad = EntradaSalida.leerCadena("Ingrese el domicilio de la entidad:");
        sistema.agregarEntidad(new Entidad(codigoEntidad, domicilioEntidad));
        EntradaSalida.mostrarMensaje("Entidad agregada.");
    }

    private void agregarUsuario(Sistema sistema) {
        String nuevoUsuario = EntradaSalida.leerCadena("Ingrese el nombre de usuario:");
        String password = EntradaSalida.leerCadena("Ingrese la contraseña:");
        EntradaSalida.mostrarMensaje("Seleccione el rol:");
        EntradaSalida.mostrarMensaje("1. Administrador");
        EntradaSalida.mostrarMensaje("2. Investigador");
        EntradaSalida.mostrarMensaje("3. Vigilante");
        int rol = EntradaSalida.leerInt("Seleccione el rol del usuario:");
        Usuario usuarioCreado;
        switch (rol) {
            case 1:
                usuarioCreado = new AdministradorUsuario(nuevoUsuario, password);
                break;
            case 2:
                usuarioCreado = new InvestigadorUsuario(nuevoUsuario, password);
                break;
            case 3:
                String codigoVigilante = EntradaSalida.leerCadena("Ingrese el código del vigilante:");
                int edadVigilante = EntradaSalida.leerInt("Ingrese la edad del vigilante:");
                Vigilante vigilante = new Vigilante(codigoVigilante, edadVigilante);
                usuarioCreado = new VigilanteUsuario(nuevoUsuario, password, vigilante);
                break;
            default:
                EntradaSalida.mostrarMensaje("Rol no válido");
                return;
        }
        sistema.agregarUsuario(usuarioCreado);
        EntradaSalida.mostrarMensaje("Usuario agregado.");
    }

    private void consultarEntidades(Sistema sistema) {
        if (sistema.getEntidades().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay entidades registradas.");
        } else {
            for (Entidad entidad : sistema.getEntidades()) {
                EntradaSalida.mostrarMensaje(entidad.toString());
            }
        }
    }

    private void consultarUsuarios(Sistema sistema) {
        if (sistema.getUsuarios().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay usuarios registrados.");
        } else {
            for (Usuario usuario : sistema.getUsuarios()) {
                EntradaSalida.mostrarMensaje(usuario.toString());
            }
        }
    }

    private void agregarSucursalAEntidad(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        Entidad entidad = buscarEntidad(sistema, codigoEntidad);
        if (entidad == null) {
            EntradaSalida.mostrarMensaje("Entidad no encontrada.");
            return;
        }
        String codigoSucursal = EntradaSalida.leerCadena("Ingrese el código de la sucursal:");
        if (buscarSucursal(entidad, codigoSucursal) != null) {
            EntradaSalida.mostrarMensaje("El código de la sucursal ya existe.");
            return;
        }
        String domicilioSucursal = EntradaSalida.leerCadena("Ingrese el domicilio de la sucursal:");
        int numEmpleados = EntradaSalida.leerInt("Ingrese el número de empleados:");
        Sucursal sucursal = new Sucursal(codigoSucursal, domicilioSucursal, numEmpleados);
        entidad.agregarSucursal(sucursal);
        EntradaSalida.mostrarMensaje("Sucursal agregada.");
    }

    private void consultarSucursalesDeEntidad(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        Entidad entidad = buscarEntidad(sistema, codigoEntidad);
        if (entidad == null) {
            EntradaSalida.mostrarMensaje("Entidad no encontrada.");
            return;
        }
        if (entidad.getSucursales().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay sucursales registradas para esta entidad.");
        } else {
            for (Sucursal sucursal : entidad.getSucursales()) {
                EntradaSalida.mostrarMensaje(sucursal.toString());
            }
        }
    }

    private void contratarVigilanteParaSucursal(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        Entidad entidad = buscarEntidad(sistema, codigoEntidad);
        if (entidad == null) {
            EntradaSalida.mostrarMensaje("Entidad no encontrada.");
            return;
        }
        String codigoSucursal = EntradaSalida.leerCadena("Ingrese el código de la sucursal:");
        Sucursal sucursal = buscarSucursal(entidad, codigoSucursal);
        if (sucursal == null) {
            EntradaSalida.mostrarMensaje("Sucursal no encontrada.");
            return;
        }
        String codigoVigilante = EntradaSalida.leerCadena("Ingrese el código del vigilante:");
        int edadVigilante = EntradaSalida.leerInt("Ingrese la edad del vigilante:");
        Vigilante vigilante = new Vigilante(codigoVigilante, edadVigilante);
        String fecha = EntradaSalida.leerCadena("Ingrese la fecha de contratación:");
        boolean conArma = EntradaSalida.leerBoolean("¿Contratado con arma?");
        sucursal.contratarVigilante(vigilante, fecha, conArma);
        EntradaSalida.mostrarMensaje("Vigilante contratado.");
    }

    private void registrarAsaltoEnSucursal(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        Entidad entidad = buscarEntidad(sistema, codigoEntidad);
        if (entidad == null) {
            EntradaSalida.mostrarMensaje("Entidad no encontrada.");
            return;
        }
        String codigoSucursal = EntradaSalida.leerCadena("Ingrese el código de la sucursal:");
        Sucursal sucursal = buscarSucursal(entidad, codigoSucursal);
        if (sucursal == null) {
            EntradaSalida.mostrarMensaje("Sucursal no encontrada.");
            return;
        }
        String codigoPersona = EntradaSalida.leerCadena("Ingrese el código de la persona detenida:");
        String nombreCompleto = EntradaSalida.leerCadena("Ingrese el nombre completo de la persona detenida:");
        PersonaDetenida persona = new PersonaDetenida(codigoPersona, nombreCompleto);
        String fecha = EntradaSalida.leerCadena("Ingrese la fecha del asalto:");
        sucursal.registrarAsalto(persona, fecha);
        EntradaSalida.mostrarMensaje("Asalto registrado.");
    }

    private void consultarAsaltosEnSucursal(Sistema sistema) {
        String codigoEntidad = EntradaSalida.leerCadena("Ingrese el código de la entidad:");
        Entidad entidad = buscarEntidad(sistema, codigoEntidad);
        if (entidad == null) {
            EntradaSalida.mostrarMensaje("Entidad no encontrada.");
            return;
        }
        String codigoSucursal = EntradaSalida.leerCadena("Ingrese el código de la sucursal:");
        Sucursal sucursal = buscarSucursal(entidad, codigoSucursal);
        if (sucursal == null) {
            EntradaSalida.mostrarMensaje("Sucursal no encontrada.");
            return;
        }
        if (sucursal.getAsaltos().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay asaltos registrados para esta sucursal.");
        } else {
            for (Asalto asalto : sucursal.getAsaltos()) {
                EntradaSalida.mostrarMensaje(asalto.toString());
            }
        }
    }

    private void agregarJuez(Sistema sistema) {
        String claveInterna = EntradaSalida.leerCadena("Ingrese la clave interna del juez:");
        if (buscarJuez(sistema, claveInterna) != null) {
            EntradaSalida.mostrarMensaje("El juez con esa clave interna ya existe.");
            return;
        }
        String nombre = EntradaSalida.leerCadena("Ingrese el nombre del juez:");
        int añosServicio = EntradaSalida.leerInt("Ingrese los años de servicio del juez:");
        Juez juez = new Juez(claveInterna, nombre, añosServicio);
        sistema.agregarJuez(juez);
        EntradaSalida.mostrarMensaje("Juez agregado.");
    }

    private void consultarJueces(Sistema sistema) {
        if (sistema.getJueces().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay jueces registrados.");
        } else {
            for (Juez juez : sistema.getJueces()) {
                EntradaSalida.mostrarMensaje(juez.toString());
            }
        }
    }

    private void registrarCaso(Sistema sistema) {
        String codigoPersona = EntradaSalida.leerCadena("Ingrese el código de la persona detenida:");
        PersonaDetenida persona = buscarPersonaDetenida(sistema, codigoPersona);
        if (persona == null) {
            EntradaSalida.mostrarMensaje("Persona no encontrada.");
            return;
        }
        String claveInterna = EntradaSalida.leerCadena("Ingrese la clave interna del juez:");
        Juez juez = buscarJuez(sistema, claveInterna);
        if (juez == null) {
            EntradaSalida.mostrarMensaje("Juez no encontrado.");
            return;
        }
        boolean condenado = EntradaSalida.leerBoolean("¿La persona ha sido condenada?");
        int tiempoCarcel = 0;
        if (condenado) {
            tiempoCarcel = EntradaSalida.leerInt("Ingrese el tiempo de cárcel (en años):");
        }
        persona.asignarJuez(juez, condenado, tiempoCarcel);
        EntradaSalida.mostrarMensaje("Caso registrado.");
    }

    private Entidad buscarEntidad(Sistema sistema, String codigoEntidad) {
        for (Entidad entidad : sistema.getEntidades()) {
            if (entidad.getCodigo().equals(codigoEntidad)) {
                return entidad;
            }
        }
        return null;
    }

    private Sucursal buscarSucursal(Entidad entidad, String codigoSucursal) {
        for (Sucursal sucursal : entidad.getSucursales()) {
            if (sucursal.getCodigo().equals(codigoSucursal)) {
                return sucursal;
            }
        }
        return null;
    }

    private PersonaDetenida buscarPersonaDetenida(Sistema sistema, String codigoPersona) {
        for (Entidad entidad : sistema.getEntidades()) {
            for (Sucursal sucursal : entidad.getSucursales()) {
                for (Asalto asalto : sucursal.getAsaltos()) {
                    if (asalto.getPersona().getCodigo().equals(codigoPersona)) {
                        return asalto.getPersona();
                    }
                }
            }
        }
        return null;
    }

    private Juez buscarJuez(Sistema sistema, String claveInterna) {
        for (Juez juez : sistema.getJueces()) {
            if (juez.getClaveInterna().equals(claveInterna)) {
                return juez;
            }
        }
        return null;
    }
}
