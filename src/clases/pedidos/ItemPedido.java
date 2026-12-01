package clases.pedidos;

import clases.interfaces.Calculable;
import clases.inventario.Insumo;
import clases.inventario.Tela;

/**
 * Clase abstracta para cada línea del pedido (RF05).
 * Subclases: DetallePrenda, DetalleServicio, DetallePaquete.
 * La factura da un recorrido al arreglo de ítems y llama a sus métodos sin saber de qué tipo son (polimorfismo).
 * @author [20243804]
 */
public abstract class ItemPedido implements Calculable {
    
    // Atributo protected (representado con # en el diagrama UML)
    protected int cantidad;

    public ItemPedido(int cantidad) {
        this.cantidad = cantidad;
    }

    public abstract String getTipoItem();          // Prenda, Servicio o Paquete

    public abstract String getDescripcion();

    public abstract double getPrecioUnitario();

    // Prendas físicas que hay que fabricar por este ítem (un servicio no tiene prendas)
    public abstract DetallePrenda[] getPrendas();

    public abstract boolean requiereAcabado();    // estampado o bordado

    public abstract boolean incluyeLogo();

    public int getTotalPrendas() {
        int total = 0;
        DetallePrenda[] prendas = getPrendas();
        if (prendas != null) {
            for (DetallePrenda p : prendas) {
                if (p != null) {
                    total += p.getCantidad();
                }
            }
        }
        return total;
    }

    // Metros netos (sin merma) de una tela que necesita este ítem
   public double getMetrosTela(Tela tela) {
        double totalMetros = 0;
        DetallePrenda[] prendas = getPrendas();
        
        if (prendas != null) {
            for (DetallePrenda p : prendas) {
                if (p != null && p.getTela() == tela) {
                    totalMetros += p.getModelo().getConsumo(p.getTalla()) * p.getCantidad();
                }
            }
        }
        return totalMetros;
    }

    // Cantidad de un insumo que necesita este ítem
    public double getCantidadInsumo(Insumo insumo) {
        double total = 0;
        DetallePrenda[] prendas = getPrendas();
        
        if (prendas != null) {
            for (DetallePrenda p : prendas) {
                if (p != null) {
                    total += p.getModelo().getCantidadInsumo(insumo) * p.getCantidad();
                }
            }
        }
        return total;
    }

    public int getCantidad() {
        return this.cantidad;
    }
    
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
