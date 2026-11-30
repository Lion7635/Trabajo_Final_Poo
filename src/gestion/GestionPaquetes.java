package gestion;

import clases.catalogo.Paquete;
import clases.catalogo.ServicioAcabado;
import clases.prendas.ModeloPrenda;
import utilitario.Validador;

/**
 * RF04 - Gestión de paquetes promocionales.
 */
public class GestionPaquetes {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - paquetes : Paquete[]
    //   - totalPaquetes : int

    public GestionPaquetes(GestionModelos gestionModelos, GestionServicios gestionServicios) {
        // TODO: crear el arreglo y el contador antes de registrar los datos

        // Datos iniciales: se registran al crear la gestión (igual que en los laboratorios)
        // Un paquete agrupa modelos y servicios que ya existen (agregación)
        Paquete uniforme = new Paquete("P01", "Uniforme Escolar Completo", 175.00);
        uniforme.agregarModelo(gestionModelos.buscarPorCodigo("M02"), 2);
        uniforme.agregarModelo(gestionModelos.buscarPorCodigo("M05"), 1);
        uniforme.agregarServicio(gestionServicios.buscarPorCodigo("S02"));
        registrar(uniforme);

        Paquete kit = new Paquete("P02", "Kit Corporativo", 199.00);
        kit.agregarModelo(gestionModelos.buscarPorCodigo("M01"), 2);
        kit.agregarModelo(gestionModelos.buscarPorCodigo("M04"), 1);
        kit.agregarServicio(gestionServicios.buscarPorCodigo("S02"));
        kit.agregarServicio(gestionServicios.buscarPorCodigo("S03"));
        registrar(kit);
    }

    public Paquete buscarPorCodigo(String codigo) {
        // TODO: implementar
        return null;
    }

    private String validarDatos(Paquete p) {
        // TODO: implementar
        return "Pendiente de implementar: validarDatos()";
    }

    public String registrar(Paquete p) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    // Se reemplaza el objeto: los pedidos ya registrados conservan el paquete con el que se vendieron
    public String actualizar(Paquete datos) {
        // TODO: implementar
        return "Pendiente de implementar: actualizar()";
    }

    public String eliminar(String codigo) {
        // TODO: implementar
        return "Pendiente de implementar: eliminar()";
    }

    public boolean usaModelo(ModeloPrenda modelo) {
        // TODO: implementar
        return false;
    }

    public boolean usaServicio(ServicioAcabado servicio) {
        // TODO: implementar
        return false;
    }

    public Paquete[] getPaquetes() {
        // TODO: implementar
        return new Paquete[0];
    }
    public int getTotalPaquetes() {
        // TODO: implementar
        return 0;
    }
}
