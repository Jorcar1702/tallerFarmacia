package farmaciafamilia.modelo;

public class ProductoNoPerecedero extends Producto {
    private String categoriaInsumo;

    public ProductoNoPerecedero(String idProducto, String nombre, int stockActual, double precioVenta,
                                String categoriaInsumo) {
        super(idProducto, nombre, stockActual, precioVenta);
        this.categoriaInsumo = categoriaInsumo;
    }

    public String getCategoriaInsumo() {
        return categoriaInsumo;
    }

    public void setCategoriaInsumo(String categoriaInsumo) {
        this.categoriaInsumo = categoriaInsumo;
    }

    @Override
    public boolean evaluarDisponibilidad() {
        return getStockActual() > 0;
    }
}
