package proyectotextil.facturacion;

import proyectotextil.cliente.Cliente;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;

/**
 * Contrato que cumple todo lo que se puede facturar (hoy: el Pedido).
 * El comprobante solo conoce esta interfaz, no la clase Pedido.
 */
public interface Facturable {

    int getNumero();

    Cliente getCliente();

    double getAdelanto();

    int calcularTotalPrendas();

    double calcularSubtotal();

    double calcularDescuento();

    int getContadorDetalles();

    DetallePedido[] getDetalles();

    int getContadorExtras();

    ExtraPedido[] getExtras();
}
