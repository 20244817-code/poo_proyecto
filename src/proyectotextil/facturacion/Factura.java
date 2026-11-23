package proyectotextil.facturacion;

public class Factura extends Comprobante {

    public Factura(String numero, Facturable pedido, String documentoReceptor, String nombreReceptor) {
        super(numero, pedido, documentoReceptor, nombreReceptor);
    }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    public String getSerie() {
        return "F001";
    }

    @Override
    public String getTitulo() {
        return "FACTURA ELECTRONICA";
    }

    @Override
    public String getEtiquetaDocumento() {
        return "RUC";
    }

    /** La factura exige RUC (11 digitos) y razon social. */
    public static String validarReceptor(String documento, String razonSocial) {
        String errores = "";
        if (!documento.matches("\\d{11}")) {
            errores = errores + "- La factura exige un RUC de 11 digitos.\n";
        }
        if (razonSocial.trim().isEmpty()) {
            errores = errores + "- La factura exige la razon social.\n";
        }
        return errores;
    }
}
