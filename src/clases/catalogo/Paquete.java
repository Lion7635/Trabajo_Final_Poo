package clases.catalogo;

import clases.prendas.ModeloPrenda;

/**
 * Paquete promocional (RF04): se compone de modelos de prendas y servicios
 * ya existentes (agregación) y tiene un precio promocional cerrado.
 */
public class Paquete {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - codigo : String
    //   - nombre : String
    //   - precioPromocional : double
    //   - modelos : ModeloPrenda[]
    //   - cantidades : int[]
    //   - totalModelos : int
    //   - servicios : ServicioAcabado[]
    //   - totalServicios : int

    public Paquete(String codigo, String nombre, double precioPromocional) {
        // TODO: inicializar los atributos
    }

    public boolean agregarModelo(ModeloPrenda modelo, int cantidad) {
        // TODO: implementar
        return false;
    }

    public boolean quitarModelo(String codigoModelo) {
        // TODO: implementar
        return false;
    }

    public boolean agregarServicio(ServicioAcabado servicio) {
        // TODO: implementar
        return false;
    }

    public boolean quitarServicio(String codigoServicio) {
        // TODO: implementar
        return false;
    }

    // Prendas que trae un paquete
    public int getPrendasPorPaquete() {
        // TODO: implementar
        return 0;
    }

    // Un paquete no se puede vender si alguno de sus modelos está descontinuado
    public boolean estaDisponible() {
        // TODO: implementar
        return false;
    }

    public boolean contieneModelo(ModeloPrenda modelo) {
        // TODO: implementar
        return false;
    }

    public boolean contieneServicio(ServicioAcabado servicio) {
        // TODO: implementar
        return false;
    }

    // Precio que tendrían las prendas y servicios si se compraran por separado
    public double getPrecioRegular() {
        // TODO: implementar
        return 0;
    }

    public String getContenido() {
        // TODO: implementar
        return "";
    }

    public String getCodigo() {
        // TODO: implementar
        return "";
    }
    public void setCodigo(String codigo) {
        // TODO: implementar
    }
    public String getNombre() {
        // TODO: implementar
        return "";
    }
    public void setNombre(String nombre) {
        // TODO: implementar
    }
    public double getPrecioPromocional() {
        // TODO: implementar
        return 0;
    }
    public void setPrecioPromocional(double precioPromocional) {
        // TODO: implementar
    }
    public ModeloPrenda[] getModelos() {
        // TODO: implementar
        return new ModeloPrenda[0];
    }
    public int[] getCantidades() {
        // TODO: implementar
        return new int[0];
    }
    public int getTotalModelos() {
        // TODO: implementar
        return 0;
    }
    public ServicioAcabado[] getServicios() {
        // TODO: implementar
        return new ServicioAcabado[0];
    }
    public int getTotalServicios() {
        // TODO: implementar
        return 0;
    }

    @Override
    public String toString() {
        // TODO: implementar
        return "";
    }
}
