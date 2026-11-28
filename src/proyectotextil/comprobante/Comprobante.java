package proyectotextil.comprobante;

import java.time.LocalDate;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;
import proyectotextil.pedido.Pedido;

public abstract class Comprobante {

    public static final double IGV = 0.18;

    private int numero;
    private LocalDate fecha;
    private Pedido pedido;

    public Comprobante(Pedido pedido) {
        this.numero = 0;
        this.fecha = LocalDate.now();
        this.pedido = pedido;
    }

    // Cada tipo de comprobante los resuelve a su manera (polimorfismo)
    public abstract String getTipo();

    public abstract String validar();

    public abstract String datosCliente();

    public double calcularSubtotal() {
        return pedido.calcularSubtotal();
    }

    public double calcularDescuento() {
        return pedido.calcularDescuento();
    }

    public double calcularBase() {
        return calcularSubtotal() - calcularDescuento();
    }

    public double calcularIGV() {
        return calcularBase() * IGV;
    }

    public double calcularTotal() {
        return calcularBase() + calcularIGV();
    }

    public double calcularSaldo() {
        return calcularTotal() - pedido.getAdelanto();
    }

    public String generarDetalle() {
        String texto = getTipo().toUpperCase() + " N° " + String.format("%04d", numero) + "\n";
        texto = texto + "Fecha: " + fecha + "\n";
        texto = texto + "Pedido N° " + String.format("%04d", pedido.getNumero()) + "\n";
        texto = texto + datosCliente() + "\n\n";

        texto = texto + "DETALLE\n";
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido detalle = pedido.getDetalles()[i];
            texto = texto + detalle.getPrenda().getNombre() + " talla " + detalle.getTalla()
                    + "  " + detalle.getCantidad() + " x S/ " + formato(detalle.getPrenda().getPrecioVenta())
                    + " = S/ " + formato(detalle.calcularSubtotal()) + "\n";
        }
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            ExtraPedido extra = pedido.getExtras()[i];
            texto = texto + extra.getTipo() + " " + extra.getNombre()
                    + "  " + extra.getCantidad() + " x S/ " + formato(extra.getPrecioUnitario())
                    + " = S/ " + formato(extra.calcularSubtotal()) + "\n";
        }

        texto = texto + "\nSubtotal:            S/ " + formato(calcularSubtotal()) + "\n";
        texto = texto + "Descuento " + pedido.getCliente().getTipo() + ": - S/ " + formato(calcularDescuento()) + "\n";
        texto = texto + "Valor de venta:      S/ " + formato(calcularBase()) + "\n";
        texto = texto + "IGV (18%):           S/ " + formato(calcularIGV()) + "\n";
        texto = texto + "Total:               S/ " + formato(calcularTotal()) + "\n";
        texto = texto + "Adelanto pagado:   - S/ " + formato(pedido.getAdelanto()) + "\n";
        texto = texto + "SALDO A PAGAR:       S/ " + formato(calcularSaldo());
        return texto;
    }

    private String formato(double monto) {
        return String.format("%.2f", monto);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Pedido getPedido() {
        return pedido;
    }
}