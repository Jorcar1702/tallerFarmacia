package farmaciafamilia.modelo;

import java.time.LocalDate;

public class MedicamentoPerecedero extends Producto{
    private LocalDate fechaCaducidad;
    private String lote;

    public MedicamentoPerecedero(String idProducto, String nombre, int stockActual, double precioVenta,
                                 LocalDate fechaCaducidad, String lote) {
        super(idProducto, nombre, stockActual, precioVenta);
        this.fechaCaducidad = fechaCaducidad;
        this.lote = lote;
    }

    public LocalDate getFechaCaducidad() {return fechaCaducidad;
    }

    public void setFechaCaducidad(LocalDate fechaCaducidad) {this.fechaCaducidad = fechaCaducidad;
    }

    public String getLote() {return lote;
    }

    public void setLote(String lote) {this.lote = lote;
    }

    @Override
    public boolean evaluarDisponibilidad() {
        return getStockActual() > 0 && fechaCaducidad.isAfter(LocalDate.now());
    }
}

