package clases.pedidos;

import clases.inventario.Tela;
import clases.prendas.ModeloPrenda;

/**
 * Línea de pedido por el modelo, color (tela) y talla.
 */
public class DetallePrenda extends ItemPedido {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - modelo : ModeloPrenda
    //   - tela : Tela
    //   - talla : String

    public DetallePrenda(ModeloPrenda modelo, Tela tela, String talla, int cantidad) {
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

    @Override
    public double calcularSubtotal() {
        // TODO: implementar
        return 0;
    }

    // Usa el método polimórfico del modelo (Polo, Jean o Casaca)
    @Override
    public double calcularCosto() {
        // TODO: implementar
        return 0;
    }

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

    public ModeloPrenda getModelo() {
        // TODO: implementar
        return null;
    }
    public Tela getTela() {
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
