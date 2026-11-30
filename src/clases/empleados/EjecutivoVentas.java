package clases.empleados;

public class EjecutivoVentas extends Empleado {

    public EjecutivoVentas(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getRol() {
        // TODO: implementar
        return "";
    }

    // Solo gestiona clientes, pedidos y cobros
    @Override
    public boolean tienePermiso(String modulo) {
        // TODO: implementar
        return false;
    }
}
