package clases.inventario;

import clases.interfaces.Inventariable;

/**
 * Clase abstracta para los recursos del almacén (RF04).
 * Implementa la interfaz Inventariable: el control de stock es igual para telas e insumos.
 */
public abstract class MateriaPrima implements Inventariable {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   # codigo : String
    //   # stock : double
    //   # stockMinimo : double
    //   # costoUnitario : double

    public MateriaPrima(String codigo, double stock, double stockMinimo, double costoUnitario) {
        // TODO: inicializar los atributos
    }

    public abstract String getDescripcion();

    public abstract String getUnidad();

    @Override
    public boolean haySuficiente(double cantidad) {
        // TODO: implementar
        return false;
    }

    @Override
    public void descontar(double cantidad) {
        // TODO: implementar
    }

    @Override
    public boolean estaBajoMinimo() {
        // TODO: implementar
        return false;
    }

    public String getCodigo() {
        // TODO: implementar
        return "";
    }
    public void setCodigo(String codigo) {
        // TODO: implementar
    }
    public double getStock() {
        // TODO: implementar
        return 0;
    }
    public void setStock(double stock) {
        // TODO: implementar
    }
    public double getStockMinimo() {
        // TODO: implementar
        return 0;
    }
    public void setStockMinimo(double stockMinimo) {
        // TODO: implementar
    }
    public double getCostoUnitario() {
        // TODO: implementar
        return 0;
    }
    public void setCostoUnitario(double costoUnitario) {
        // TODO: implementar
    }

    @Override
    public String toString() {
        // TODO: implementar
        return "";
    }
}
