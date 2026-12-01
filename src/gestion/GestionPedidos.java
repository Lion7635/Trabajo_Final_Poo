package gestion;

import clases.catalogo.Paquete;
import clases.catalogo.ServicioAcabado;
import clases.clientes.Cliente;
import clases.comprobantes.Comprobante;
import clases.comprobantes.Factura;
import clases.empleados.Empleado;
import clases.empleados.JefeProduccion;
import clases.inventario.Insumo;
import clases.inventario.Tela;
import clases.pedidos.DetallePaquete;
import clases.pedidos.DetallePrenda;
import clases.pedidos.DetalleServicio;
import clases.pedidos.ItemPedido;
import clases.pedidos.Pedido;
import clases.prendas.ModeloPrenda;
import java.time.DayOfWeek;
import java.time.LocalDate;
import utilitario.Validador;

/**
 * RF05 y RF06 - Registro de pedidos y control de su flujo operativo.
 * Convención: Los métodos devuelven un null si todo salió bien o el texto con la causa del rechazo.
 */
public class GestionPedidos {

    public static final int PRENDAS_MINIMAS = 50;
    public static final int DIAS_MINIMOS_ENTREGA = 7;
    public static final int CAPACIDAD_PRENDAS_POR_DIA = 300;
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - pedidos : Pedido[]
    //   - totalPedidos : int
    //   - correlativo : int
    //   - gestionTelas : GestionTelas
    //   - gestionInsumos : GestionInsumos
    //   - gestionComprobantes : GestionComprobantes

    public GestionPedidos(GestionTelas gestionTelas, GestionInsumos gestionInsumos, GestionComprobantes gestionComprobantes) {
        // TODO: inicializar los atributos
    }

    public Pedido buscarPorNumero(int numero) {
        // TODO: implementar
        return null;
    }

    // =====================================================================
    //  RF05 - REGISTRO Y VALIDACIONES
    // =====================================================================

    public String registrar(Pedido p, LocalDate hoy) {
        // TODO: implementar
        return "Pendiente de implementar: registrar()";
    }

    // Revisa todas las reglas y junta todas las causas de rechazo
    public String validar(Pedido p, LocalDate hoy) {
        // TODO: implementar
        return "Pendiente de implementar: validar()";
    }

    // Tela reservada por pedidos registrados o confirmados que todavía no se cortan
    public double metrosComprometidos(Tela t, Pedido excluir) {
        // TODO: implementar
        return 0;
    }

    public double insumoComprometido(Insumo in, Pedido excluir) {
        // TODO: implementar
        return 0;
    }

    // Prendas de pedidos en curso que se entregan hasta esa fecha
    public int prendasComprometidas(LocalDate hasta, Pedido excluir) {
        // TODO: implementar
        return 0;
    }

    // Días de lunes a sábado entre mañana y la fecha de entrega (Gamarra trabaja los sábados)
    public static int contarDiasHabiles(LocalDate desde, LocalDate hasta) {
        // TODO: implementar
        return 0;
    }

    // Arma la línea de prenda buscando la tela del modelo en el color pedido
    public String crearDetallePrenda(Pedido p, ModeloPrenda modelo, String color, String talla, int cantidad) {
        // TODO: implementar
        return "Pendiente de implementar: crearDetallePrenda()";
    }

    public String crearDetalleServicio(Pedido p, ServicioAcabado servicio, int cantidadPrendas) {
        // TODO: implementar
        return "Pendiente de implementar: crearDetalleServicio()";
    }

    public String crearDetallePaquete(Pedido p, Paquete paquete, String color, String talla, int cantidad) {
        // TODO: implementar
        return "Pendiente de implementar: crearDetallePaquete()";
    }

    // =====================================================================
    //  RF06 - FLUJO DEL PEDIDO
    // =====================================================================

    private String validarModificable(Pedido p) {
        // TODO: implementar
        return "Pendiente de implementar: validarModificable()";
    }

    // Confirmación: el ejecutivo registra el adelanto del 50%
    public String confirmar(Pedido p, double monto, Empleado usuario, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: confirmar()";
    }

    // Corte: se descuentan la tela (con merma) y los insumos del inventario
    public String iniciarCorte(Pedido p, JefeProduccion jefe, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: iniciarCorte()";
    }

    // Avance: En Corte -> En Confección -> En Acabado (solo si lleva estampado o bordado)
    public String registrarAvance(Pedido p, Empleado usuario, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: registrarAvance()";
    }

    public boolean puedeControlCalidad(Pedido p) {
        // TODO: implementar
        return false;
    }

    // Control de calidad: con defectos vuelve a confección; sin defectos pasa a Listo para Despacho
    public String registrarControlCalidad(Pedido p, int[] defectuosos, Empleado usuario, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: registrarControlCalidad()";
    }

    // Despacho: se emite el comprobante y el pedido pasa a Entregado
    public String despachar(Pedido p, String tipoComprobante, String ruc, String razonSocial, Empleado usuario, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: despachar()";
    }

    // Cancelación: antes del corte se devuelve el adelanto; después queda retenido
    public String cancelar(Pedido p, String motivo, Empleado usuario, LocalDate fecha) {
        // TODO: implementar
        return "Pendiente de implementar: cancelar()";
    }

    // =====================================================================
    //  CONSULTAS
    // =====================================================================

    public Pedido[] listarPorEstado(String estado) {
        // TODO: implementar
        return new Pedido[0];
    }

    public boolean tienePedidosActivos(Cliente cliente) {
        // TODO: implementar
        return false;
    }

    public boolean usaModelo(ModeloPrenda modelo) {
        // TODO: implementar
        return false;
    }

    public boolean usaTela(Tela tela) {
        // TODO: implementar
        return false;
    }

    public boolean usaServicio(ServicioAcabado servicio) {
        // TODO: implementar
        return false;
    }

    public Pedido[] getPedidos() {
        // TODO: implementar
        return new Pedido[0];
    }
    public int getTotalPedidos() {
        // TODO: implementar
        return 0;
    }
}
