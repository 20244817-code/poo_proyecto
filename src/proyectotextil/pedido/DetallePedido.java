package proyectotextil.pedido;

import proyectotextil.prendas.Prenda;
import proyectotextil.tela.Tela;

public class DetallePedido {

    private Prenda prenda;
    private Tela tela;
    private String talla;
    private int cantidad;

    public DetallePedido(Prenda prenda, Tela tela, String talla, int cantidad) {
        this.prenda = prenda;
        this.tela = tela;
        this.talla = talla;
        this.cantidad = cantidad;
    }

    public Prenda getPrenda() {
        return prenda;
    }

    public void setPrenda(Prenda prenda) {
        this.prenda = prenda;
    }

    public Tela getTela() {
        return tela;
    }

    public void setTela(Tela tela) {
        this.tela = tela;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double calcularMetrosTela() {
        return prenda.getConsumoTela(talla) * cantidad * 1.05;
    }

    public double calcularSubtotal() {
        return prenda.getPrecioVenta() * cantidad;
    }

    public double calcularCostoProduccion() {
        return prenda.calcularCostoProduccion(talla) * cantidad;
    }
    
    

}
