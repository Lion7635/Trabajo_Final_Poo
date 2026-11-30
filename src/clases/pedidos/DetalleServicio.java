package clases.pedidos;

import clases.catalogo.ServicioAcabado;

/**
 * Servicio de acabado aplicado a una cantidad de prendas del pedido.
 */
public class DetalleServicio extends ItemPedido {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - servicio : ServicioAcabado

    public DetalleServicio(ServicioAcabado servicio, int cantidadPrendas) {
        super(cantidadPrendas);   // llamada al constructor del padre (ya está hecha)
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

    @Override
    public double calcularCosto() {
        // TODO: implementar
        return 0;
    }

    // Un servicio no agrega prendas nuevas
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

    public ServicioAcabado getServicio() {
        // TODO: implementar
        return null;
    }
}
