package clases.prendas;

import clases.inventario.Insumo;

/**
 * Clase abstracta para los modelos de prendas (RF02).
 * El costo de producción se calcula de forma distinta en cada subclase (polimorfismo).
 */
public abstract class ModeloPrenda {

    public static final String[] TALLAS = {"S", "M", "L", "XL"};
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - codigo : String
    //   - nombre : String
    //   - tipoTela : String
    //   - consumoPorTalla : double[]
    //   - tiempoConfeccion : int
    //   - precioVenta : double
    //   - costoCostura : double
    //   - activo : boolean
    //   - insumos : InsumoRequerido[]
    //   - totalInsumos : int

    public ModeloPrenda(String codigo, String nombre, String tipoTela, double[] consumoPorTalla,
            int tiempoConfeccion, double precioVenta, double costoCostura, boolean activo) {
        // TODO: inicializar los atributos
    }

    public abstract String getTipo();

    /**
     * Método polimórfico: cada tipo de prenda calcula su costo a su manera.
     * @param talla S, M, L o XL
     * @param costoMetroTela costo por metro de la tela usada
     */
    public abstract double calcularCostoProduccion(String talla, double costoMetroTela);

    // Parte común del costo: tela + costura (lo usan las subclases con super)
    protected double calcularCostoTelaYCostura(String talla, double costoMetroTela) {
        // TODO: implementar
        return 0;
    }

    // Costo de los insumos (botones, hilos, etiquetas...) de una prenda
    public double calcularCostoInsumos() {
        // TODO: implementar
        return 0;
    }

    public static int indiceTalla(String talla) {
        // TODO: implementar
        return 0;
    }

    public double getConsumo(String talla) {
        // TODO: implementar
        return 0;
    }

    // ---- Insumos requeridos (arreglo de objetos) ----
    public boolean agregarInsumo(Insumo insumo, double cantidadPorPrenda) {
        // TODO: implementar
        return false;
    }

    public boolean quitarInsumo(String codigoInsumo) {
        // TODO: implementar
        return false;
    }

    public double getCantidadInsumo(Insumo insumo) {
        // TODO: implementar
        return 0;
    }

    public void limpiarInsumos() {
        // TODO: implementar
    }

    public boolean usaInsumo(Insumo insumo) {
        // TODO: implementar
        return false;
    }

    public void copiarInsumosDe(ModeloPrenda otro) {
        // TODO: implementar
    }

    public String getEstado() {
        // TODO: implementar
        return "";
    }

    public String getCodigo() {
        // TODO: implementar
        return "";
    }
    public void setCodigo(String codigo) {
        // TODO: implementar
    }
    public String getNombre() {
        // TODO: implementar
        return "";
    }
    public void setNombre(String nombre) {
        // TODO: implementar
    }
    public String getTipoTela() {
        // TODO: implementar
        return "";
    }
    public void setTipoTela(String tipoTela) {
        // TODO: implementar
    }
    public double[] getConsumoPorTalla() {
        // TODO: implementar
        return new double[0];
    }
    public void setConsumoPorTalla(double[] consumoPorTalla) {
        // TODO: implementar
    }
    public int getTiempoConfeccion() {
        // TODO: implementar
        return 0;
    }
    public void setTiempoConfeccion(int tiempoConfeccion) {
        // TODO: implementar
    }
    public double getPrecioVenta() {
        // TODO: implementar
        return 0;
    }
    public void setPrecioVenta(double precioVenta) {
        // TODO: implementar
    }
    public double getCostoCostura() {
        // TODO: implementar
        return 0;
    }
    public void setCostoCostura(double costoCostura) {
        // TODO: implementar
    }
    public boolean isActivo() {
        // TODO: implementar
        return false;
    }
    public void setActivo(boolean activo) {
        // TODO: implementar
    }
    public InsumoRequerido[] getInsumos() {
        // TODO: implementar
        return new InsumoRequerido[0];
    }
    public int getTotalInsumos() {
        // TODO: implementar
        return 0;
    }

    @Override
    public String toString() {
        // TODO: implementar
        return "";
    }
}
