package clases.comprobantes;

import clases.clientes.Cliente;
import clases.pedidos.Pedido;
import java.time.LocalDate;

public class Boleta extends Comprobante {

    public Boleta(String numero, LocalDate fecha, Pedido pedido) {
        super(numero, fecha, pedido);   // llamada al constructor del padre (ya está hecha)
        // TODO: inicializar los atributos
    }

    @Override
    public String getTipo() {
        // TODO: implementar
        return "";
    }

    @Override
    protected String getDatosCliente() {
        // TODO: implementar
        return "";
    }
}
