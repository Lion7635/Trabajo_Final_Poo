package clases.inventario;

public class Tela extends MateriaPrima {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - tipo : String
    //   - color : String

    public Tela(String codigo, String tipo, String color, double metrosStock, double stockMinimo, double costoMetro) {
        super(codigo, metrosStock, stockMinimo, costoMetro);   // llamada al constructor del padre (ya está hecha)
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

    public double getCostoMetro() {
        // TODO: implementar
        return 0;
    }
    public String getTipo() {
        // TODO: implementar
        return "";
    }
    public void setTipo(String tipo) {
        // TODO: implementar
    }
    public String getColor() {
        // TODO: implementar
        return "";
    }
    public void setColor(String color) {
        // TODO: implementar
    }
}
