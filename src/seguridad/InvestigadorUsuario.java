package seguridad;



public class InvestigadorUsuario extends Usuario {
    private static final long serialVersionUID = 1L;

    public InvestigadorUsuario(String usuario, String password) {
        super(usuario, password, "Investigador");
    }

    @Override
    public void mostrarMenu(Sistema sistema) {
        boolean continuar = true;
        while (continuar) {
            EntradaSalida.mostrarMensaje("===== Menú Investigador =====");
            EntradaSalida.mostrarMensaje("1. Consultar entidades");
            EntradaSalida.mostrarMensaje("2. Consultar usuarios");
            EntradaSalida.mostrarMensaje("3. Consultar sucursales de una entidad");
            EntradaSalida.mostrarMensaje("4. Consultar asaltos en una sucursal");
            EntradaSalida.mostrarMensaje("5. Consultar jueces");
            EntradaSalida.mostrarMensaje("6. Salir");
            EntradaSalida.mostrarMensaje("==============================");
            int opcion = EntradaSalida.leerInt("Seleccione una opción:");
            switch (opcion) {
                case 1:
                    consultarEntidades(sistema);
                    break;
                case 2:
                    consultarUsuarios(sistema);
                    break;
                case 3:
                    consultarSucursalesDeEntidad(sistema);
                    break;
                case 4:
                    consultarAsaltosEnSucursal(sistema);
                    break;
                case 5:
                    consultarJueces(sistema);
                    break;
                case 6:
                    continuar = false;
                    break;
                default:
                    EntradaSalida.mostrarMensaje("Opción no válida");
                    break;
            }
        }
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

    private void consultarJueces(Sistema sistema) {
        if (sistema.getJueces().isEmpty()) {
            EntradaSalida.mostrarMensaje("No hay jueces registrados.");
        } else {
            for (Juez juez : sistema.getJueces()) {
                EntradaSalida.mostrarMensaje(juez.toString());
            }
        }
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
}
