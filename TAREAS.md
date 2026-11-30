# Sistema Textil Gamarra – Tareas del equipo

## Qué ya está hecho

- Las 15 ventanas (`src/gui`), con su diseño en la pestaña **Design** y su lógica.
- Las imágenes (`src/imagenes`), `Validador` y `EscritorioPersonalizado` (`src/utilitario`).
- `SistemaTextil` (`src/gestion`): crea una sola instancia de cada gestión y carga los pedidos de ejemplo.
- El diagrama de clases: `docs/DiagramaClases_SistemaTextil.vsdx`.

## Qué hay que escribir

Las 28 clases de `src/clases` (las 3 interfaces ya están completas) y las 10 clases `Gestion…` de `src/gestion`. Cada método ya tiene su firma y un `// TODO: implementar`. Cada clase tiene sus atributos en notación UML dentro de un comentario `// TODO: Atributos`.

Por cada clase:

1. Escribe los atributos en Java (`- codigo : String` → `private String codigo;`).
2. Completa el constructor.
3. Reemplaza cada `// TODO` con el código y borra el `return` provisional.
4. Ejecuta el programa (F6) y prueba la ventana que usa esa clase.

## Orden recomendado

| Paso | Clases | Qué se puede probar al terminar |
| --- | --- | --- |
| 1 | `Persona`, `Empleado`, `Administrador`, `EjecutivoVentas`, `JefeProduccion`, `GestionEmpleados` | Iniciar sesión (`admin` / `admin123`) y la ventana Empleados |
| 2 | `Cliente` y sus 3 tipos, `GestionClientes` | Ventana Clientes |
| 3 | `MateriaPrima`, `Tela`, `Insumo`, `GestionTelas`, `GestionInsumos` | Telas, Insumos y Stock de telas |
| 4 | `ServicioAcabado`, `ModeloPrenda`, `Polo`, `Jean`, `Casaca`, `InsumoRequerido`, `Paquete` y sus gestiones | Modelos, Servicios y Paquetes |
| 5 | `ItemPedido` y sus 3 detalles, `HistorialEstado`, `Pedido`, `GestionPedidos` | Nuevo pedido, Producción y Tablero |
| 6 | `Comprobante`, `Boleta`, `Factura`, `GestionComprobantes`, `GestionReportes` | Despacho, comprobantes y Reportes |

## Reparto

| Integrante | Pasos |
| --- | --- |
| 1 | 1 y 2 (personas y clientes) |
| 2 | 3 y 4 (productos e inventario) |
| 3 | 5 y 6 (pedidos y cobro) |

El paso 5 usa clases de los pasos 1 a 4. Si llegas antes, escribe primero los atributos y constructores y pide a tu compañero que suba su parte.

## Cómo trabajar con Git en NetBeans

1. **Antes de empezar:** clic en el proyecto → **Team → Remote → Pull from Upstream**.
2. **Al terminar una clase:** **Team → Commit**. Escribe qué hiciste (por ejemplo: "Clase Tela con atributos y métodos"). En **Author** pon tu nombre y el correo de tu cuenta de GitHub: así GitHub te cuenta como contribuidor.
3. **Subir:** **Team → Remote → Push to Upstream**.
4. Hagan commits pequeños, uno por clase. Si dos personas cambian el mismo archivo a la vez, hay conflictos.

## Si te trabas

La versión completa está en la rama **`solucion`** del repositorio. En GitHub, cambia de `main` a `solucion` en el selector de ramas y abre la clase. Léela, entiéndela y escríbela tú: en la sustentación les van a preguntar por su código.
