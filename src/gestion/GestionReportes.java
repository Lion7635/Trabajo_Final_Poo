package gestion;

import clases.empleados.EjecutivoVentas;
import clases.empleados.Empleado;
import clases.empleados.JefeProduccion;
import clases.inventario.MateriaPrima;
import clases.pedidos.DetallePrenda;
import clases.pedidos.ItemPedido;
import clases.pedidos.Pedido;
import clases.prendas.ModeloPrenda;
import java.time.LocalDate;

/**
 * RF08 - Reportes gerenciales. Todo se calcula recorriendo los arreglos de objetos.
 * Cada método devuelve las filas todas listas para mostrarse en un JTable.
 */
public class GestionReportes {
    // TODO: Atributos. Escríbelos en Java según el diagrama de clases (docs/DiagramaClases_SistemaTextil.vsdx):
    //   - gestionPedidos : GestionPedidos
    //   - gestionTelas : GestionTelas
    //   - gestionInsumos : GestionInsumos
    //   - gestionEmpleados : GestionEmpleados

    public GestionReportes(GestionPedidos gestionPedidos, GestionTelas gestionTelas,
            GestionInsumos gestionInsumos, GestionEmpleados gestionEmpleados) {
        // TODO: inicializar los atributos
    }

    private boolean enRango(LocalDate fecha, LocalDate desde, LocalDate hasta) {
        // TODO: implementar
        return false;
    }

    // Recorta una matriz al número de filas usadas
    private Object[][] recortar(Object[][] filas, int total) {
        // TODO: implementar
        return new Object[0][];
    }

    // 1) Producción por modelo, talla y color (pedidos registrados en el rango, sin cancelados)
    //    Columnas: Modelo, Tipo, Color, Talla, Prendas
    public Object[][] produccionPorModelo(LocalDate desde, LocalDate hasta) {
        // TODO: implementar
        return new Object[0][];
    }

    // 2a) Consumo de tela, merma y defectuosas por pedido (pedidos ya cortados)
    //     Columnas: Pedido, Cliente, Estado, Prendas, Metros netos, Merma, Total consumido, Defectuosas, % Defectuosas
    public Object[][] consumoPorPedido() {
        // TODO: implementar
        return new Object[0][];
    }

    // 2b) Telas e insumos por debajo del stock mínimo.
    //     Se juntan en un arreglo de la clase padre MateriaPrima y se recorren con polimorfismo.
    //     Columnas: Clase, Código, Descripción, Stock, Mínimo, Faltante, Unidad
    public Object[][] stockBajoMinimo() {
        // TODO: implementar
        return new Object[0][];
    }

    // 3a) Pedidos vendidos por ejecutivo. Columnas: Ejecutivo, Vendidos, Cancelados, Monto vendido (con IGV)
    public Object[][] ventasPorEjecutivo() {
        // TODO: implementar
        return new Object[0][];
    }

    // 3b) Pedidos entregados a tiempo por jefe de producción.
    //     Columnas: Jefe, A cargo, Entregados, A tiempo, Con retraso, % a tiempo
    public Object[][] entregasPorJefe() {
        // TODO: implementar
        return new Object[0][];
    }

    // 4) Ingresos y margen de pedidos entregados en el rango (fecha de despacho), sin IGV.
    //    El descuento del cliente se reparte entre las prendas sueltas en proporción a su importe.
    //    Columnas: Concepto, Cantidad, Ingreso, Costo, Margen, % Margen
    public Object[][] ingresosYMargen(LocalDate desde, LocalDate hasta) {
        // TODO: implementar
        return new Object[0][];
    }

    // Suma una columna numérica de un reporte (para la fila de totales)
    public static double sumarColumna(Object[][] filas, int columna) {
        // TODO: implementar
        return 0;
    }

    private static double redondear(double v) {
        // TODO: implementar
        return 0;
    }

    public static String[] tallas() {
        // TODO: implementar
        return new String[0];
    }
}
