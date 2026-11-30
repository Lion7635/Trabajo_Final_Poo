package clases.clientes;

public class ClienteMayorista extends Cliente {

    public static final int PRENDAS_MINIMAS = 200;
    public static final double PORCENTAJE = 0.10;

    public ClienteMayorista(String documento, String nombres, String telefono, String correo, String direccion) {
        super(documento, nombres, telefono, correo, direccion);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    // Descuento por volumen: 10% a partir de 200 prendas por pedido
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
