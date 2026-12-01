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

| Parte | Integrante | Clases | Qué muestra en la expo |
| --- | --- | --- | --- |
| 1 | Leonardo | `Persona`, `Empleado`, `Administrador`, `EjecutivoVentas`, `JefeProduccion`, `Cliente` y sus 3 tipos, `GestionEmpleados`, `GestionClientes`, `Comprobante`, `Boleta`, `Factura`, `GestionComprobantes`, `GestionReportes` | Login con los 3 roles y su menú (RF09), empleados (RF01), clientes con descuento, búsqueda y orden (RF03); al cierre, boleta o factura de un pedido entregado y los reportes (RF07, RF10) |
| 2 | Sebas | `MateriaPrima`, `Tela`, `Insumo`, `ModeloPrenda`, `Polo`, `Jean`, `Casaca`, `InsumoRequerido`, `ServicioAcabado`, `Paquete`, `GestionTelas`, `GestionInsumos`, `GestionModelos`, `GestionServicios`, `GestionPaquetes` | Telas e insumos con aviso de bajo mínimo (RF04), modelos con costo distinto para Polo, Jean y Casaca (RF02), paquetes y consulta de stock |
| 3 | Compañero 3 | `ItemPedido`, `DetallePrenda`, `DetalleServicio`, `DetallePaquete`, `HistorialEstado`, `Pedido`, `GestionPedidos` | Pedido nuevo con prendas, servicio y paquete (RF05), adelanto del 50% (RF06), etapas de producción y control de calidad (RF08), tablero (RF10) y despacho (RF07) |

Cada uno toca solo sus archivos, así no hay conflictos al hacer Push.

### Orden para subir

1. **Parte 1 primero:** sin `Empleado` y `GestionEmpleados` el login no deja entrar y nadie puede probar sus ventanas.
2. Parte 2: sin modelos ni telas no se pueden crear pedidos.
3. Parte 3 al final, probando el flujo completo.

## Guion de la exposición

1. **Leonardo:** entra como `admin`, luego como `cmendoza` y `rhuaman`, y muestra que cada rol ve un menú distinto. Registra un empleado y un cliente mayorista, y usa Buscar y Ordenar A-Z.
2. **Sebas:** registra una tela con poco stock y muestra el aviso. Crea un modelo y compara el costo de Polo, Jean y Casaca. Arma un paquete y abre Stock de telas.
3. **Compañero 3:** entra como `cmendoza`, crea un pedido para el cliente de Leonardo con el modelo de Sebas y confirma el adelanto. Luego entra como `rhuaman`, avanza las etapas y el control de calidad, muestra el tablero y despacha.
4. **Leonardo (cierre):** muestra la boleta o factura del pedido despachado y los reportes gerenciales.

**Antes de la expo:** en una sola laptop, Pull, Clean and Build (Shift + F11) y un ensayo completo. Cada uno debe poder explicar en el código su clase padre, una clase hija y los métodos registrar y buscar de su gestión.

## Cómo trabajar con Git en NetBeans

1. **Antes de empezar:** clic en el proyecto → **Team → Remote → Pull from Upstream**.
2. **Al terminar una clase:** **Team → Commit**. Escribe qué hiciste (por ejemplo: "Clase Tela con atributos y métodos"). En **Author** pon tu nombre y el correo de tu cuenta de GitHub: así GitHub te cuenta como contribuidor.
3. **Subir:** **Team → Remote → Push to Upstream**.
4. Hagan commits pequeños, uno por clase. Si dos personas cambian el mismo archivo a la vez, hay conflictos.

## Si te trabas

La versión completa está en la rama **`solucion`** del repositorio. En GitHub, cambia de `main` a `solucion` en el selector de ramas y abre la clase. Léela, entiéndela y escríbela tú: en la sustentación les van a preguntar por su código.
