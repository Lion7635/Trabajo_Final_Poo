package clases.pedidos;

import java.time.LocalDateTime;

/**
 * Registro del cambio en el estado del pedido (RF06).
 * @author [20243804]
 */
public class HistorialEstado {
    
    // Atributos definidos en Java
    private LocalDateTime fechaHora;
    private String estadoAnterior;
    private String estadoNuevo;
    private String usuario;
    private String observacion;

    public HistorialEstado(LocalDateTime fechaHora, String estadoAnterior, String estadoNuevo,
            String usuario, String observacion) {
        // Inicialización de atributos
        this.fechaHora = fechaHora;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.usuario = usuario;
        this.observacion = observacion;
    }

    public LocalDateTime getFechaHora() {
        return this.fechaHora;
    }
    
    public String getEstadoAnterior() {
        return this.estadoAnterior;
    }
    
    public String getEstadoNuevo() {
        return this.estadoNuevo;
    }
    
    public String getUsuario() {
        return this.usuario;
    }
    
    public String getObservacion() {
        return this.observacion;
    }
}
