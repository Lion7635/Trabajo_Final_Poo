package clases.comprobantes;

import clases.pedidos.ItemPedido;
import clases.pedidos.Pedido;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Clase abstracta para los comprobantes de pago (RF07).
 * Guarda los montos calculados al momento del despacho.
 */
public abstract class Comprobante {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - numero : String
    //   - fecha : LocalDate
    //   - pedido : Pedido
    //   - subtotal : double
    //   - igv : double
    //   - total : double
    //   - adelanto : double
    //   - saldo : double

    public Comprobante(String numero, LocalDate fecha, Pedido pedido) {
        // TODO: inicializar los atributos
    }

    public abstract String getTipo();               // Boleta o Factura

    protected abstract String getDatosCliente();    // cada comprobante muestra al cliente distinto

    // Arma el texto completo del comprobante con el detalle de cada concepto
    public String generarTexto() {
        // TODO: implementar
        return "";
    }

    public String getNumero() {
        // TODO: implementar
        return "";
    }
    public LocalDate getFecha() {
        // TODO: implementar
        return null;
    }
    public Pedido getPedido() {
        // TODO: implementar
        return null;
    }
    public double getSubtotal() {
        // TODO: implementar
        return 0;
    }
    public double getIgv() {
        // TODO: implementar
        return 0;
    }
    public double getTotal() {
        // TODO: implementar
        return 0;
    }
    public double getAdelanto() {
        // TODO: implementar
        return 0;
    }
    public double getSaldo() {
        // TODO: implementar
        return 0;
    }
}
