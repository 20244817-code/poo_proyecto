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

    // Cada hija los resuelve a su manera (polimorfismo)
    public abstract String tipo();

    public abstract String validar();

    public abstract String datos();

    public double subtotal() {
        return pedido.calcularSubtotal();
    }

    public double descuento() {
        return pedido.calcularDescuento();
    }

    public double base() {
        return subtotal() - descuento();
    }

    public double igv() {
        return base() * IGV;
    }

    public double total() {
        return base() + igv();
    }

    public double saldo() {
        return total() - pedido.getAdelanto();
    }

    public String detalle() {
        String t = tipo().toUpperCase() + " N° " + String.format("%04d", numero) + "\n";
        t = t + "Fecha: " + fecha + "\n";
        t = t + "Pedido N° " + String.format("%04d", pedido.getNumero()) + "\n";
        t = t + datos() + "\n\n";

        t = t + "DETALLE\n";
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido d = pedido.getDetalles()[i];
            t = t + d.getPrenda().getNombre() + " talla " + d.getTalla() + "  "
                    + d.getCantidad() + " x S/ " + soles(d.getPrenda().getPrecioVenta())
                    + " = S/ " + soles(d.calcularSubtotal()) + "\n";
        }
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            ExtraPedido e = pedido.getExtras()[i];
            t = t + e.getTipo() + " " + e.getNombre() + "  "
                    + e.getCantidad() + " x S/ " + soles(e.getPrecioUnitario())
                    + " = S/ " + soles(e.calcularSubtotal()) + "\n";
        }

        t = t + "\nSubtotal:          S/ " + soles(subtotal()) + "\n";
        t = t + "Descuento:       - S/ " + soles(descuento()) + "\n";
        t = t + "Valor de venta:    S/ " + soles(base()) + "\n";
        t = t + "IGV (18%):         S/ " + soles(igv()) + "\n";
        t = t + "Total:             S/ " + soles(total()) + "\n";
        t = t + "Adelanto:        - S/ " + soles(pedido.getAdelanto()) + "\n";
        t = t + "SALDO A PAGAR:     S/ " + soles(saldo());
        return t;
    }

    private String soles(double monto) {
        return String.format("%.2f", monto);
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Pedido getPedido() {
        return pedido;
    } 
}  