package clases.pedidos;

import clases.catalogo.ServicioAcabado;

/**
 * Servicio de acabado aplicado a una cantidad de prendas del pedido.
 * @author [20243804]
 */
public class DetalleServicio extends ItemPedido {
    
    // Atributo de la clase
    private ServicioAcabado servicio;

    public DetalleServicio(ServicioAcabado servicio, int cantidadPrendas) {
        super(cantidadPrendas);   // llamada al constructor del padre (ya está hecha)
        // Inicializamos el atributo
        this.servicio = servicio;
    }

    @Override
    public String getTipoItem() {
        return "Servicio";
    }

    @Override
    public String getDescripcion() {
        // Asumiendo que ServicioAcabado tiene un método getNombre()
        return "Servicio de acabado: " + servicio.getNombre();
    }

    @Override
    public double getPrecioUnitario() {
        return servicio.getPrecioPorPrenda();
    }

    @Override
    public double calcularSubtotal() {
        // El subtotal es el precio del servicio multiplicado por la cantidad de prendas
        return getPrecioUnitario() * getCantidad();
    }

    @Override
    public double calcularCosto() {
        // Asumimos que ServicioAcabado tiene un método para obtener su precio
        return servicio.getCostoPorPrenda() * getCantidad();
    }

    // Un servicio no agrega prendas nuevas
    @Override
    public DetallePrenda[] getPrendas() {
        return new DetallePrenda[0];
    }

    @Override
    public boolean requiereAcabado() {
        // El servicio en sí mismo es un acabado, no requiere otro extra
        return servicio.isRequiereEtapaAcabado();
    }

    @Override
    public boolean incluyeLogo() {
        // Depende de la lógica de tu negocio, por defecto false
        return servicio.isConLogo();
    }

    public ServicioAcabado getServicio() {
        return this.servicio;
    }
}
