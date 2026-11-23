package proyectotextil.facturacion;

public class LineaComprobante {

    private String concepto;
    private int cantidad;
    private double precioUnitario;

    public LineaComprobante(String concepto, int cantidad, double precioUnitario) {
        this.concepto = concepto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getConcepto() {
        return concepto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public double calcularImporte() {
        return Math.round(cantidad * precioUnitario * 100.0) / 100.0;
    }
}
