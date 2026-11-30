package clases.prendas;

public class Casaca extends ModeloPrenda {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - costoForro : double
    //   - costoAvios : double

    public Casaca(String codigo, String nombre, String tipoTela, double[] consumoPorTalla,
            int tiempoConfeccion, double precioVenta, double costoCostura, boolean activo,
            double costoForro, double costoAvios) {
        super(codigo, nombre, tipoTela, consumoPorTalla, tiempoConfeccion, precioVenta, costoCostura, activo);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    // Casaca: tela + costura + forro + avíos (+ insumos asignados)
    @Override
    public double calcularCostoProduccion(String talla, double costoMetroTela) {
        // TODO: implementar
        return 0;
    }

    public double getCostoForro() {
        // TODO: implementar
        return 0;
    }
    public void setCostoForro(double costoForro) {
        // TODO: implementar
    }
    public double getCostoAvios() {
        // TODO: implementar
        return 0;
    }
    public void setCostoAvios(double costoAvios) {
        // TODO: implementar
    }
}
