package clases.clientes;

import clases.personas.Persona;

/**
 * Clase abstracta para los clientes (RF03).
 * El descuento se calcula de forma polimórfica según el tipo de cliente.
 */
public abstract class Cliente extends Persona {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - telefono : String
    //   - correo : String
    //   - direccion : String

    public Cliente(String documento, String nombres, String telefono, String correo, String direccion) {
        super(documento, nombres);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    public abstract String getTipo();

    /**
     * Descuento sobre el subtotal de prendas del pedido.
     * @param subtotalPrendas monto de las prendas (precio x cantidad)
     * @param totalPrendas cantidad total de prendas del pedido
     * @param incluyeLogo true si el pedido lleva un servicio con logo (uniformes)
     */
    public abstract double calcularDescuento(double subtotalPrendas, int totalPrendas, boolean incluyeLogo);

    // Descripción del beneficio para mostrar en pantalla
    public abstract String getBeneficio();

    public boolean tieneRuc() {
        // TODO: implementar
        return false;
    }

    @Override
    public String getNombreCompleto() {
        // TODO: implementar
        return "";
    }

    public String getTelefono() {
        // TODO: implementar
        return "";
    }
    public void setTelefono(String telefono) {
        // TODO: implementar
    }
    public String getCorreo() {
        // TODO: implementar
        return "";
    }
    public void setCorreo(String correo) {
        // TODO: implementar
    }
    public String getDireccion() {
        // TODO: implementar
        return "";
    }
    public void setDireccion(String direccion) {
        // TODO: implementar
    }

    @Override
    public String toString() {
        // TODO: implementar
        return "";
    }
}
