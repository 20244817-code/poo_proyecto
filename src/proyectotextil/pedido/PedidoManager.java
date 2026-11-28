package proyectotextil.pedido;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import proyectotextil.insumo.Insumo;
import proyectotextil.insumo.InsumoManager;
import proyectotextil.paquete.ItemPaquete;
import proyectotextil.paquete.Paquete;
import proyectotextil.paquete.PaqueteManager;
import proyectotextil.prendas.Prenda;
import proyectotextil.prendas.PrendaManager;
import proyectotextil.tela.Tela;
import proyectotextil.tela.TelaManager;

public class PedidoManager {

    private int contadorPedidos;
    private Pedido[] pedidos;
    private int ultimoNumero;
    private int capacidadDiaria;

    public PedidoManager() {
        this.contadorPedidos = 0;
        this.pedidos = new Pedido[50];
        this.ultimoNumero = 0;
        this.capacidadDiaria = 100;
    }

    public Pedido agregarPedido(Pedido pedido, String usuario) {
        if (contadorPedidos >= pedidos.length) {
            System.out.println("La lista de pedidos esta llena");
            return null;
        }
        ultimoNumero++;
        pedido.setNumero(ultimoNumero);
        pedido.setEstado("Registrado");
        pedido.agregarHistorial("Pedido registrado", usuario);
        pedidos[contadorPedidos] = pedido;
        contadorPedidos++;
        return pedido;
    }

    public int getSiguienteNumero() {
        return ultimoNumero + 1;
    }

    public int getContadorPedidos() {
        return contadorPedidos;
    }

    public void setContadorPedidos(int contadorPedidos) {
        this.contadorPedidos = contadorPedidos;
    }

    public Pedido[] getPedidos() {
        return pedidos;
    }

    public void setPedidos(Pedido[] pedidos) {
        this.pedidos = pedidos;
    }

    public int getCapacidadDiaria() {
        return capacidadDiaria;
    }

    public void setCapacidadDiaria(int capacidadDiaria) {
        this.capacidadDiaria = capacidadDiaria;
    }
    
    

    public String validarPedido(Pedido pedido, TelaManager telaManager, InsumoManager insumoManager, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        String errores = validarMateriales(pedido, telaManager, insumoManager, prendaManager, paqueteManager);
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        int diasHabiles = contarDiasHabiles(pedido.getFecha(), pedido.getFechaEntrega());
        int comprometidas = calcularPrendasComprometidas(pedido.getFechaEntrega());
        int disponibles = capacidadDiaria * diasHabiles - comprometidas;
        if (pedido.calcularTotalPrendas() > disponibles) {
            errores = errores + "- La planta no llega a tiempo: hasta el " + pedido.getFechaEntrega().format(formato) + " caben " + Math.max(disponibles, 0)
                    + " prendas (" + diasHabiles + " dias habiles x " + capacidadDiaria + " por dia, menos " + comprometidas + " ya comprometidas)\n";
        }

        if (pedido.calcularTotalPrendas() < 50) {
            errores = errores + "- El pedido debe tener al menos 50 prendas (tiene " + pedido.calcularTotalPrendas() + ")\n";
        }
        if (pedido.getFechaEntrega().isBefore(pedido.getFecha().plusDays(7))) {
            errores = errores + "- La entrega debe ser de al menos 7 dias (desde el " + pedido.getFecha().plusDays(7).format(formato) + ")\n";
        }
        return errores;
    }

    public String validarMateriales(Pedido pedido, TelaManager telaManager, InsumoManager insumoManager, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        String errores = "";

        for (int i = 0; i < telaManager.getContadorTelas(); i++) {
            Tela tela = telaManager.getTelas()[i];
            double metros = calcularMetrosTela(pedido, tela, prendaManager, paqueteManager);
            if (metros > tela.getMetrosStock()) {
                errores = errores + "- Faltan " + String.format("%.1f", metros - tela.getMetrosStock()) + " m de " + tela.getTipo() + " color " + tela.getColor() + "\n";
            }
        }

        String[] tiposInsumo = {"Botón", "Cierre", "Etiqueta", "Hilo", "Broche"};
        for (String tipoInsumo : tiposInsumo) {
            int unidades = calcularUnidadesInsumo(pedido, tipoInsumo, prendaManager, paqueteManager);
            int stock = 0;
            for (int i = 0; i < insumoManager.getContadorInsumos(); i++) {
                if (insumoManager.getInsumos()[i].getTipo().equals(tipoInsumo)) {
                    stock = stock + insumoManager.getInsumos()[i].getStock();
                }
            }
            if (unidades > stock) {
                errores = errores + "- Faltan " + (unidades - stock) + " unidades de " + tipoInsumo + "\n";
            }
        }
        return errores;
    }

    public String iniciarCorte(Pedido pedido, String usuario, TelaManager telaManager, InsumoManager insumoManager, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        if (!pedido.getEstado().equals("Confirmado")) {
            return "El corte solo se inicia cuando el pedido esta Confirmado.";
        }
        String faltantes = validarMateriales(pedido, telaManager, insumoManager, prendaManager, paqueteManager);
        if (!faltantes.isEmpty()) {
            return "No hay material suficiente para cortar:\n" + faltantes;
        }
        descontarMateriales(pedido, telaManager, insumoManager, prendaManager, paqueteManager);
        return pedido.iniciarCorte(usuario);
    }

    public void descontarMateriales(Pedido pedido, TelaManager telaManager, InsumoManager insumoManager, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        double metrosUsados = 0;
        for (int i = 0; i < telaManager.getContadorTelas(); i++) {
            Tela tela = telaManager.getTelas()[i];
            double metros = calcularMetrosTela(pedido, tela, prendaManager, paqueteManager);
            tela.setMetrosStock(Math.round((tela.getMetrosStock() - metros) * 100) / 100.0);
            metrosUsados = metrosUsados + metros;
        }
        pedido.setMetrosTela(Math.round(metrosUsados * 100) / 100.0);

        String[] tiposInsumo = {"Botón", "Cierre", "Etiqueta", "Hilo", "Broche"};
        for (String tipoInsumo : tiposInsumo) {
            int unidades = calcularUnidadesInsumo(pedido, tipoInsumo, prendaManager, paqueteManager);
            for (int i = 0; i < insumoManager.getContadorInsumos() && unidades > 0; i++) {
                Insumo insumo = insumoManager.getInsumos()[i];
                if (insumo.getTipo().equals(tipoInsumo)) {
                    int usadas = Math.min(unidades, insumo.getStock());
                    insumo.setStock(insumo.getStock() - usadas);
                    unidades = unidades - usadas;
                }
            }
        }
    }

    public int contarDiasHabiles(LocalDate desde, LocalDate hasta) {
        int dias = 0;
        LocalDate dia = desde.plusDays(1);
        while (!dia.isAfter(hasta)) {
            if (dia.getDayOfWeek() != DayOfWeek.SATURDAY && dia.getDayOfWeek() != DayOfWeek.SUNDAY) {
                dias++;
            }
            dia = dia.plusDays(1);
        }
        return dias;
    }

    public int calcularPrendasComprometidas(LocalDate hasta) {
        int total = 0;
        for (int i = 0; i < contadorPedidos; i++) {
            if (pedidos[i].ocupaCapacidad() && !pedidos[i].getFechaEntrega().isAfter(hasta)) {
                total = total + pedidos[i].calcularTotalPrendas();
            }
        }
        return total;
    }

    private double calcularMetrosTela(Pedido pedido, Tela tela, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        double metros = 0;
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido detalle = pedido.getDetalles()[i];
            if (detalle.getTela() == tela) {
                metros = metros + detalle.calcularMetrosTela();
            }
        }
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            Paquete paquete = paqueteManager.obtenerPaquetePorCodigo(pedido.getExtras()[i].getCodigo());
            if (paquete == null) {
                continue;
            }
            for (int j = 0; j < paquete.getContadorItems(); j++) {
                ItemPaquete item = paquete.getItems()[j];
                Prenda prenda = prendaManager.obtenerPrendaPorCodigo(item.getCodigo());
                if (prenda != null && prenda.getTela() == tela) {
                    metros = metros + prenda.getConsumoTela("M") * item.getCantidad() * pedido.getExtras()[i].getCantidad() * 1.05;
                }
            }
        }
        return metros;
    }

    private int calcularUnidadesInsumo(Pedido pedido, String tipoInsumo, PrendaManager prendaManager, PaqueteManager paqueteManager) {
        int unidades = 0;
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido detalle = pedido.getDetalles()[i];
            if (necesitaInsumo(detalle.getPrenda(), tipoInsumo)) {
                unidades = unidades + detalle.getCantidad();
            }
        }
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            Paquete paquete = paqueteManager.obtenerPaquetePorCodigo(pedido.getExtras()[i].getCodigo());
            if (paquete == null) {
                continue;
            }
            for (int j = 0; j < paquete.getContadorItems(); j++) {
                ItemPaquete item = paquete.getItems()[j];
                Prenda prenda = prendaManager.obtenerPrendaPorCodigo(item.getCodigo());
                if (prenda != null && necesitaInsumo(prenda, tipoInsumo)) {
                    unidades = unidades + item.getCantidad() * pedido.getExtras()[i].getCantidad();
                }
            }
        }
        return unidades;
    }

    private boolean necesitaInsumo(Prenda prenda, String tipoInsumo) {
        for (String requerido : prenda.getInsumosRequeridos()) {
            if (requerido.equals(tipoInsumo)) {
                return true;
            }
        }
        return false;
    }
}
