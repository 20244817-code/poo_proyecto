
package     proyectotextil.comprobante;

import proyectotextil.pedido.Pedido; 

public class Boleta extends Comprobante {

    public Boleta(Pedido pedido) {
        super(pedido);
    } 

    @Override
    public String tipo() { 
        return "Boleta";
    }

    @Override
    public String validar() {
        return ""; // la boleta no pide datos extra
    }

    @Override
    public String datos() {
        return "Cliente: " + getPedido().getCliente().getNombre()
                + "  Doc.: " + getPedido().getCliente().getDNI_RUC();
    }
} 