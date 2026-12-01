package clases.pedidos;

import clases.clientes.Cliente;
import clases.comprobantes.Comprobante;
import clases.empleados.EjecutivoVentas;
import clases.empleados.JefeProduccion;
import clases.inventario.Insumo;
import clases.inventario.Tela;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Pedido de producción (RF05, RF06, RF07).
 * @author [Escribe aquí tu Nombre]
 */
public class Pedido {

    public static final String REGISTRADO = "Registrado";
    public static final String CONFIRMADO = "Confirmado";
    public static final String EN_CORTE = "En Corte";
    public static final String EN_CONFECCION = "En Confección";
    public static final String EN_ACABADO = "En Acabado";
    public static final String LISTO_DESPACHO = "Listo para Despacho";
    public static final String ENTREGADO = "Entregado";
    public static final String CANCELADO = "Cancelado";

    public static final String[] ETAPAS_ACTIVAS = {REGISTRADO, CONFIRMADO, EN_CORTE, EN_CONFECCION, EN_ACABADO, LISTO_DESPACHO};

    public static final double IGV = 0.18;
    public static final double MERMA = 0.05;
    public static final double PORCENTAJE_ADELANTO = 0.50;

    private int numero;
    private LocalDate fechaRegistro;
    private LocalDate fechaEntrega;
    private Cliente cliente;
    private EjecutivoVentas ejecutivo;
    private JefeProduccion jefeProduccion;
    private ItemPedido[] items;
    private int totalItems;
    private String estado;
    private HistorialEstado[] historial;
    private int totalHistorial;
    private double adelanto;
    private String situacionAdelanto;
    private int[] defectuososPorTalla;
    private double metrosConsumidos;
    private double metrosMerma;
    private LocalDate fechaDespacho;
    private Comprobante comprobante;

    public Pedido(Cliente cliente, EjecutivoVentas ejecutivo, LocalDate fechaRegistro, LocalDate fechaEntrega) {
        this.cliente = cliente;
        this.ejecutivo = ejecutivo;
        this.fechaRegistro = fechaRegistro;
        this.fechaEntrega = fechaEntrega;
        this.items = new ItemPedido[100];
        this.totalItems = 0;
        this.historial = new HistorialEstado[50];
        this.totalHistorial = 0;
        this.defectuososPorTalla = new int[4]; 
        this.estado = REGISTRADO;
        this.adelanto = 0.0;
        this.situacionAdelanto = "Pendiente";
    }

    public boolean agregarItem(ItemPedido item) {
        if (item != null && totalItems < items.length) {
            items[totalItems] = item;
            totalItems++;
            return true;
        }
        return false;
    }

    public boolean quitarItem(int posicion) {
        if (posicion >= 0 && posicion < totalItems) {
            for (int i = posicion; i < totalItems - 1; i++) {
                items[i] = items[i + 1];
            }
            items[totalItems - 1] = null;
            totalItems--;
            return true;
        }
        return false;
    }

    public int getTotalPrendas() {
        int total = 0;
        for (int i = 0; i < totalItems; i++) {
            total += items[i].getTotalPrendas();
        }
        return total;
    }

    public double getMetrosNetos(Tela tela) {
        double total = 0;
        for (int i = 0; i < totalItems; i++) {
            total += items[i].getMetrosTela(tela);
        }
        return total;
    }

    public double getMetrosConMerma(Tela tela) {
        return getMetrosNetos(tela) * (1 + MERMA);
    }

    public double getCantidadInsumo(Insumo insumo) {
        double total = 0;
        for (int i = 0; i < totalItems; i++) {
            total += items[i].getCantidadInsumo(insumo);
        }
        return total;
    }

    public boolean requiereAcabado() {
        for (int i = 0; i < totalItems; i++) {
            if (items[i].requiereAcabado()) return true;
        }
        return false;
    }

    public boolean incluyeLogo() {
        for (int i = 0; i < totalItems; i++) {
            if (items[i].incluyeLogo()) return true;
        }
        return false;
    }

    public double getSubtotalPorTipo(String tipoItem) {
        double total = 0;
        for (int i = 0; i < totalItems; i++) {
            if (items[i].getTipoItem().equalsIgnoreCase(tipoItem)) {
                total += items[i].calcularSubtotal();
            }
        }
        return total;
    }

    public double calcularDescuento() {
        if (cliente != null) {
            double subtotalPrendas = getSubtotalPorTipo("Prenda");
            return cliente.calcularDescuento(subtotalPrendas, getTotalPrendas(), incluyeLogo());
        }
        return 0.0;
    }

    public double calcularSubtotal() {
        double totalBruto = getSubtotalPorTipo("Prenda") + getSubtotalPorTipo("Servicio") + getSubtotalPorTipo("Paquete");
        return totalBruto - calcularDescuento();
    }

    public double calcularIgv() {
        return calcularSubtotal() * IGV;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularIgv();
    }

    public double calcularAdelantoRequerido() {
        return calcularTotal() * PORCENTAJE_ADELANTO;
    }

    public double calcularSaldo() {
        return calcularTotal() - this.adelanto;
    }

    public double calcularCostoProduccion() {
        double totalCosto = 0;
        for (int i = 0; i < totalItems; i++) {
            totalCosto += items[i].calcularCosto();
        }
        return totalCosto;
    }

    public void cambiarEstado(String nuevoEstado, String usuario, String observacion, LocalDate fecha) {
        HistorialEstado nuevoHistorial = new HistorialEstado(
                LocalDateTime.of(fecha, LocalTime.now()), 
                this.estado, 
                nuevoEstado, 
                usuario, 
                observacion
        );
        
        if (totalHistorial < historial.length) {
            historial[totalHistorial] = nuevoHistorial;
            totalHistorial++;
        }
        this.estado = nuevoEstado;
    }

    public int getPrendasPorTalla(int indiceTalla) {
        String tallaBuscada = "";
        if (indiceTalla == 0) tallaBuscada = "S";
        else if (indiceTalla == 1) tallaBuscada = "M";
        else if (indiceTalla == 2) tallaBuscada = "L";
        else if (indiceTalla == 3) tallaBuscada = "XL";

        int total = 0;
        for (int i = 0; i < totalItems; i++) {
            if (items[i] instanceof DetallePrenda) {
                DetallePrenda prenda = (DetallePrenda) items[i];
                if (prenda.getTalla().equalsIgnoreCase(tallaBuscada)) {
                    total += prenda.getCantidad();
                }
            }
        }
        return total;
    }

    public boolean estaFinalizado() {
        return this.estado.equals(ENTREGADO) || this.estado.equals(CANCELADO);
    }

    public boolean yaFueCortado() {
        return this.metrosConsumidos > 0 || this.estado.equals(EN_CORTE) || this.estado.equals(EN_CONFECCION) 
               || this.estado.equals(EN_ACABADO) || this.estado.equals(LISTO_DESPACHO) || this.estado.equals(ENTREGADO);
    }

    public void registrarDefectuosos(int[] defectuosos) {
        if (defectuosos != null && defectuosos.length == 4) {
            this.defectuososPorTalla = defectuosos;
        }
    }

    public int getTotalDefectuosos() {
        int total = 0;
        for (int i = 0; i < defectuososPorTalla.length; i++) {
            total += defectuososPorTalla[i];
        }
        return total;
    }

    public boolean fueEntregadoATiempo() {
        if (fechaDespacho == null || fechaEntrega == null) return false;
        return !fechaDespacho.isAfter(fechaEntrega);
    }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }
    public String getNumeroTexto() { return String.format("P-%04d", this.numero); }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public LocalDate getFechaEntrega() { return fechaEntrega; }
    public void setFechaEntrega(LocalDate fechaEntrega) { this.fechaEntrega = fechaEntrega; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public EjecutivoVentas getEjecutivo() { return ejecutivo; }
    public JefeProduccion getJefeProduccion() { return jefeProduccion; }
    public void setJefeProduccion(JefeProduccion jefeProduccion) { this.jefeProduccion = jefeProduccion; }
    public ItemPedido[] getItems() { return items; }
    public int getTotalItems() { return totalItems; }
    public String getEstado() { return estado; }
    public HistorialEstado[] getHistorial() { return historial; }
    public int getTotalHistorial() { return totalHistorial; }
    public double getAdelanto() { return adelanto; }
    public void setAdelanto(double adelanto) { this.adelanto = adelanto; }
    public String getSituacionAdelanto() { return situacionAdelanto; }
    public void setSituacionAdelanto(String situacionAdelanto) { this.situacionAdelanto = situacionAdelanto; }
    public int[] getDefectuososPorTalla() { return defectuososPorTalla; }
    public double getMetrosConsumidos() { return metrosConsumidos; }
    public void setMetrosConsumidos(double metrosConsumidos) { this.metrosConsumidos = metrosConsumidos; }
    public double getMetrosMerma() { return metrosMerma; }
    public void setMetrosMerma(double metrosMerma) { this.metrosMerma = metrosMerma; }
    public LocalDate getFechaDespacho() { return fechaDespacho; }
    public void setFechaDespacho(LocalDate fechaDespacho) { this.fechaDespacho = fechaDespacho; }
    public Comprobante getComprobante() { return comprobante; }
    public void setComprobante(Comprobante comprobante) { this.comprobante = comprobante; }

    @Override
    public String toString() {
        return "Pedido " + getNumeroTexto() + " | Cliente: " + (cliente != null ? cliente.getNombreCompleto() : "Sin cliente") + 
               " | Total: S/ " + String.format("%.2f", calcularTotal());
    }
}
