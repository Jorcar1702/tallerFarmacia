package farmaciafamilia.negocio;

import farmaciafamilia.negocio.Inventario;
import farmaciafamilia.modelo.Producto;

public class Farmacia {
    private String nombre;
    private String direccion;
    private Inventario inventario;

    public Farmacia(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.inventario = new Inventario();
    }
    public Inventario getInventario() { return inventario; }

    public void mostrarInventario() {
        inventario.getListaProductos().forEach(p ->
                System.out.println(p.getNombre() + " - Stock: " + p.getStockActual()));
    }

    public void venderProducto(String id, int cantidad) {
        int stock = inventario.verificarStock(id);
        if (stock >= cantidad) {
            inventario.getListaProductos().stream()
                    .filter(p -> p.getIdProducto().equals(id))
                    .findFirst()
                    .ifPresent(p -> p.setStockActual(stock - cantidad));
            System.out.println("Venta realizada: " + cantidad + " unidades.");
        } else {
            System.out.println("Stock insuficiente.");
        }
    }
}
