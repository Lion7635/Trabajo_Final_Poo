package clases.inventario;

/**
 * Insumo o avío: botones, cierres, etiquetas, hilos, etc.
 */
public class Insumo extends MateriaPrima {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - nombre : String
    //   - unidad : String

    public Insumo(String codigo, String nombre, String unidad, double stock, double stockMinimo, double costoUnitario) {
        super(codigo, stock, stockMinimo, costoUnitario);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getDescripcion() {
        // TODO: implementar
        return "";
    }

    @Override
    public String getUnidad() {
        // TODO: implementar
        return "";
    }

    public String getNombre() {
        // TODO: implementar
        return "";
    }
    public void setNombre(String nombre) {
        // TODO: implementar
    }
    public void setUnidad(String unidad) {
        // TODO: implementar
    }
}
