package clases.empleados;

public class Administrador extends Empleado {

    public Administrador(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getRol() {
        // TODO: implementar
        return "";
    }

    // Solo el Administrador gestiona personal, modelos, precios, telas, insumos y ve reportes
    @Override
    public boolean tienePermiso(String modulo) {
        // TODO: implementar
        return false;
    }
}
