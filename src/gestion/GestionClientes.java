package gestion;

import clases.clientes.Cliente;
import clases.clientes.ClienteInstitucional;
import clases.clientes.ClienteMayorista;
import clases.clientes.ClienteMinorista;
import utilitario.Validador;

/**
 * RF03 - Gestión de clientes con arreglo de objetos.
 */
public class GestionClientes {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - clientes : Cliente[]
    //   - totalClientes : int

    public GestionClientes() {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        registrar(new ClienteMinorista("45612378", "Lucía Fernández (Bodega Moda Lucía)",
                "987654321", "lucia.moda@gmail.com", "Jr. Gamarra 650, La Victoria"));
        registrar(new ClienteMinorista("10712345671", "Boutique Valeria E.I.R.L.",
                "956123478", "ventas@boutiquevaleria.pe", "Av. Larco 345, Miraflores"));
        registrar(new ClienteMayorista("20512345678", "Distribuidora Textil Andina S.A.C.",
                "014567890", "compras@textilandina.pe", "Av. Argentina 1520, Cercado de Lima"));
        registrar(new ClienteInstitucional("20498765432", "Colegio San Martín de Porres",
                "012345678", "administracion@csmp.edu.pe", "Av. Brasil 2100, Pueblo Libre"));
        registrar(new ClienteInstitucional("20601234567", "Corporación Minera del Sur S.A.",
                "016549870", "logistica@minerasur.com.pe", "Av. Javier Prado Este 4200, Surco"));
    }

    public Cliente buscarPorDocumento(String documento) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(Cliente c) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(Cliente c) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    public String actualizar(Cliente datos, GestionPedidos gestionPedidos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String documento, GestionPedidos gestionPedidos) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    // ---------- Búsqueda (sobrecarga de métodos, Semana 07) ----------

    // Clientes cuyo documento o nombre contiene el texto ("" devuelve todos)
    public Cliente[] buscar(String texto) {
        // TODO: implementar
        return new Cliente[0];
    }

    // Igual que la anterior, pero además filtra por tipo de cliente
    public Cliente[] buscar(String texto, String tipo) {
        // TODO: implementar
        return new Cliente[0];
    }

    private boolean coincide(Cliente c, String texto, String tipo) {
        // TODO: implementar
        return false;
    }

    // ---------- Ordenamiento burbuja por nombre (Semana 08) ----------
    public void ordenarPorNombre() {
        // TODO: implementar
    }

    public Cliente[] getClientes() {
        // TODO: implementar
        return new Cliente[0];
    }
    public int getTotalClientes() {
        // TODO: implementar
        return 0;
    }
}
