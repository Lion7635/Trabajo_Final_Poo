package clases.empleados;

public class JefeProduccion extends Empleado {

    public JefeProduccion(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres, apellidos, usuario, contrasena);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getRol() {
        // TODO: implementar
        return "";
    }

    // Solo registra el avance de producción y el control de calidad
    @Override
    public boolean tienePermiso(String modulo) {
        // TODO: implementar
        return false;
    }
}
