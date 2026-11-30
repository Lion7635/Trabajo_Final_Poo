package clases.comprobantes;

import clases.pedidos.Pedido;
import java.time.LocalDate;

/**
 * La factura exige RUC (11 dígitos) y razón social.
 */
public class Factura extends Comprobante {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - ruc : String
    //   - razonSocial : String

    public Factura(String numero, LocalDate fecha, Pedido pedido, String ruc, String razonSocial) {
        super(numero, fecha, pedido);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    // RUC válido: 11 dígitos que empiezan en 10 o 20
    public static boolean esRucValido(String ruc) {
        // TODO: implementar
        return false;
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    @Override
    protected String getDatosCliente() {
        // TODO: implementar
        return "";
    }

    public String getRuc() {
        // TODO: implementar
        return "";
    }
    public String getRazonSocial() {
        // TODO: implementar
        return "";
    }
}
