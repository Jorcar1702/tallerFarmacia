package farmaciafamilia.modelo;

public abstract class Producto {
    private String idProducto;
    private String nombre;
    private int stockActual;
    private double precioVenta;

    public Producto(String idProducto, String nombre, int stockActual, double precioVenta) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.stockActual = stockActual;
        this.precioVenta = precioVenta;
    }

    public String getIdProducto() {
        return idProducto;
    }
    public String getNombre() {
        return nombre;
    }
    public int getStockActual() {
        return stockActual;
    }
    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setStockActual(int stockActual) {
        this.stockActual = stockActual;
    }
    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta; }

    public abstract boolean evaluarDisponibilidad();
}
