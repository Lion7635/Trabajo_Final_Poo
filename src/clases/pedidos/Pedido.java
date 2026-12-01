package clases.pedidos;

import clases.clientes.Cliente;
import clases.comprobantes.Comprobante;
import clases.empleados.EjecutivoVentas;
import clases.empleados.JefeProduccion;
import clases.inventario.Insumo;
import clases.inventario.Tela;
import clases.prendas.ModeloPrenda;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Pedido de producción (RF05, RF06, RF07).
 * Se compone de un arreglo de ítems (composición) y de un arreglo con el historial de los estados de este.
 */
public class Pedido {

    // Estados del flujo operativo
    public static final String REGISTRADO = "Registrado";
    public static final String CONFIRMADO = "Confirmado";
    public static final String EN_CORTE = "En Corte";
    public static final String EN_CONFECCION = "En Confección";
    public static final String EN_ACABADO = "En Acabado";
    public static final String LISTO_DESPACHO = "Listo para Despacho";
    public static final String ENTREGADO = "Entregado";
    public static final String CANCELADO = "Cancelado";

    // Etapas activas en el orden del tablero
    public static final String[] ETAPAS_ACTIVAS = {REGISTRADO, CONFIRMADO, EN_CORTE, EN_CONFECCION, EN_ACABADO, LISTO_DESPACHO};

    public static final double IGV = 0.18;
    public static final double MERMA = 0.05;
    public static final double PORCENTAJE_ADELANTO = 0.50;
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - numero : int
    //   - fechaRegistro : LocalDate
    //   - fechaEntrega : LocalDate
    //   - cliente : Cliente
    //   - ejecutivo : EjecutivoVentas
    //   - jefeProduccion : JefeProduccion
    //   - items : ItemPedido[]
    //   - totalItems : int
    //   - estado : String
    //   - historial : HistorialEstado[]
    //   - totalHistorial : int
    //   - adelanto : double
    //   - situacionAdelanto : String
    //   - defectuososPorTalla : int[]
    //   - metrosConsumidos : double
    //   - metrosMerma : double
    //   - fechaDespacho : LocalDate
    //   - comprobante : Comprobante

    public Pedido(Cliente cliente, EjecutivoVentas ejecutivo, LocalDate fechaRegistro, LocalDate fechaEntrega) {
        // TODO: inicializar los atributos
    }

    // ---------- Ítems (arreglo de objetos) ----------
    public boolean agregarItem(ItemPedido item) {
        // TODO: implementar
        return false;
    }

    public boolean quitarItem(int posicion) {
        // TODO: implementar
        return false;
    }

    // ---------- Cantidades ----------
    public int getTotalPrendas() {
        // TODO: implementar
        return 0;
    }

    public double getMetrosNetos(Tela tela) {
        // TODO: implementar
        return 0;
    }

    // Consumo por talla x cantidad, más 5% de merma
    public double getMetrosConMerma(Tela tela) {
        // TODO: implementar
        return 0;
    }

    public double getCantidadInsumo(Insumo insumo) {
        // TODO: implementar
        return 0;
    }

    public boolean requiereAcabado() {
        // TODO: implementar
        return false;
    }

    public boolean incluyeLogo() {
        // TODO: implementar
        return false;
    }

    // ---------- Montos (RF07) ----------
    // Suma los subtotales de los ítems de un tipo: "Prenda", "Servicio" o "Paquete"
    public double getSubtotalPorTipo(String tipoItem) {
        // TODO: implementar
        return 0;
    }

    // Descuento polimórfico según el tipo de cliente (solo sobre prendas sueltas)
    public double calcularDescuento() {
        // TODO: implementar
        return 0;
    }

    public double calcularSubtotal() {
        // TODO: implementar
        return 0;
    }

    public double calcularIgv() {
        // TODO: implementar
        return 0;
    }

    public double calcularTotal() {
        // TODO: implementar
        return 0;
    }

    public double calcularAdelantoRequerido() {
        // TODO: implementar
        return 0;
    }

    public double calcularSaldo() {
        // TODO: implementar
        return 0;
    }

    public double calcularCostoProduccion() {
        // TODO: implementar
        return 0;
    }

    // ---------- Estados (RF06) ----------
    public void cambiarEstado(String nuevoEstado, String usuario, String observacion, LocalDate fecha) {
        // TODO: implementar
    }

    // Prendas a fabricar de una talla (0=S, 1=M, 2=L, 3=XL)
    public int getPrendasPorTalla(int indiceTalla) {
        // TODO: implementar
        return 0;
    }

    public boolean estaFinalizado() {
        // TODO: implementar
        return false;
    }

    // Ya se descontó la tela del inventario
    public boolean yaFueCortado() {
        // TODO: implementar
        return false;
    }

    public void registrarDefectuosos(int[] defectuosos) {
        // TODO: implementar
    }

    public int getTotalDefectuosos() {
        // TODO: implementar
        return 0;
    }

    public boolean fueEntregadoATiempo() {
        // TODO: implementar
        return false;
    }

    public int getNumero() {
        // TODO: implementar
        return 0;
    }
    public void setNumero(int numero) {
        // TODO: implementar
    }
    public String getNumeroTexto() {
        // TODO: implementar
        return "";
    }
    public LocalDate getFechaRegistro() {
        // TODO: implementar
        return null;
    }
    public void setFechaRegistro(LocalDate fechaRegistro) {
        // TODO: implementar
    }
    public LocalDate getFechaEntrega() {
        // TODO: implementar
        return null;
    }
    public void setFechaEntrega(LocalDate fechaEntrega) {
        // TODO: implementar
    }
    public Cliente getCliente() {
        // TODO: implementar
        return null;
    }
    public void setCliente(Cliente cliente) {
        // TODO: implementar
    }
    public EjecutivoVentas getEjecutivo() {
        // TODO: implementar
        return null;
    }
    public JefeProduccion getJefeProduccion() {
        // TODO: implementar
        return null;
    }
    public void setJefeProduccion(JefeProduccion jefeProduccion) {
        // TODO: implementar
    }
    public ItemPedido[] getItems() {
        // TODO: implementar
        return new ItemPedido[0];
    }
    public int getTotalItems() {
        // TODO: implementar
        return 0;
    }
    public String getEstado() {
        // TODO: implementar
        return "";
    }
    public HistorialEstado[] getHistorial() {
        // TODO: implementar
        return new HistorialEstado[0];
    }
    public int getTotalHistorial() {
        // TODO: implementar
        return 0;
    }
    public double getAdelanto() {
        // TODO: implementar
        return 0;
    }
    public void setAdelanto(double adelanto) {
        // TODO: implementar
    }
    public String getSituacionAdelanto() {
        // TODO: implementar
        return "";
    }
    public void setSituacionAdelanto(String situacionAdelanto) {
        // TODO: implementar
    }
    public int[] getDefectuososPorTalla() {
        // TODO: implementar
        return new int[0];
    }
    public double getMetrosConsumidos() {
        // TODO: implementar
        return 0;
    }
    public void setMetrosConsumidos(double metrosConsumidos) {
        // TODO: implementar
    }
    public double getMetrosMerma() {
        // TODO: implementar
        return 0;
    }
    public void setMetrosMerma(double metrosMerma) {
        // TODO: implementar
    }
    public LocalDate getFechaDespacho() {
        // TODO: implementar
        return null;
    }
    public void setFechaDespacho(LocalDate fechaDespacho) {
        // TODO: implementar
    }
    public Comprobante getComprobante() {
        // TODO: implementar
        return null;
    }
    public void setComprobante(Comprobante comprobante) {
        // TODO: implementar
    }

    @Override
    public String toString() {
        // TODO: implementar
        return "";
    }
}
