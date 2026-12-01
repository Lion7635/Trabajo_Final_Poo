package gestion;

import clases.catalogo.Paquete;
import clases.catalogo.ServicioAcabado;
import clases.clientes.Cliente;
import clases.comprobantes.Comprobante;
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

/**
 * RF05 y RF06 - Registro de pedidos y control de su flujo operativo.
 * @author [Escribe aquí tu Nombre]
 */
public class GestionPedidos {

    public static final int PRENDAS_MINIMAS = 50;
    public static final int DIAS_MINIMOS_ENTREGA = 7;
    public static final int CAPACIDAD_PRENDAS_POR_DIA = 300;

    private Pedido[] pedidos;
    private int totalPedidos;
    private int correlativo;
    private GestionTelas gestionTelas;
    private GestionInsumos gestionInsumos;
    private GestionComprobantes gestionComprobantes;

    public GestionPedidos(GestionTelas gestionTelas, GestionInsumos gestionInsumos, GestionComprobantes gestionComprobantes) {
        this.pedidos = new Pedido[100];
        this.totalPedidos = 0;
        this.correlativo = 1;
        this.gestionTelas = gestionTelas;
        this.gestionInsumos = gestionInsumos;
        this.gestionComprobantes = gestionComprobantes;
    }

    public Pedido buscarPorNumero(int numero) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getNumero() == numero) return pedidos[i];
        }
        return null;
    }

    public String registrar(Pedido p, LocalDate hoy) {
        String error = validar(p, hoy);
        if (error != null) return error;
        
        p.setNumero(correlativo);
        p.setFechaRegistro(hoy);
        correlativo++;
        
        if (totalPedidos < pedidos.length) {
            pedidos[totalPedidos] = p;
            totalPedidos++;
            return null; 
        }
        return "Error: Capacidad llena.";
    }

    public String validar(Pedido p, LocalDate hoy) {
        StringBuilder errores = new StringBuilder();
        
        // 1. Mínimo de 50 prendas
        if (p.getTotalPrendas() < PRENDAS_MINIMAS) {
            errores.append("- El pedido debe tener un mínimo de ").append(PRENDAS_MINIMAS).append(" prendas.\n");
        }
        
        // 2. 7 días hábiles
        if (contarDiasHabiles(hoy, p.getFechaEntrega()) < DIAS_MINIMOS_ENTREGA) {
            errores.append("- Se requieren al menos ").append(DIAS_MINIMOS_ENTREGA).append(" días hábiles de anticipación.\n");
        }
        
        // 3. Capacidad de producción
        int prendasEnFecha = prendasComprometidas(p.getFechaEntrega(), p);
        if (prendasEnFecha + p.getTotalPrendas() > CAPACIDAD_PRENDAS_POR_DIA * 30) { 
            errores.append("- La capacidad de producción está al límite para esa fecha.\n");
        }

        // 4. Stock de Telas con merma
        for (int i = 0; i < p.getTotalItems(); i++) {
            ItemPedido item = p.getItems()[i];
            if (item instanceof DetallePrenda) {
                Tela tela = ((DetallePrenda) item).getTela();
                if (tela != null) {
                    double metrosNecesarios = p.getMetrosConMerma(tela);
                    double metrosOcupados = metrosComprometidos(tela, p);
                    if (tela.getStock() < (metrosNecesarios + metrosOcupados)) {
                        errores.append("- Stock insuficiente de tela: ").append(tela.getColor()).append("\n");
                    }
                }
            }
        }

        if (errores.length() > 0) return errores.toString();
        return null; 
    }

    public double metrosComprometidos(Tela t, Pedido excluir) {
        double total = 0;
        for (int i = 0; i < totalPedidos; i++) {
            Pedido p = pedidos[i];
            if (p != excluir && !p.yaFueCortado() && !p.estaFinalizado()) {
                total += p.getMetrosConMerma(t);
            }
        }
        return total;
    }

    public double insumoComprometido(Insumo in, Pedido excluir) {
        double total = 0;
        for (int i = 0; i < totalPedidos; i++) {
            Pedido p = pedidos[i];
            if (p != excluir && !p.yaFueCortado() && !p.estaFinalizado()) {
                total += p.getCantidadInsumo(in);
            }
        }
        return total;
    }

    public int prendasComprometidas(LocalDate hasta, Pedido excluir) {
        int total = 0;
        for (int i = 0; i < totalPedidos; i++) {
            Pedido p = pedidos[i];
            if (p != excluir && !p.estaFinalizado() && !p.getFechaEntrega().isAfter(hasta)) {
                total += p.getTotalPrendas();
            }
        }
        return total;
    }

    public static int contarDiasHabiles(LocalDate desde, LocalDate hasta) {
        int dias = 0;
        LocalDate fecha = desde.plusDays(1);
        while (!fecha.isAfter(hasta)) {
            if (fecha.getDayOfWeek() != DayOfWeek.SUNDAY) dias++;
            fecha = fecha.plusDays(1);
        }
        return dias;
    }

    public String crearDetallePrenda(Pedido p, ModeloPrenda modelo, String color, String talla, int cantidad) {
        if (!p.getEstado().equals(Pedido.REGISTRADO)) return "Solo en estado Registrado.";
        
        Tela tela = gestionTelas.buscarPorTipoYColor(modelo.getTipoTela(), color);
        if (tela == null) return "No hay tela del tipo " + modelo.getTipoTela() + " en color " + color;
        
        p.agregarItem(new DetallePrenda(modelo, tela, talla, cantidad));
        return null;
    }

    public String crearDetalleServicio(Pedido p, ServicioAcabado servicio, int cantidadPrendas) {
        if (!p.getEstado().equals(Pedido.REGISTRADO)) return "Solo en estado Registrado.";
        p.agregarItem(new DetalleServicio(servicio, cantidadPrendas));
        return null;
    }

    public String crearDetallePaquete(Pedido p, Paquete paquete, String color, String talla, int cantidad) {
        if (!p.getEstado().equals(Pedido.REGISTRADO)) return "Solo en estado Registrado.";
        
        Tela[] telasPaquete = new Tela[paquete.getTotalModelos()];
        for (int i = 0; i < paquete.getTotalModelos(); i++) {
            telasPaquete[i] = gestionTelas.buscarPorTipoYColor(paquete.getModelos()[i].getTipoTela(), color);
            if (telasPaquete[i] == null) {
                return "No hay tela para el modelo " + paquete.getModelos()[i].getNombre() + " en color " + color;
            }
        }
        
        p.agregarItem(new DetallePaquete(paquete, talla, color, telasPaquete, cantidad));
        return null;
    }

    public String confirmar(Pedido p, double monto, Empleado usuario, LocalDate fecha) {
        if (!p.getEstado().equals(Pedido.REGISTRADO)) return "El pedido debe estar Registrado.";
        
        double requerido = p.calcularAdelantoRequerido();
        if (monto < requerido) return "El monto es menor al 50% requerido.";
        
        p.setAdelanto(monto);
        p.setSituacionAdelanto("Pagado");
        p.cambiarEstado(Pedido.CONFIRMADO, usuario.getNombreCompleto(), "Adelanto del 50% recibido", fecha);
        return null;
    }

    public String iniciarCorte(Pedido p, JefeProduccion jefe, LocalDate fecha) {
        if (!p.getEstado().equals(Pedido.CONFIRMADO)) return "Debe estar Confirmado.";
        
        for (int i = 0; i < p.getTotalItems(); i++) {
            if (p.getItems()[i] instanceof DetallePrenda) {
                Tela t = ((DetallePrenda) p.getItems()[i]).getTela();
                if (t != null) {
                    t.descontar(p.getMetrosConMerma(t)); // Usa el método de MateriaPrima
                }
            }
        }
        
        p.setJefeProduccion(jefe);
        p.cambiarEstado(Pedido.EN_CORTE, jefe.getNombreCompleto(), "Corte iniciado", fecha);
        return null;
    }

    public String registrarAvance(Pedido p, Empleado usuario, LocalDate fecha) {
        if (p.getEstado().equals(Pedido.EN_CORTE)) {
            p.cambiarEstado(Pedido.EN_CONFECCION, usuario.getNombreCompleto(), "Paso a confección", fecha);
            return null;
        }
        if (p.getEstado().equals(Pedido.EN_CONFECCION)) {
            if (p.requiereAcabado()) {
                p.cambiarEstado(Pedido.EN_ACABADO, usuario.getNombreCompleto(), "Paso a acabado", fecha);
            } else {
                p.cambiarEstado(Pedido.LISTO_DESPACHO, usuario.getNombreCompleto(), "Listo para despacho", fecha);
            }
            return null;
        }
        return "No se puede avanzar en este estado.";
    }

    public boolean puedeControlCalidad(Pedido p) {
        return p.getEstado().equals(Pedido.EN_ACABADO) || p.getEstado().equals(Pedido.EN_CONFECCION);
    }

    public String registrarControlCalidad(Pedido p, int[] defectuosos, Empleado usuario, LocalDate fecha) {
        if (!puedeControlCalidad(p)) return "No está listo para control.";
        
        p.registrarDefectuosos(defectuosos);
        if (p.getTotalDefectuosos() > 0) {
            p.cambiarEstado(Pedido.EN_CONFECCION, usuario.getNombreCompleto(), "Defectos encontrados", fecha);
            return "Hay defectos. Vuelve a confección.";
        } else {
            p.cambiarEstado(Pedido.LISTO_DESPACHO, usuario.getNombreCompleto(), "Aprobado", fecha);
            return null;
        }
    }

    public String despachar(Pedido p, String tipoComprobante, String ruc, String razonSocial, Empleado usuario, LocalDate fecha) {
        if (!p.getEstado().equals(Pedido.LISTO_DESPACHO)) return "Debe estar Listo para Despacho.";
        
        Comprobante c = null;
        if (tipoComprobante.equalsIgnoreCase("Boleta")) {
            c = gestionComprobantes.emitirBoleta(p, fecha);
        } else if (tipoComprobante.equalsIgnoreCase("Factura")) {
            c = gestionComprobantes.emitirFactura(p, fecha, ruc, razonSocial);
        } else {
            return "Tipo de comprobante no válido (Boleta o Factura).";
        }
        
        p.setComprobante(c);
        p.setFechaDespacho(fecha);
        p.cambiarEstado(Pedido.ENTREGADO, usuario.getNombreCompleto(), "Entregado", fecha);
        return null;
    }

    public String cancelar(Pedido p, String motivo, Empleado usuario, LocalDate fecha) {
        if (p.estaFinalizado()) return "Ya está finalizado.";
        String devolucion = p.yaFueCortado() ? "Adelanto retenido." : "Adelanto devuelto.";
        p.cambiarEstado(Pedido.CANCELADO, usuario.getNombreCompleto(), motivo + " - " + devolucion, fecha);
        return null;
    }

    public Pedido[] listarPorEstado(String estado) {
        Pedido[] res = new Pedido[totalPedidos];
        int c = 0;
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getEstado().equals(estado)) res[c++] = pedidos[i];
        }
        Pedido[] finales = new Pedido[c];
        System.arraycopy(res, 0, finales, 0, c);
        return finales;
    }

    public boolean tienePedidosActivos(Cliente cliente) {
        for (int i = 0; i < totalPedidos; i++) {
            if (pedidos[i].getCliente() == cliente && !pedidos[i].estaFinalizado()) return true;
        }
        return false;
    }

    public boolean usaModelo(ModeloPrenda modelo) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalItems(); j++) {
                if (pedidos[i].getItems()[j] instanceof DetallePrenda) {
                    if (((DetallePrenda) pedidos[i].getItems()[j]).getModelo() == modelo) return true;
                }
            }
        }
        return false;
    }

    public boolean usaTela(Tela tela) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalItems(); j++) {
                if (pedidos[i].getItems()[j] instanceof DetallePrenda) {
                    if (((DetallePrenda) pedidos[i].getItems()[j]).getTela() == tela) return true;
                }
            }
        }
        return false;
    }

    public boolean usaServicio(ServicioAcabado servicio) {
        for (int i = 0; i < totalPedidos; i++) {
            for (int j = 0; j < pedidos[i].getTotalItems(); j++) {
                if (pedidos[i].getItems()[j] instanceof DetalleServicio) {
                    if (((DetalleServicio) pedidos[i].getItems()[j]).getServicio() == servicio) return true;
                }
            }
        }
        return false;
    }

    public Pedido[] getPedidos() {
        Pedido[] copia = new Pedido[totalPedidos];
        System.arraycopy(pedidos, 0, copia, 0, totalPedidos);
        return copia;
    }
    
    public int getTotalPedidos() { return totalPedidos; }
}
