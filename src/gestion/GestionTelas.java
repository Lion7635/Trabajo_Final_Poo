package gestion;

import clases.inventario.Tela;
import utilitario.Validador;

/**
 * RF04 - Gestión de telas.
 */
public class GestionTelas {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - telas : Tela[]
    //   - totalTelas : int

    public GestionTelas() {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        // código, tipo, color, metros en stock, stock mínimo, costo por metro
        registrar(new Tela("T01", "Jersey Algodón Pima", "Negro", 1400, 250, 14.50));
        registrar(new Tela("T02", "Jersey Algodón Pima", "Blanco", 1200, 250, 14.50));
        registrar(new Tela("T03", "Jersey Algodón Pima", "Azul marino", 300, 150, 14.50));
        registrar(new Tela("T04", "Piqué Algodón", "Blanco", 900, 200, 12.00));
        registrar(new Tela("T05", "Piqué Algodón", "Azul marino", 1000, 200, 12.00));
        registrar(new Tela("T06", "Denim 12 oz", "Azul índigo", 1100, 250, 18.00));
        registrar(new Tela("T07", "Denim 12 oz", "Negro", 300, 200, 18.00));
        registrar(new Tela("T08", "Drill Poliéster", "Negro", 800, 150, 11.00));
        registrar(new Tela("T09", "Drill Poliéster", "Azul marino", 400, 150, 11.00));
        registrar(new Tela("T10", "Polar", "Azul marino", 250, 120, 15.00));
    }

    public Tela buscarPorCodigo(String codigo) {
        // TODO: implementar
        return null;
    }

    public Tela buscarPorTipoYColor(String tipo, String color) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(Tela t) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(Tela t) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    public String actualizar(Tela datos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String codigo, GestionPedidos gestionPedidos) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    // Tipos de tela sin repetir (para los combos)
    public String[] getTiposDistintos() {
        // TODO: implementar
        return new String[0];
    }

    // Colores disponibles de un tipo de tela (tipo = null para todos)
    public String[] getColores(String tipo) {
        // TODO: implementar
        return new String[0];
    }

    public Tela[] getTelas() {
        // TODO: implementar
        return new Tela[0];
    }
    public int getTotalTelas() {
        // TODO: implementar
        return 0;
    }
}
