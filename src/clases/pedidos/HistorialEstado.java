package clases.pedidos;

import java.time.LocalDateTime;

/**
 * Registro del cambio en el estado del pedido (RF06).
 */
public class HistorialEstado {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - fechaHora : LocalDateTime
    //   - estadoAnterior : String
    //   - estadoNuevo : String
    //   - usuario : String
    //   - observacion : String

    public HistorialEstado(LocalDateTime fechaHora, String estadoAnterior, String estadoNuevo,
            String usuario, String observacion) {
        // TODO: inicializar los atributos
    }

    public LocalDateTime getFechaHora() {
        // TODO: implementar
        return null;
    }
    public String getEstadoAnterior() {
        // TODO: implementar
        return "";
    }
    public String getEstadoNuevo() {
        // TODO: implementar
        return "";
    }
    public String getUsuario() {
        // TODO: implementar
        return "";
    }
    public String getObservacion() {
        // TODO: implementar
        return "";
    }
}
