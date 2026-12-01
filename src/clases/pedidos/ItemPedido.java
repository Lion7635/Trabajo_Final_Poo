package clases.pedidos;

import clases.interfaces.Calculable;
import clases.inventario.Insumo;
import clases.inventario.Tela;

/**
 * Clase abstracta para cada línea del pedido (RF05).
 * Subclases: DetallePrenda, DetalleServicio, DetallePaquete.
 * La factura da un recorrido al arreglo de ítems y llama a sus métodos sin saber de qué tipo son (polimorfismo).
 */
public abstract class ItemPedido implements Calculable {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   # cantidad : int

    public ItemPedido(int cantidad) {
        // TODO: inicializar los atributos
    }

    public abstract String getTipoItem();          // Prenda, Servicio o Paquete

    public abstract String getDescripcion();

    public abstract double getPrecioUnitario();

    // Prendas físicas que hay que fabricar por este ítem (un servicio no tiene prendas)
    public abstract DetallePrenda[] getPrendas();

    public abstract boolean requiereAcabado();    // estampado o bordado

    public abstract boolean incluyeLogo();

    public int getTotalPrendas() {
        // TODO: implementar
        return 0;
    }

    // Metros netos (sin merma) de una tela que necesita este ítem
    public double getMetrosTela(Tela tela) {
        // TODO: implementar
        return 0;
    }

    // Cantidad de un insumo que necesita este ítem
    public double getCantidadInsumo(Insumo insumo) {
        // TODO: implementar
        return 0;
    }

    public int getCantidad() {
        // TODO: implementar
        return 0;
    }
    public void setCantidad(int cantidad) {
        // TODO: implementar
    }
}
