package gestion;

import clases.catalogo.ServicioAcabado;
import utilitario.Validador;

/**
 * RF04 - Gestión de servicios de acabado.
 */
public class GestionServicios {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - servicios : ServicioAcabado[]
    //   - totalServicios : int

    public GestionServicios() {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        // código, nombre, precio por prenda, costo por prenda, ¿es acabado?, ¿lleva logo?
        registrar(new ServicioAcabado("S01", "Estampado serigrafía 1 color", 3.50, 1.40, true, false));
        registrar(new ServicioAcabado("S02", "Bordado de logo", 6.00, 2.50, true, true));
        registrar(new ServicioAcabado("S03", "Empaque personalizado", 1.20, 0.50, false, false));
        registrar(new ServicioAcabado("S04", "Estampado de logo full color", 5.00, 2.00, true, true));
    }

    public ServicioAcabado buscarPorCodigo(String codigo) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(ServicioAcabado s) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(ServicioAcabado s) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    public String actualizar(ServicioAcabado datos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String codigo, GestionPedidos gestionPedidos, GestionPaquetes gestionPaquetes) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    public ServicioAcabado[] getServicios() {
        // TODO: implementar
        return new ServicioAcabado[0];
    }
    public int getTotalServicios() {
        // TODO: implementar
        return 0;
    }
}
