# Manual Técnico - Sistema de Inventario / Tienda de Ropa

## 1. Introducción
Este documento detalla la estructura interna, clases y controladores del sistema de inventario y ventas.

## 2. Estructura del Proyecto
- **clase**
  - `Producto.java` → Clase que almacena atributos del producto (código, nombre, categoría, precio, stock).
  - `Inventario_Venta.java` → Maneja inventario y operaciones: agregar, eliminar, buscar productos y registrar ventas.
- **controlador**
  - `Controlador_Inventario_Venta.java` → Controla la interacción entre las vistas y el inventario.
- **vista**
  - `Menu_Principal.java` → Ventana principal con acceso a todas las funcionalidades.
  - `Agregar_Producto.java`, `Eliminar_Producto.java`, `Buscar_Producto.java`, `Registrar_Venta.java`, `Generar_Reporte.java` → Interfaces gráficas para cada operación.


## 3. Diagrama de Clases 

## 4. Funcionalidades Técnicas

### 4.1 Agregar Producto
- Valida que el precio > 0 y stock >= 0.
- Verifica que el código no exista.
- Agrega al array `inventario[]`.

### 4.2 Buscar Producto
- Puede buscar por código, nombre o categoría.
- Devuelve información completa o mensaje "Producto no encontrado".

### 4.3 Eliminar Producto
- Busca producto por código.
- Desplaza los elementos del array y reduce `contador`.

### 4.4 Registrar Venta
- Verifica existencia y stock.
- Reduce stock en `Inventario_Venta`.
- Calcula total de la venta.
- Guarda registro en `ventas.txt` con formato CSV: `codigo,cantidad,fecha,total`.
- Ejemplo de registro: `P001,3,2026-03-13T18:32:15.123,150.0`.

### 4.5 Generar Reportes HTML
- Crea archivos HTML con tablas estilizadas:
  - `Reporte de Stock`: muestra todos los productos con stock.
  - `Reporte de Ventas`: muestra historial de ventas con fecha y total.
- Los archivos se nombran automáticamente con timestamp.
- Se abre automáticamente en el navegador.

## 5. Requerimientos Técnicos
- Java JDK 17+
- Permisos de escritura en carpeta del proyecto
- Navegador web para visualizar reportes HTML

## 6. Consideraciones de Desarrollo
- Manejo de excepciones para archivos (`IOException`).
- Validación de entrada de usuario en interfaces.
- Separación MVC: clases (modelo), controlador y vistas (GUI Swing).
- Estilo HTML básico aplicado para generar tablas legibles en los reportes.