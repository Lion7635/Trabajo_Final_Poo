package clases.clientes;

public class ClienteMinorista extends Cliente {

    public ClienteMinorista(String documento, String nombres, String telefono, String correo, String direccion) {
        super(documento, nombres, telefono, correo, direccion);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    // El minorista no tiene descuento
    @Override
    public double calcularDescuento(double subtotalPrendas, int totalPrendas, boolean incluyeLogo) {
        // TODO: implementar
        return 0;
    }

    @Override
    public String getBeneficio() {
        // TODO: implementar
        return "";
    }
}
