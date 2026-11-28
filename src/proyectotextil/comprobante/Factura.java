package proyectotextil.comprobante;

import proyectotextil.pedido.Pedido;

public class Factura extends Comprobante {

    private String ruc;
    private String razonSocial;

    public Factura(Pedido pedido, String ruc, String razonSocial) {
        super(pedido);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
    }

    @Override
    public String getTipo() {
        return "Factura";
    }

    @Override
    public String validar() {
        if (ruc == null || ruc.trim().length() != 11) {
            return "La factura exige un RUC de 11 digitos.";
        }
        if (razonSocial == null || razonSocial.trim().isEmpty()) {
            return "La factura exige la razon social.";
        }
        return "";
    }

    @Override
    public String datosCliente() {
        return "Razon social: " + razonSocial + "  RUC: " + ruc;
    }

    public String getRuc() {
        return ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }
}