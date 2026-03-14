# Manual de Usuario - Sistema de Inventario / Tienda de Ropa
**Creado Por:** Eldrick Aldair Hernández Bautista
**Carnet: ** 202403488

## 1. Introducción
Este sistema permite la gestión de productos en una tienda de ropa, incluyendo el registro de ventas, control de stock y generación de reportes. Está diseñado para ser intuitivo y facilitar el manejo diario del inventario.

## 2. Requisitos
- Sistema operativo: Windows / Linux / macOS
- Java JDK 17 o superior
- Permisos de lectura y escritura en la carpeta de trabajo (para guardar archivos de ventas y reportes)

## 3. Inicio de la Aplicación
1. Ejecutar el archivo `Menu_Principal.java`.
2. Aparecerá la ventana principal con las opciones disponibles.

## 4. Funcionalidades

### 4.1 Agregar Producto
1. Hacer clic en **Agregar Producto**.
2. Completar los campos:
   - Código del producto
   - Nombre
   - Categoría
   - Precio
   - Stock
3. Hacer clic en **Agregar**.
4. Mensaje de confirmación aparecerá indicando si se agregó correctamente o si hubo algún error (precio/stock negativo o código duplicado).

### 4.2 Eliminar Producto
1. Hacer clic en **Eliminar Producto**.
2. Ingresar el código del producto a eliminar.
3. Hacer clic en **Eliminar**.
4. Mensaje de confirmación mostrará si se eliminó correctamente o si el producto no existe.

### 4.3 Buscar Producto
1. Hacer clic en **Buscar Producto**.
2. Ingresar un criterio de búsqueda (código, nombre o categoría).
3. Se mostrará la información del producto encontrado o un mensaje indicando que no se encontró.

### 4.4 Registrar Venta
1. Hacer clic en **Registrar Venta**.
2. Ingresar:
   - Código del producto
   - Cantidad vendida
3. Hacer clic en **Registrar**.
4. El sistema validará existencia y stock, actualizará inventario y guardará la venta en `ventas.txt`.
5. La información de la venta se mostrará en pantalla:
   - Producto
   - Cantidad
   - Precio unitario
   - Total
   - Fecha y hora de la transacción

### 4.5 Generar Reportes
1. Hacer clic en **Generar Reporte**.
2. Opciones:
   - **Reporte de Stock**: genera un archivo HTML con todos los productos y sus cantidades disponibles.
   - **Reporte de Ventas**: genera un archivo HTML con el historial de ventas, incluyendo fecha y hora.
3. Los reportes se nombran automáticamente con el formato `DD_MM_YYYY_HH_mm_ss_Stock.html` o `DD_MM_YYYY_HH_mm_ss_Venta.html`.
4. Los reportes se abrirán automáticamente en el navegador.

## 5. Cerrar Aplicación
- Hacer clic en **Salir** para cerrar el sistema.

## 6. Acerca del Sistema
- Mostrar información del estudiante y proyecto haciendo clic en **Acerca**.

