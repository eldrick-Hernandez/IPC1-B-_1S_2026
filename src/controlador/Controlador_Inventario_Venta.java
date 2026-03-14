
package controlador;
import clase.Inventario_Venta;
import clase.Producto;
/**
 *
 * @author User
 */
public class Controlador_Inventario_Venta {
    private Inventario_Venta inventario;

    public Controlador_Inventario_Venta() {
        inventario = new Inventario_Venta();
    }

    public String agregarProducto(String codigo, String nombre, String categoria, double precio, int stock) {
        return inventario.agregarProducto(codigo, nombre, categoria, precio, stock);
    }

    public String buscarProductoGeneral(String criterio) {
    return inventario.buscarProducto(criterio);
    }
    public String eliminarProducto(String codigo) {
        return inventario.eliminarProducto(codigo);
    }
    
    public String registrarVenta(String codigo, int cantidad){
        return inventario.registrarVenta(codigo, cantidad);
    }
    
    public String generarReporteStock(){
        return inventario.generarReporteStock();
    }
    
    public String generarReporteVentas(){
       return inventario.generarReporteVentas();
    }
}
