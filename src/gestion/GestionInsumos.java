package gestion;

import clases.inventario.Insumo;
import utilitario.Validador;

/**
 * RF04 - Gestión de insumos y avíos.
 */
public class GestionInsumos {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - insumos : Insumo[]
    //   - totalInsumos : int

    public GestionInsumos() {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        // código, nombre, unidad, stock, stock mínimo, costo unitario
        registrar(new Insumo("I01", "Hilo poliéster 40/2", "cono", 300, 60, 6.00));
        registrar(new Insumo("I02", "Etiqueta tejida", "unid", 3000, 500, 0.15));
        registrar(new Insumo("I03", "Botón 4 huecos", "unid", 2000, 400, 0.10));
        registrar(new Insumo("I04", "Cierre metálico 18 cm", "unid", 500, 120, 1.20));
        registrar(new Insumo("I05", "Broche de presión", "unid", 900, 300, 0.25));
        registrar(new Insumo("I06", "Remache para jean", "unid", 2200, 400, 0.12));
        registrar(new Insumo("I07", "Bolsa de empaque", "unid", 150, 300, 0.30));
    }

    public Insumo buscarPorCodigo(String codigo) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(Insumo in) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(Insumo in) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    public String actualizar(Insumo datos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String codigo, GestionModelos gestionModelos) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    public Insumo[] getInsumos() {
        // TODO: implementar
        return new Insumo[0];
    }
    public int getTotalInsumos() {
        // TODO: implementar
        return 0;
    }
}
