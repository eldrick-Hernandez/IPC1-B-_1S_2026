package clase;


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

                return "Producto: " + inventario[i].getNombre() +
                       "\nCantidad: " + cantidad +
                       "\nPrecio unitario: " + inventario[i].getPrecio() +
                       "\nTotal: " + total;
            }
        }

        return "Producto no encontrado";
    }
    
}




