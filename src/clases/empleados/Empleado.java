package clases.empleados;

import clases.interfaces.Autenticable;
import clases.personas.Persona;

/**
 * Clase abstracta para los empleados que usan el sistema (RF01, RF09).
 * Cada rol es una subclase que decide polimórficamente a qué módulos accede.
 */
public abstract class Empleado extends Persona implements Autenticable {

    // Módulos del sistema (se usan para habilitar los menús según el rol)
    public static final String MOD_EMPLEADOS = "EMPLEADOS";
    public static final String MOD_MODELOS = "MODELOS";
    public static final String MOD_MATERIA_PRIMA = "MATERIA_PRIMA";   // telas, insumos, servicios, paquetes
    public static final String MOD_CLIENTES = "CLIENTES";
    public static final String MOD_PEDIDOS = "PEDIDOS";               // registrar, confirmar, cancelar, despachar y cobrar
    public static final String MOD_PRODUCCION = "PRODUCCION";         // corte, avance y control de calidad
    public static final String MOD_REPORTES = "REPORTES";
    public static final String MOD_TABLERO = "TABLERO";
    public static final String MOD_STOCK = "STOCK";
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - apellidos : String
    //   - usuario : String
    //   - contrasena : String

    public Empleado(String dni, String nombres, String apellidos, String usuario, String contrasena) {
        super(dni, nombres);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    // Métodos abstractos: los implementa cada rol
    public abstract String getRol();

    public abstract boolean tienePermiso(String modulo);

    @Override
    public boolean autenticar(String usuario, String contrasena) {
        // TODO: implementar
        return false;
    }

    @Override
    public String getNombreCompleto() {
        // TODO: implementar
        return "";
    }

    public String getDni() {
        // TODO: implementar
        return "";
    }
    public String getApellidos() {
        // TODO: implementar
        return "";
    }
    public void setApellidos(String apellidos) {
        // TODO: implementar
    }
    public String getUsuario() {
        // TODO: implementar
        return "";
    }
    public void setUsuario(String usuario) {
        // TODO: implementar
    }
    public String getContrasena() {
        // TODO: implementar
        return "";
    }
    public void setContrasena(String contrasena) {
        // TODO: implementar
    }
}
