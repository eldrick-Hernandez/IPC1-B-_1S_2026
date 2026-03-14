package clase;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.format.DateTimeFormatter;
/**
 *
 * @author Eldrick
 */
public class Inventario_Venta {

     private Producto[] inventario;
    private int contador;

    public Inventario_Venta() {
        inventario = new Producto[100]; // capacidad
        contador = 0;
    }
        
    
    public String agregarProducto(String codigo, String nombre, String categoria, double precio, int stock) {

        if (precio <= 0 || stock < 0) {
            return "Error: Precio y stock deben ser positivos";
        }

        // verificar que el código no exista
        for (int i = 0; i < contador; i++) {
            if (inventario[i].getCodigo().equalsIgnoreCase(codigo)) {
                return "Error: el código ya existe";
            }
        }

        if (contador < inventario.length) {
            inventario[contador] = new Producto(codigo, nombre, categoria, precio, stock);
            contador++;
            return "Producto agregado correctamente";
        }

        return "Inventario lleno";
    }

    /*public Producto buscarProducto(String codigo) {

        for (int i = 0; i < contador; i++) {
            if (inventario[i].getCodigo().equalsIgnoreCase(codigo)) {
                return inventario[i];
            }
        }

        return null;
    }*/
    
    
    public String buscarProducto(String criterio) {

    String resultado = "";

    for (int i = 0; i < contador; i++) {

        if (inventario[i].getCodigo().equalsIgnoreCase(criterio) ||
            inventario[i].getNombre().equalsIgnoreCase(criterio) ||
            inventario[i].getCategoria().equalsIgnoreCase(criterio)) {

            resultado += "Codigo: " + inventario[i].getCodigo() +
                         "\nNombre: " + inventario[i].getNombre() +
                         "\nCategoria: " + inventario[i].getCategoria() +
                         "\nPrecio: " + inventario[i].getPrecio() +
                         "\nStock: " + inventario[i].getStock() +
                         "\n\n";
        }
    }

    if (resultado.equals("")) {
        resultado = "Producto no encontrado";
    }

    return resultado;
}

    public String eliminarProducto(String codigo) {

        for (int i = 0; i < contador; i++) {

            if (inventario[i].getCodigo().equalsIgnoreCase(codigo)) {

                for (int j = i; j < contador - 1; j++) {
                    inventario[j] = inventario[j + 1];
                }

                contador--;
                return "Producto eliminado";
            }
        }

        return "Producto no encontrado";
    }
    
    public String registrarVenta(String codigo, int cantidad) {

            for (int i = 0; i < contador; i++) {

            if (inventario[i].getCodigo().equalsIgnoreCase(codigo)) {

                if (inventario[i].getStock() < cantidad) {
                    return "Error: stock insuficiente";
                }

                inventario[i].setStock(inventario[i].getStock() - cantidad);

                double total = inventario[i].getPrecio() * cantidad;

                // GUARDAR EN ARCHIVO
                try {

                    FileWriter archivo = new FileWriter("ventas.txt", true);

                    LocalDateTime fecha = LocalDateTime.now();

                    archivo.write(
                        inventario[i].getCodigo() + "," +
                        cantidad + "," +
                        fecha + "," +
                        total + "\n"
                    );

                    archivo.close();

                } catch (IOException e) {
                    return "Error guardando venta";
                }

                LocalDateTime fecha = LocalDateTime.now();

                    return "Producto: " + inventario[i].getNombre() +
                           "\nCantidad: " + cantidad +
                           "\nPrecio unitario: " + inventario[i].getPrecio() +
                           "\nTotal: " + total +
                           "\nFecha y hora: " + fecha;
            }
        }

        return "Producto no encontrado";
    }
    
    ///Generador de reportes
        public String generarReporteStock() {

        try {

            DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
            String nombreArchivo = LocalDateTime.now().format(formato) + "_Stock.html";

            FileWriter archivo = new FileWriter(nombreArchivo);

            archivo.write("<html>");
            archivo.write("<head><title>Reporte de Stock</title></head>");
            archivo.write("<body>");
            archivo.write("<h2>Reporte de Inventario</h2>");
            archivo.write("<table border='1'>");

            archivo.write("<tr>");
            archivo.write("<th>Codigo</th>");
            archivo.write("<th>Nombre</th>");
            archivo.write("<th>Categoria</th>");
            archivo.write("<th>Precio</th>");
            archivo.write("<th>Stock</th>");
            archivo.write("</tr>");

            for (int i = 0; i < contador; i++) {

                archivo.write("<tr>");

                archivo.write("<td>" + inventario[i].getCodigo() + "</td>");
                archivo.write("<td>" + inventario[i].getNombre() + "</td>");
                archivo.write("<td>" + inventario[i].getCategoria() + "</td>");
                archivo.write("<td>" + inventario[i].getPrecio() + "</td>");
                archivo.write("<td>" + inventario[i].getStock() + "</td>");

                archivo.write("</tr>");

            }

            archivo.write("</table>");
            archivo.write("</body>");
            archivo.write("</html>");

            archivo.close();

            return "Reporte generado: " + nombreArchivo;

        } catch (IOException e) {

            return "Error generando reporte";

        }
    }
        
        public String generarReporteVentas() {

            try {

                DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd_MM_yyyy_HH_mm_ss");
                String nombreArchivo = LocalDateTime.now().format(formato) + "_Venta.html";

                FileWriter archivo = new FileWriter(nombreArchivo);

                archivo.write("<html>");
                archivo.write("<head><title>Reporte de Ventas</title></head>");
                archivo.write("<body>");
                archivo.write("<h2>Historial de Ventas</h2>");
                archivo.write("<table border='1'>");

                archivo.write("<tr>");
                archivo.write("<th>Codigo</th>");
                archivo.write("<th>Cantidad</th>");
                archivo.write("<th>Fecha</th>");
                archivo.write("<th>Total</th>");
                archivo.write("</tr>");

                BufferedReader lector = new BufferedReader(new FileReader("ventas.txt"));
                String linea;

                while ((linea = lector.readLine()) != null) {

                    String[] datos = linea.split(",");

                    archivo.write("<tr>");
                    archivo.write("<td>" + datos[0] + "</td>");
                    archivo.write("<td>" + datos[1] + "</td>");
                    archivo.write("<td>" + datos[2] + "</td>");
                    archivo.write("<td>" + datos[3] + "</td>");
                    archivo.write("</tr>");
                }

                lector.close();

                archivo.write("</table>");
                archivo.write("</body>");
                archivo.write("</html>");

                archivo.close();

                return "Reporte de ventas generado: " + nombreArchivo;

            } catch (IOException e) {

                return "Error generando reporte de ventas";

            }
        }
    
}




