package clases.pedidos;

import clases.inventario.Tela;
import clases.prendas.ModeloPrenda;

/**
 * Línea de pedido por el modelo, color (tela) y talla.
 * @author [20243804]
 */
public class DetallePrenda extends ItemPedido {
    
    // Atributos de la clase
    private ModeloPrenda modelo;
    private Tela tela;
    private String talla;

    public DetallePrenda(ModeloPrenda modelo, Tela tela, String talla, int cantidad) {
        super(cantidad);   // llamada al constructor del padre (ya está hecha)
        // Inicializamos los atributos
        this.modelo = modelo;
        this.tela = tela;
        this.talla = talla;
    }

    @Override
    public String getTipoItem() {
        return "Prenda"; // Definimos el tipo según la lógica
    }

    @Override
    public String getDescripcion() {
        // Asumiendo que ModeloPrenda tiene un método getNombre()
        return "Prenda: " + modelo.getNombre() + " - Talla: " + talla + " - Color: " + getColor();
    }

    @Override
    public double getPrecioUnitario() {
        // El precio unitario es el costo calculado más el margen (si lo hubiera). 
        // Por ahora usamos el costo del modelo.
        return modelo.getPrecioVenta(); 
    }

    @Override
    public double calcularSubtotal() {
        // Subtotal = Precio unitario multiplicado por la cantidad
        return getPrecioUnitario() * getCantidad();
    }

    // Usa el método polimórfico del modelo (Polo, Jean o Casaca)
    @Override
    public double calcularCosto() {
        // Aquí ocurre la magia: el modelo sabe cuánto cuesta fabricarse
        return modelo.calcularCostoProduccion(talla, tela.getCostoMetro()) * getCantidad(); 
    }

    @Override
    public DetallePrenda[] getPrendas() {
        // Como esta clase ya ES una prenda, devolvemos un arreglo con ella misma
        return new DetallePrenda[]{this};
    }

    @Override
    public boolean requiereAcabado() {
        // Se lo preguntamos al modelo específico
        return false;
    }

    @Override
    public boolean incluyeLogo() {
        // Se lo preguntamos al modelo específico
        return false;
    }

    public ModeloPrenda getModelo() {
        return this.modelo;
    }
    
    public Tela getTela() {
        return this.tela;
    }
    
    public String getTalla() {
        return this.talla;
    }
    
    public String getColor() {
        // Asumiendo que la clase Tela tiene un método para obtener su color
        return this.tela.getColor(); 
    }
}
