package proyectotextil.facturacion;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;

/**
 * Comprobante de pago (clase abstracta). Boleta y Factura la heredan y
 * sobrescriben lo que cambia entre ambos (tipo, serie, documento del receptor).
 */
public abstract class Comprobante {

    public static final double TASA_IGV = 0.18;

    private final String numero;
    private final LocalDateTime fechaEmision;
    private final int numeroPedido;
    private final String documentoReceptor;
    private final String nombreReceptor;
    private final int totalPrendas;
    private final LineaComprobante[] lineas;
    private int contadorLineas;
    private final double subtotal;
    private final double descuento;
    private final double baseImponible;
    private final double igv;
    private final double total;
    private final double adelanto;
    private final double saldo;

    protected Comprobante(String numero, Facturable pedido, String documentoReceptor, String nombreReceptor) {
        this.numero = numero;
        this.fechaEmision = LocalDateTime.now();
        this.numeroPedido = pedido.getNumero();
        this.documentoReceptor = documentoReceptor;
        this.nombreReceptor = nombreReceptor;
        this.totalPrendas = pedido.calcularTotalPrendas();

        this.lineas = new LineaComprobante[pedido.getContadorDetalles() + pedido.getContadorExtras()];
        this.contadorLineas = 0;
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido d = pedido.getDetalles()[i];
            String concepto = d.getPrenda().getNombre() + " (" + d.getTalla() + ") - " + d.getTela().getTipo() + " " + d.getTela().getColor();
            lineas[contadorLineas] = new LineaComprobante(concepto, d.getCantidad(), d.getPrenda().getPrecioVenta());
            contadorLineas++;
        }
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            ExtraPedido e = pedido.getExtras()[i];
            lineas[contadorLineas] = new LineaComprobante(e.getTipo() + ": " + e.getNombre(), e.getCantidad(), e.getPrecioUnitario());
            contadorLineas++;
        }

        double[] r = calcularResumen(pedido);
        this.subtotal = r[0];
        this.descuento = r[1];
        this.baseImponible = r[2];
        this.igv = r[3];
        this.total = r[4];
        this.adelanto = r[5];
        this.saldo = r[6];
    }

    /**
     * Devuelve {subtotal, descuento, base imponible, IGV, total, adelanto, saldo}.
     * Los precios del sistema son valor de venta (sin IGV): el IGV se suma
     * sobre (subtotal - descuento).
     */
    public static double[] calcularResumen(Facturable pedido) {
        double subtotal = redondear(pedido.calcularSubtotal());
        double descuento = redondear(pedido.calcularDescuento());
        double base = redondear(subtotal - descuento);
        double igv = redondear(base * TASA_IGV);
        double total = redondear(base + igv);
        double adelanto = redondear(pedido.getAdelanto());
        double saldo = redondear(total - adelanto);
        if (saldo < 0) {
            saldo = 0;
        }
        return new double[]{subtotal, descuento, base, igv, total, adelanto, saldo};
    }

    private static double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }

    // Lo que cambia entre Boleta y Factura (polimorfismo)
    public abstract String getTipo();

    public abstract String getSerie();

    public abstract String getTitulo();

    public abstract String getEtiquetaDocumento();

    public String generarTexto() {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String linea = "=".repeat(68) + "\n";
        String guiones = "-".repeat(68) + "\n";
        StringBuilder sb = new StringBuilder();
        sb.append(linea);
        sb.append(centrar("EMPRESA TEXTIL DE CONFECCIONES - GAMARRA")).append("\n");
        sb.append(centrar(getTitulo())).append("\n");
        sb.append(centrar(numero)).append("\n");
        sb.append(linea);
        sb.append("Fecha de emision : ").append(fechaEmision.format(formato)).append("\n");
        sb.append("Pedido de produccion : N° ").append(String.format("%04d", numeroPedido)).append("\n");
        sb.append("Cliente          : ").append(nombreReceptor).append("\n");
        sb.append(String.format("%-17s: %s%n", getEtiquetaDocumento(), documentoReceptor));
        sb.append(guiones);
        sb.append(String.format("%-5s %-40s %10s %10s%n", "Cant", "Descripcion", "P. Unit.", "Importe"));
        sb.append(guiones);
        for (int i = 0; i < contadorLineas; i++) {
            LineaComprobante l = lineas[i];
            sb.append(String.format("%-5d %-40s %10.2f %10.2f%n", l.getCantidad(), recortar(l.getConcepto(), 40), l.getPrecioUnitario(), l.calcularImporte()));
        }
        sb.append(guiones);
        sb.append(String.format("%-55s %12.2f%n", "SUBTOTAL (S/)", subtotal));
        sb.append(String.format("%-55s %12.2f%n", "Descuento por tipo de cliente (-)", descuento));
        sb.append(String.format("%-55s %12.2f%n", "Base imponible", baseImponible));
        sb.append(String.format("%-55s %12.2f%n", "IGV (" + (int) Math.round(TASA_IGV * 100) + "%)", igv));
        sb.append(String.format("%-55s %12.2f%n", "TOTAL (S/)", total));
        sb.append(String.format("%-55s %12.2f%n", "Adelanto ya pagado (-)", adelanto));
        sb.append(linea);
        sb.append(String.format("%-55s %12.2f%n", "SALDO A PAGAR (S/)", saldo));
        sb.append(linea);
        sb.append("Total de prendas del pedido: ").append(totalPrendas).append("\n");
        return sb.toString();
    }

    private String centrar(String texto) {
        int espacios = (68 - texto.length()) / 2;
        if (espacios < 0) {
            espacios = 0;
        }
        return " ".repeat(espacios) + texto;
    }

    private String recortar(String texto, int max) {
        if (texto.length() <= max) {
            return texto;
        }
        return texto.substring(0, max - 3) + "...";
    }

    public String getNumero() {
        return numero;
    }

    public LocalDateTime getFechaEmision() {
        return fechaEmision;
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public String getDocumentoReceptor() {
        return documentoReceptor;
    }

    public String getNombreReceptor() {
        return nombreReceptor;
    }

    public int getContadorLineas() {
        return contadorLineas;
    }

    public LineaComprobante[] getLineas() {
        return lineas;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getDescuento() {
        return descuento;
    }

    public double getBaseImponible() {
        return baseImponible;
    }

    public double getIgv() {
        return igv;
    }

    public double getTotal() {
        return total;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public double getSaldo() {
        return saldo;
    }
}
