package gestion;

import clases.comprobantes.Boleta;
import clases.comprobantes.Comprobante;
import clases.comprobantes.Factura;
import clases.pedidos.Pedido;
import java.time.LocalDate;

/**
 * RF07 - Emisión de comprobantes con numeración correlativa por serie.
 */
public class GestionComprobantes {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - comprobantes : Comprobante[]
    //   - totalComprobantes : int
    //   - correlativoBoletas : int
    //   - correlativoFacturas : int

    public GestionComprobantes() {
        // TODO: inicializar los atributos
    }

    public Comprobante emitirBoleta(Pedido pedido, LocalDate fecha) {
        // TODO: implementar
        return null;
    }

    public Comprobante emitirFactura(Pedido pedido, LocalDate fecha, String ruc, String razonSocial) {
        // TODO: implementar
        return null;
    }

    private void guardar(Comprobante c) {
        // TODO: implementar
    }

    public Comprobante[] getComprobantes() {
        // TODO: implementar
        return new Comprobante[0];
    }
    public int getTotalComprobantes() {
        // TODO: implementar
        return 0;
    }
}
