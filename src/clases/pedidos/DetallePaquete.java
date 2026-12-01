package clases.pedidos;

import clases.catalogo.Paquete;
import clases.catalogo.ServicioAcabado;
import clases.inventario.Tela;

/**
 * Paquete de promocion pedido en una talla y color.
 * @author [Escribe aquí tu Nombre]
 */
public class DetallePaquete extends ItemPedido {
    
    private Paquete paquete;
    private String talla;
    private String color;
    private Tela[] telas;

    public DetallePaquete(Paquete paquete, String talla, String color, Tela[] telas, int cantidad) {
        super(cantidad);
        this.paquete = paquete;
        this.talla = talla;
        this.color = color;
        this.telas = telas;
    }

    @Override
    public String getTipoItem() { return "Paquete"; }

    @Override
    public String getDescripcion() {
        return "Paquete: " + paquete.getNombre() + " - Talla: " + talla + " - Color: " + color;
    }

    @Override
    public double getPrecioUnitario() {
        return paquete.getPrecioPromocional();
    }

    @Override
    public double calcularSubtotal() {
        return getPrecioUnitario() * getCantidad();
    }

    @Override
    public double calcularCosto() {
        double costoTotal = 0;
        
        // 1. Sumar el costo de las prendas (modelos)
        DetallePrenda[] prendas = getPrendas();
        for (DetallePrenda p : prendas) {
            if (p != null) {
                costoTotal += p.calcularCosto();
            }
        }
        
        // 2. Sumar el costo de los servicios (acabados) - Instrucción de tu compañero
        if (paquete.getServicios() != null) {
            for (ServicioAcabado s : paquete.getServicios()) {
                if (s != null) {
                    costoTotal += s.getCostoPorPrenda() * getTotalPrendas();
                }
            }
        }
        
        return costoTotal;
    }

    @Override
    public DetallePrenda[] getPrendas() {
        // Instrucción de tu compañero: Recorrer paquete.getTotalModelos()
        if (paquete == null || paquete.getModelos() == null) {
            return new DetallePrenda[0];
        }
        
        int totalModelos = paquete.getTotalModelos();
        DetallePrenda[] resultado = new DetallePrenda[totalModelos];
        
        for (int i = 0; i < totalModelos; i++) {
            Tela telaAsignada = (this.telas != null && i < this.telas.length) ? this.telas[i] : null;
            int cantidadPrenda = paquete.getCantidades()[i] * getCantidad();
            
            // Crear el nuevo DetallePrenda
            resultado[i] = new DetallePrenda(paquete.getModelos()[i], telaAsignada, this.talla, cantidadPrenda);
        }
        
        return resultado;
    }

    @Override
    public boolean requiereAcabado() {
        // Instrucción de tu compañero: Revisar paquete.getServicios()
        if (paquete.getServicios() != null) {
            for (ServicioAcabado s : paquete.getServicios()) {
                if (s != null && s.isRequiereEtapaAcabado()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public boolean incluyeLogo() {
        // Instrucción de tu compañero: Revisar paquete.getServicios()
        if (paquete.getServicios() != null) {
            for (ServicioAcabado s : paquete.getServicios()) {
                if (s != null && s.isConLogo()) {
                    return true;
                }
            }
        }
        return false;
    }

    public Paquete getPaquete() { return this.paquete; }
    public String getTalla() { return this.talla; }
    public String getColor() { return this.color; }
}
