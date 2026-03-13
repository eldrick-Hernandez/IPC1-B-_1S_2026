
package controlador;

import clase.Producto;

/**
 *
 * @author User
 */
public class Controlador_Producto {
      public Producto crearProducto(String codigo, String nombre, String categoria, double precio, int stock) {
        return new Producto(codigo, nombre, categoria, precio, stock);
    }
}
