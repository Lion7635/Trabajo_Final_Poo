package clases.pedidos;

import clases.catalogo.Paquete;
import clases.inventario.Tela;

/**
 * Paquete promocional pedido en una talla y un color.
 */
public class DetallePaquete extends ItemPedido {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - paquete : Paquete
    //   - talla : String
    //   - color : String
    //   - telas : Tela[]

    public DetallePaquete(Paquete paquete, String talla, String color, Tela[] telas, int cantidad) {
        super(cantidad);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipoItem() {
        // TODO: implementar
        return "";
    }

    @Override
    public String getDescripcion() {
        // TODO: implementar
        return "";
    }

    @Override
    public double getPrecioUnitario() {
        // TODO: implementar
        return 0;
    }

    // Se respeta el precio promocional cerrado
    @Override
    public double calcularSubtotal() {
        // TODO: implementar
        return 0;
    }

    @Override
    public double calcularCosto() {
        // TODO: implementar
        return 0;
    }

    // Convierte el paquete en sus prendas: cantidad de paquetes x prendas de cada modelo
    @Override
    public DetallePrenda[] getPrendas() {
        // TODO: implementar
        return new DetallePrenda[0];
    }

    @Override
    public boolean requiereAcabado() {
        // TODO: implementar
        return false;
    }

    @Override
    public boolean incluyeLogo() {
        // TODO: implementar
        return false;
    }

    public Paquete getPaquete() {
        // TODO: implementar
        return null;
    }
    public String getTalla() {
        // TODO: implementar
        return "";
    }
    public String getColor() {
        // TODO: implementar
        return "";
    }
}
