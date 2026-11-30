package gestion;

import clases.empleados.Administrador;
import clases.empleados.EjecutivoVentas;
import clases.empleados.Empleado;
import clases.empleados.JefeProduccion;
import utilitario.Validador;

/**
 * RF01 - Gestión de personal con arreglo de objetos.
 * Convención: los métodos que validan devuelven null si todo salió bien
 * o un texto con la causa del error.
 */
public class GestionEmpleados {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - empleados : Empleado[]
    //   - totalEmpleados : int

    public GestionEmpleados() {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        registrar(new Administrador("41234567", "Jorge", "Quispe Ramos", "admin", "admin123"));
        registrar(new EjecutivoVentas("45678901", "Carla", "Mendoza Ríos", "cmendoza", "ventas123"));
        registrar(new EjecutivoVentas("46789012", "Diego", "Salas Paredes", "dsalas", "ventas123"));
        registrar(new JefeProduccion("42345678", "Rosa", "Huamán Torres", "rhuaman", "prod123"));
        registrar(new JefeProduccion("43456789", "Luis", "Chávez Lino", "lchavez", "prod123"));
    }

    public Empleado buscarPorDni(String dni) {
        // TODO: implementar
        return null;
    }

    public Empleado buscarPorUsuario(String usuario) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(Empleado e) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(Empleado e) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    // Si cambia el rol se reemplaza el objeto, porque cada rol es otra clase
    public String actualizar(Empleado datos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String dni) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    // RF09: recorre el arreglo y usa la interfaz Autenticable
    public Empleado autenticar(String usuario, String contrasena) {
        // TODO: implementar
        return null;
    }

    public int contarPorRol(String rol) {
        // TODO: implementar
        return 0;
    }

    public Empleado[] getEmpleados() {
        // TODO: implementar
        return new Empleado[0];
    }
    public int getTotalEmpleados() {
        // TODO: implementar
        return 0;
    }
}
