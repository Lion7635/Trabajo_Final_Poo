package clases.prendas;

public class Jean extends ModeloPrenda {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - costoLavado : double

    public Jean(String codigo, String nombre, String tipoTela, double[] consumoPorTalla,
            int tiempoConfeccion, double precioVenta, double costoCostura, boolean activo, double costoLavado) {
        super(codigo, nombre, tipoTela, consumoPorTalla, tiempoConfeccion, precioVenta, costoCostura, activo);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    // Jean: tela + costura + lavado (+ insumos asignados)
    @Override
    public double calcularCostoProduccion(String talla, double costoMetroTela) {
        // TODO: implementar
        return 0;
    }

    public double getCostoLavado() {
        // TODO: implementar
        return 0;
    }
    public void setCostoLavado(double costoLavado) {
        // TODO: implementar
    }
}
