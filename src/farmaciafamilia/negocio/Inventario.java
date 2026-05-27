package farmaciafamilia.negocio;

import farmaciafamilia.modelo.Producto;
import java.util.ArrayList;
public class Inventario {
    private ArrayList<Producto> listaProductos = new ArrayList<>();
    public boolean registrarProducto(Producto p) {
        return listaProductos.add(p);
    }
    public boolean eliminarProducto(String id) {
        return listaProductos.removeIf(p -> p.getIdProducto().equals(id));
    }
    public Producto buscarProducto(String nombre) {
        for (Producto p : listaProductos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }
    public int verificarStock(String id) {
        for (Producto p : listaProductos) {
            if (p.getIdProducto().equals(id)) {
                return p.getStockActual();
            }
        }
        return 0;
    }
    public boolean aumentarStock(String id, int cantidad) {
        for (Producto p : listaProductos) {
            if (p.getIdProducto().equals(id)) {
                int nuevoStock = p.getStockActual() + cantidad;
                p.setStockActual(nuevoStock);
                System.out.println("Stock actualizado: " + p.getNombre() + " ahora tiene " + nuevoStock + " unidades.");
                return true;
            }
        }
        System.out.println("Producto con ID " + id + " no encontrado en inventario.");
        return false;
    }
    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }
}
