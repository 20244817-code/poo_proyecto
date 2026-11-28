package proyectotextil.comprobante;

import proyectotextil.pedido.Pedido;

public class Factura extends Comprobante {

    private String ruc; 
    private String razon;

    public Factura(Pedido pedido, String ruc, String razon) {
        super(pedido);
        this.ruc = ruc; 
        this.razon = razon;
    }
 
    @Override
    public String tipo() {
        return "Factura";
    }

    @Override
    public String validar() {
        if (ruc == null || ruc.trim().length() != 11) {
            return "La factura exige un RUC de 11 digitos.";
        }
        if (razon == null || razon.trim().isEmpty()) {
            return "La factura exige la razon social.";
        }
        return "";
    }

    @Override
    public String datos() {
        return "Razon social: " + razon + "  RUC: " + ruc;
    }
} 