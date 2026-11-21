package proyectotextil.pedido;

import java.time.LocalDate;
import java.time.LocalDateTime;
import proyectotextil.cliente.Cliente;
import proyectotextil.empleado.Empleado;

public class Pedido {

    private int numero;
    private Cliente cliente;
    private LocalDate fecha;
    private LocalDate fechaEntrega;
    private String estado;
    private int contadorDetalles;
    private DetallePedido[] detalles;
    private int contadorExtras;
    private ExtraPedido[] extras;
    private double adelanto;
    private String estadoAdelanto;
    private int contadorHistorial;
    private HistorialEstado[] historial;
    private Empleado ejecutivo;
    private Empleado jefeProduccion;
    private LocalDate fechaCorte;
    private LocalDate fechaEntregaReal;
    private double metrosTela;
    private int prendasDefectuosas;

    public Pedido(int numero, Cliente cliente, LocalDate fecha, LocalDate fechaEntrega) {
        this.numero = numero;
        this.cliente = cliente;
        this.fecha = fecha;
        this.fechaEntrega = fechaEntrega;
        this.estado = "Pendiente";
        this.contadorDetalles = 0;
        this.detalles = new DetallePedido[20];
        this.contadorExtras = 0;
        this.extras = new ExtraPedido[20];
        this.adelanto = 0;
        this.estadoAdelanto = "Pendiente";
        this.contadorHistorial = 0;
        this.historial = new HistorialEstado[30];
        this.ejecutivo = null;
        this.jefeProduccion = null;
        this.fechaCorte = null;
        this.fechaEntregaReal = null;
        this.metrosTela = 0;
        this.prendasDefectuosas = 0;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalDate getFechaEntrega() {
        return fechaEntrega;
    }

    public void setFechaEntrega(LocalDate fechaEntrega) {
        this.fechaEntrega = fechaEntrega;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getContadorDetalles() {
        return contadorDetalles;
    }

    public DetallePedido[] getDetalles() {
        return detalles;
    }

    public int getContadorExtras() {
        return contadorExtras;
    }

    public ExtraPedido[] getExtras() {
        return extras;
    }

    public double getAdelanto() {
        return adelanto;
    }

    public String getEstadoAdelanto() {
        return estadoAdelanto;
    }

    public int getContadorHistorial() {
        return contadorHistorial;
    }

    public HistorialEstado[] getHistorial() {
        return historial;
    }

    public Empleado getEjecutivo() {
        return ejecutivo;
    }

    public void setEjecutivo(Empleado ejecutivo) {
        this.ejecutivo = ejecutivo;
    }

    public Empleado getJefeProduccion() {
        return jefeProduccion;
    }

    public void setJefeProduccion(Empleado jefeProduccion) {
        this.jefeProduccion = jefeProduccion;
    }

    public LocalDate getFechaCorte() {
        return fechaCorte;
    }

    public LocalDate getFechaEntregaReal() {
        return fechaEntregaReal;
    }

    public double getMetrosTela() {
        return metrosTela;
    }

    public void setMetrosTela(double metrosTela) {
        this.metrosTela = metrosTela;
    }

    public int getPrendasDefectuosas() {
        return prendasDefectuosas;
    }

    public DetallePedido agregarDetalle(DetallePedido detalle) {
        if (contadorDetalles >= detalles.length) {
            System.out.println("El pedido ya no tiene espacio para mas prendas");
            return null;
        }
        detalles[contadorDetalles] = detalle;
        contadorDetalles++;
        return detalle;
    }

    public Boolean removerDetallePorIndice(int indice) {
        if (indice < 0 || indice >= contadorDetalles) {
            return false;
        }
        for (int i = indice; i < contadorDetalles - 1; i++) {
            detalles[i] = detalles[i + 1];
        }

        detalles[contadorDetalles - 1] = null;
        contadorDetalles--;
        return true;
    }

    public ExtraPedido agregarExtra(ExtraPedido extra) {
        if (contadorExtras >= extras.length) {
            System.out.println("El pedido ya no tiene espacio para mas servicios o paquetes");
            return null;
        }
        extras[contadorExtras] = extra;
        contadorExtras++;
        return extra;
    }

    public Boolean removerExtraPorIndice(int indice) {
        if (indice < 0 || indice >= contadorExtras) {
            return false;
        }
        for (int i = indice; i < contadorExtras - 1; i++) {
            extras[i] = extras[i + 1];
        }

        extras[contadorExtras - 1] = null;
        contadorExtras--;
        return true;
    }

    public int calcularTotalPrendas() {
        int total = 0;
        for (int i = 0; i < contadorDetalles; i++) {
            total = total + detalles[i].getCantidad();
        }
        for (int i = 0; i < contadorExtras; i++) {
            total = total + extras[i].getPrendasPorUnidad() * extras[i].getCantidad();
        }
        return total;
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (int i = 0; i < contadorDetalles; i++) {
            subtotal = subtotal + detalles[i].calcularSubtotal();
        }
        for (int i = 0; i < contadorExtras; i++) {
            subtotal = subtotal + extras[i].calcularSubtotal();
        }
        return subtotal;
    }

    public double calcularDescuento() {
        if (cliente == null) {
            return 0;
        }
        return calcularSubtotal() * cliente.calcularDescuento(calcularTotalPrendas());
    }

    public double calcularTotal() {
        return calcularSubtotal() - calcularDescuento();
    }

    public int contarPrendasPorTalla(String talla) {
        int total = 0;
        for (int i = 0; i < contadorDetalles; i++) {
            if (detalles[i].getTalla().equals(talla)) {
                total = total + detalles[i].getCantidad();
            }
        }
        if (talla.equals("M")) {
            for (int i = 0; i < contadorExtras; i++) {
                total = total + extras[i].getPrendasPorUnidad() * extras[i].getCantidad();
            }
        }
        return total;
    }

    public boolean requiereAcabado() {
        for (int i = 0; i < contadorExtras; i++) {
            if (extras[i].isIncluyeAcabado()) {
                return true;
            }
        }
        return false;
    }

    public boolean puedeModificarse() {
        return !estado.equals("Entregado") && !estado.equals("Cancelado");
    }

    public boolean ocupaCapacidad() {
        return puedeModificarse() && !estado.equals("Listo para Despacho");
    }

    public boolean pasoPorCorte() {
        return fechaCorte != null;
    }

    public boolean entroAProduccion() {
        return pasoPorCorte() && !estado.equals("Cancelado");
    }

    public boolean estaVendido() {
        return estadoAdelanto.equals("Pagado");
    }

    public boolean seEntregoATiempo() {
        return fechaEntregaReal != null && !fechaEntregaReal.isAfter(fechaEntrega);
    }

    public double calcularMerma() {
        return metrosTela - metrosTela / 1.05;
    }

    public void agregarHistorial(String detalle, String usuario) {
        if (contadorHistorial >= historial.length) {
            System.out.println("El historial del pedido esta lleno");
            return;
        }
        historial[contadorHistorial] = new HistorialEstado(LocalDateTime.now(), estado, detalle, usuario);
        contadorHistorial++;
    }

    public String registrarAdelanto(String usuario) {
        if (!estado.equals("Registrado")) {
            return "El adelanto solo se registra cuando el pedido esta Registrado.";
        }
        adelanto = calcularTotal() * 0.5;
        estadoAdelanto = "Pagado";
        estado = "Confirmado";
        agregarHistorial("Adelanto del 50% pagado: S/ " + String.format("%.2f", adelanto), usuario);
        return "";
    }

    public String iniciarCorte(String usuario) {
        if (!estado.equals("Confirmado")) {
            return "El corte solo se inicia cuando el pedido esta Confirmado.";
        }
        estado = "En Corte";
        fechaCorte = LocalDate.now();
        agregarHistorial("Inicio del corte. Se descontaron la tela y los insumos del inventario", usuario);
        return "";
    }

    public String pasarAConfeccion(String usuario) {
        if (!estado.equals("En Corte")) {
            return "Solo se pasa a confeccion cuando el pedido esta En Corte.";
        }
        estado = "En Confeccion";
        agregarHistorial("Corte terminado, inicia la confeccion", usuario);
        return "";
    }

    public String pasarAAcabado(String usuario) {
        if (!estado.equals("En Confeccion") || !requiereAcabado()) {
            return "Solo pasan a acabado los pedidos En Confeccion que incluyen estampado o bordado.";
        }
        estado = "En Acabado";
        agregarHistorial("Confeccion terminada, inicia el acabado", usuario);
        return "";
    }

    public String registrarControlCalidad(int defectuosasS, int defectuosasM, int defectuosasL, int defectuosasXL, String usuario) {
        boolean listoParaControl = estado.equals("En Acabado") || (estado.equals("En Confeccion") && !requiereAcabado());
        if (!listoParaControl) {
            return "El control de calidad se registra al terminar la confeccion y el acabado.";
        }
        if (defectuosasS > contarPrendasPorTalla("S") || defectuosasM > contarPrendasPorTalla("M")
                || defectuosasL > contarPrendasPorTalla("L") || defectuosasXL > contarPrendasPorTalla("XL")) {
            return "Hay mas prendas defectuosas que prendas de esa talla en el pedido.";
        }
        int defectuosas = defectuosasS + defectuosasM + defectuosasL + defectuosasXL;
        prendasDefectuosas = prendasDefectuosas + defectuosas;
        if (defectuosas > 0) {
            estado = "En Confeccion";
            agregarHistorial("Control de calidad: " + defectuosas + " defectuosas (S " + defectuosasS + ", M " + defectuosasM
                    + ", L " + defectuosasL + ", XL " + defectuosasXL + ") vuelven a confeccion", usuario);
        } else {
            estado = "Listo para Despacho";
            agregarHistorial("Control de calidad: todas las prendas aprobadas", usuario);
        }
        return "";
    }

    public String registrarEntrega(String usuario) {
        if (!estado.equals("Listo para Despacho")) {
            return "Solo se entregan los pedidos Listos para Despacho.";
        }
        estado = "Entregado";
        fechaEntregaReal = LocalDate.now();
        agregarHistorial("Pedido entregado al cliente", usuario);
        return "";
    }

    public String cancelar(String usuario) {
        if (!puedeModificarse()) {
            return "Este pedido ya fue " + estado.toLowerCase() + " y no se puede modificar.";
        }
        boolean antesDelCorte = estado.equals("Registrado") || estado.equals("Confirmado");
        estado = "Cancelado";
        if (!estadoAdelanto.equals("Pagado")) {
            agregarHistorial("Pedido cancelado por el cliente. No se habia pagado adelanto", usuario);
        } else if (antesDelCorte) {
            estadoAdelanto = "Devuelto";
            agregarHistorial("Pedido cancelado antes del corte. Se devuelve el adelanto de S/ " + String.format("%.2f", adelanto), usuario);
        } else {
            estadoAdelanto = "Retenido";
            agregarHistorial("Pedido cancelado despues del corte. El adelanto de S/ " + String.format("%.2f", adelanto) + " queda retenido", usuario);
        }
        return "";
    }
    
    

}
