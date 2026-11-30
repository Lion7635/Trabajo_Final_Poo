package clases.personas;

/**
 * Clase abstracta base para Empleado y Cliente.
 */
public abstract class Persona {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   # documento : String
    //   # nombres : String

    public Persona(String documento, String nombres) {
        // TODO: inicializar los atributos
    }

    // Cada hija decide cómo mostrar su nombre completo
    public abstract String getNombreCompleto();

    public String getDocumento() {
        // TODO: implementar
        return "";
    }
    public void setDocumento(String documento) {
        // TODO: implementar
    }
    public String getNombres() {
        // TODO: implementar
        return "";
    }
    public void setNombres(String nombres) {
        // TODO: implementar
    }
}
