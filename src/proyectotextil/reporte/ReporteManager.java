package proyectotextil.reporte;

import java.time.LocalDate;
import proyectotextil.empleado.Empleado;
import proyectotextil.paquete.ItemPaquete;
import proyectotextil.paquete.Paquete;
import proyectotextil.paquete.PaqueteManager;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;
import proyectotextil.pedido.Pedido;
import proyectotextil.pedido.PedidoManager;
import proyectotextil.prendas.Prenda;
import proyectotextil.prendas.PrendaManager;
import proyectotextil.servicio.Servicio;
import proyectotextil.servicio.ServicioManager;

public class ReporteManager {

    private PedidoManager pedidoManager;
    private PrendaManager prendaManager;
    private ServicioManager servicioManager;
    private PaqueteManager paqueteManager;
    private LocalDate desde;
    private LocalDate hasta;

    public ReporteManager(PedidoManager pedidoManager, PrendaManager prendaManager, ServicioManager servicioManager, PaqueteManager paqueteManager) {
        this.pedidoManager = pedidoManager;
        this.prendaManager = prendaManager;
        this.servicioManager = servicioManager;
        this.paqueteManager = paqueteManager;
        this.desde = null;
        this.hasta = null;
    }

    public LocalDate getDesde() {
        return desde;
    }

    public void setDesde(LocalDate desde) {
        this.desde = desde;
    }

    public LocalDate getHasta() {
        return hasta;
    }

    public void setHasta(LocalDate hasta) {
        this.hasta = hasta;
    }

    public boolean estaEnRango(Pedido pedido) {
        if (desde != null && pedido.getFechaEntrega().isBefore(desde)) {
            return false;
        }
        if (hasta != null && pedido.getFechaEntrega().isAfter(hasta)) {
            return false;
        }
        return true;
    }

    public int contarPrendasProducidas(Prenda prenda, String color, String talla) {
        int total = 0;
        for (int i = 0; i < pedidoManager.getContadorPedidos(); i++) {
            Pedido pedido = pedidoManager.getPedidos()[i];
            if (!pedido.entroAProduccion() || !estaEnRango(pedido)) {
                continue;
            }
            for (int j = 0; j < pedido.getContadorDetalles(); j++) {
                DetallePedido detalle = pedido.getDetalles()[j];
                if (detalle.getPrenda() == prenda && detalle.getTela().getColor().equalsIgnoreCase(color) && detalle.getTalla().equals(talla)) {
                    total = total + detalle.getCantidad();
                }
            }
            if (talla.equals("M") && prenda.getTela().getColor().equalsIgnoreCase(color)) {
                total = total + contarPrendasEnPaquetes(pedido, prenda);
            }
        }
        return total;
    }

    public int contarPedidosVendidos(Empleado ejecutivo) {
        int total = 0;
        for (int i = 0; i < pedidoManager.getContadorPedidos(); i++) {
            Pedido pedido = pedidoManager.getPedidos()[i];
            if (pedido.getEjecutivo() == ejecutivo && pedido.estaVendido() && estaEnRango(pedido)) {
                total++;
            }
        }
        return total;
    }

    public int contarEntregadosATiempo(Empleado jefe) {
        int total = 0;
        for (int i = 0; i < pedidoManager.getContadorPedidos(); i++) {
            Pedido pedido = pedidoManager.getPedidos()[i];
            if (pedido.getJefeProduccion() == jefe && pedido.seEntregoATiempo() && estaEnRango(pedido)) {
                total++;
            }
        }
        return total;
    }

    public double calcularIngresos(String concepto) {
        double total = 0;
        for (int i = 0; i < pedidoManager.getContadorPedidos(); i++) {
            Pedido pedido = pedidoManager.getPedidos()[i];
            if (!pedido.estaVendido() || !estaEnRango(pedido)) {
                continue;
            }
            for (int j = 0; j < pedido.getContadorDetalles(); j++) {
                if (pedido.getDetalles()[j].getPrenda().getTipo().equals(concepto)) {
                    total = total + pedido.getDetalles()[j].calcularSubtotal();
                }
            }
            for (int j = 0; j < pedido.getContadorExtras(); j++) {
                if (pedido.getExtras()[j].getTipo().equals(concepto)) {
                    total = total + pedido.getExtras()[j].calcularSubtotal();
                }
            }
        }
        return total;
    }

    public double calcularCosto(String concepto) {
        double total = 0;
        for (int i = 0; i < pedidoManager.getContadorPedidos(); i++) {
            Pedido pedido = pedidoManager.getPedidos()[i];
            if (!pedido.estaVendido() || !estaEnRango(pedido)) {
                continue;
            }
            for (int j = 0; j < pedido.getContadorDetalles(); j++) {
                if (pedido.getDetalles()[j].getPrenda().getTipo().equals(concepto)) {
                    total = total + pedido.getDetalles()[j].calcularCostoProduccion();
                }
            }
            for (int j = 0; j < pedido.getContadorExtras(); j++) {
                if (pedido.getExtras()[j].getTipo().equals(concepto)) {
                    total = total + calcularCostoExtra(pedido.getExtras()[j]);
                }
            }
        }
        return total;
    }

    public double calcularCostoExtra(ExtraPedido extra) {
        Servicio servicio = servicioManager.obtenerServicioPorCodigo(extra.getCodigo());
        if (servicio != null) {
            return servicio.getCostoPorPrenda() * extra.getCantidad();
        }
        Paquete paquete = paqueteManager.obtenerPaquetePorCodigo(extra.getCodigo());
        if (paquete != null) {
            return calcularCostoPaquete(paquete) * extra.getCantidad();
        }
        return 0;
    }

    public double calcularCostoPaquete(Paquete paquete) {
        double costo = 0;
        for (int i = 0; i < paquete.getContadorItems(); i++) {
            ItemPaquete item = paquete.getItems()[i];
            Prenda prenda = prendaManager.obtenerPrendaPorCodigo(item.getCodigo());
            if (prenda != null) {
                costo = costo + prenda.calcularCostoProduccion("M") * item.getCantidad();
            }
            Servicio servicio = servicioManager.obtenerServicioPorCodigo(item.getCodigo());
            if (servicio != null) {
                costo = costo + servicio.getCostoPorPrenda() * item.getCantidad();
            }
        }
        return costo;
    }

    private int contarPrendasEnPaquetes(Pedido pedido, Prenda prenda) {
        int total = 0;
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            ExtraPedido extra = pedido.getExtras()[i];
            Paquete paquete = paqueteManager.obtenerPaquetePorCodigo(extra.getCodigo());
            if (paquete == null) {
                continue;
            }
            for (int j = 0; j < paquete.getContadorItems(); j++) {
                ItemPaquete item = paquete.getItems()[j];
                if (item.getCodigo().equals(prenda.getCodigo())) {
                    total = total + item.getCantidad() * extra.getCantidad();
                }
            }
        }
        return total;
    }
}
