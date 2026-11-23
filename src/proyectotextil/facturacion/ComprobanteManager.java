package proyectotextil.facturacion;

public class ComprobanteManager {

    public static final String BOLETA = "Boleta";
    public static final String FACTURA = "Factura";

    private int contadorComprobantes;
    private Comprobante[] comprobantes;
    private int ultimaBoleta;
    private int ultimaFactura;

    public ComprobanteManager() {
        this.contadorComprobantes = 0;
        this.comprobantes = new Comprobante[50];
        this.ultimaBoleta = 0;
        this.ultimaFactura = 0;
    }

    public int getContadorComprobantes() {
        return contadorComprobantes;
    }

    public Comprobante[] getComprobantes() {
        return comprobantes;
    }

    /** Devuelve "" si los datos son validos o el detalle de lo que falta. */
    public String validarReceptor(String tipo, String documento, String nombre) {
        if (tipo.equals(FACTURA)) {
            return Factura.validarReceptor(documento.trim(), nombre);
        }
        return Boleta.validarReceptor(documento.trim(), nombre);
    }

    /** Emite el comprobante con numero correlativo propio de cada serie. Si el pedido ya tiene uno, lo devuelve. */
    public Comprobante emitir(String tipo, Facturable pedido, String documento, String nombre) {
        Comprobante existente = obtenerPorPedido(pedido.getNumero());
        if (existente != null) {
            return existente;
        }
        Comprobante comprobante;
        if (tipo.equals(FACTURA)) {
            ultimaFactura++;
            comprobante = new Factura(String.format("F001-%08d", ultimaFactura), pedido, documento.trim(), nombre.trim());
        } else {
            ultimaBoleta++;
            comprobante = new Boleta(String.format("B001-%08d", ultimaBoleta), pedido, documento.trim(), nombre.trim());
        }
        if (contadorComprobantes >= comprobantes.length) {
            ampliar();
        }
        comprobantes[contadorComprobantes] = comprobante;
        contadorComprobantes++;
        return comprobante;
    }

    public Comprobante obtenerPorPedido(int numeroPedido) {
        for (int i = 0; i < contadorComprobantes; i++) {
            if (comprobantes[i].getNumeroPedido() == numeroPedido) {
                return comprobantes[i];
            }
        }
        return null;
    }

    public Comprobante obtenerPorNumero(String numero) {
        for (int i = 0; i < contadorComprobantes; i++) {
            if (comprobantes[i].getNumero().equals(numero)) {
                return comprobantes[i];
            }
        }
        return null;
    }

    private void ampliar() {
        Comprobante[] nuevo = new Comprobante[comprobantes.length * 2];
        for (int i = 0; i < contadorComprobantes; i++) {
            nuevo[i] = comprobantes[i];
        }
        comprobantes = nuevo;
    }
}
