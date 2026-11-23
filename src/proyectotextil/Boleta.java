package proyectotextil.facturacion;

public class Boleta extends Comprobante {

    public Boleta(String numero, Facturable pedido, String documentoReceptor, String nombreReceptor) {
        super(numero, pedido, documentoReceptor, nombreReceptor);
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }

    @Override
    public String getSerie() {
        return "B001";
    }

    @Override
    public String getTitulo() {
        return "BOLETA DE VENTA ELECTRONICA";
    }

    @Override
    public String getEtiquetaDocumento() {
        return getDocumentoReceptor().length() == 11 ? "RUC" : "DNI";
    }

    /** La boleta acepta DNI (8 digitos) o RUC (11 digitos) y un nombre. */
    public static String validarReceptor(String documento, String nombre) {
        String errores = "";
        if (!documento.matches("\\d{8}|\\d{11}")) {
            errores = errores + "- El documento debe tener 8 digitos (DNI) u 11 digitos (RUC).\n";
        }
        if (nombre.trim().isEmpty()) {
            errores = errores + "- Escribe el nombre del cliente.\n";
        }
        return errores;
    }
}
