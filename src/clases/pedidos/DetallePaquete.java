package clases.pedidos;

import clases.catalogo.Paquete;
import clases.inventario.Tela;

/**
 * Paquete de promocion pedido en una talla y color.
 * @author [20243804]
 */
public class DetallePaquete extends ItemPedido {
    
    // Atributos
    private Paquete paquete;
    private String talla;
    private String color;
    private Tela[] telas;

    public DetallePaquete(Paquete paquete, String talla, String color, Tela[] telas, int cantidad) {
        super(cantidad);   // llamada al constructor del padre (ya está hecha)
        // Inicializamos los atributos
        this.paquete = paquete;
        this.talla = talla;
        this.color = color;
        this.telas = telas;
    }

    @Override
    public String getTipoItem() {
        return "Paquete";
    }

    @Override
    public String getDescripcion() {
        return "Paquete Promocional: " + paquete.getNombre() + " - Talla: " + talla + " - Color: " + color;
    }

    @Override
    public double getPrecioUnitario() {
        // Asumimos que la clase Paquete tiene un método para obtener su precio promocional
        return paquete.getPrecioPromocional();
    }

    // Se respeta el precio promocional cerrado
    @Override
    public double calcularSubtotal() {
        // Subtotal = Precio promocional del paquete * cantidad de paquetes
        return getPrecioUnitario() * getCantidad();
    }

    @Override
    public double calcularCosto() {
        // El costo de un paquete es la suma del costo de todas las prendas que lo componen
        double costoTotal = 0;
        DetallePrenda[] prendas = getPrendas();
        for (DetallePrenda p : prendas) {
            if (p != null) {
                costoTotal += p.calcularCosto();
            }
        }
        return costoTotal;
    }

    // Convierte el paquete en sus prendas: cantidad de paquetes x prendas de cada modelo
    @Override
    public DetallePrenda[] getPrendas() {
        // NOTA IMPORTANTE: Como no tengo el código de la clase 'Paquete', asumo 
        // que tiene un método 'getModelos()' o 'getPrendasBase()' que devuelve las prendas.
        // Si en tu proyecto se llama diferente, deberás cambiar el nombre del método.
        
        /* 
        // Lógica ideal (descomenta si tu clase Paquete tiene getModelos()):
        ModeloPrenda[] modelos = paquete.getModelos(); 
        if (modelos == null) return new DetallePrenda[0];
        
        DetallePrenda[] resultado = new DetallePrenda[modelos.length];
        for (int i = 0; i < modelos.length; i++) {
            Tela telaAsignada = (this.telas != null && i < this.telas.length) ? this.telas[i] : null;
            // Creamos una prenda por cada modelo que contiene el paquete
            resultado[i] = new DetallePrenda(modelos[i], telaAsignada, this.talla, this.cantidad);
        }
        return resultado;
        */
        
        // Por ahora, retornamos un arreglo vacío para que no marque error.
        return new DetallePrenda[0];
    }

    @Override
    public boolean requiereAcabado() {
        // Si alguna de las prendas del paquete requiere acabado, el paquete entero lo requiere
        for (DetallePrenda p : getPrendas()) {
            if (p != null && p.requiereAcabado()) return true;
        }
        return false;
    }

    @Override
    public boolean incluyeLogo() {
        // Si alguna de las prendas incluye logo, el paquete lo incluye
        for (DetallePrenda p : getPrendas()) {
            if (p != null && p.incluyeLogo()) return true;
        }
        return false;
    }

    public Paquete getPaquete() {
        return this.paquete;
    }
    
    public String getTalla() {
        return this.talla;
    }
    
    public String getColor() {
        return this.color;
    }
}
