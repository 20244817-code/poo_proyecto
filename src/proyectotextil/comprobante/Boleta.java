package proyectotextil.comprobante;

import proyectotextil.pedido.Pedido;

public class Boleta extends Comprobante {

    public Boleta(Pedido pedido) {
        super(pedido);
    }

    @Override
    public String getTipo() {
        return "Boleta";
    }

    @Override
    public String validar() {
        return ""; // la boleta no exige datos extra
    }

    @Override
    public String datosCliente() {
        return "Cliente: " + getPedido().getCliente().getNombre()
                + "  Doc.: " + getPedido().getCliente().getDNI_RUC();
    }
}