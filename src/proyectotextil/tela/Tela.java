package proyectotextil.tela;

import java.util.UUID;

public class Tela {

    private final UUID codigo;
    private String tipo;
    private String color;
    private double metrosStock;
    private double metrosMinimo;
    private double costoPorMetro;

    public Tela(String tipo, String color, double metrosStock, double metrosMinimo, double costoPorMetro) {
        this.codigo = UUID.randomUUID();
        this.tipo = tipo;
        this.color = color;
        this.metrosStock = metrosStock;
        this.metrosMinimo = metrosMinimo;
        this.costoPorMetro = costoPorMetro;
    }

    public UUID getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getMetrosStock() {
        return metrosStock;
    }

    public void setMetrosStock(double metrosStock) {
        this.metrosStock = metrosStock;
    }

    public double getMetrosMinimo() {
        return metrosMinimo;
    }

    public void setMetrosMinimo(double metrosMinimo) {
        this.metrosMinimo = metrosMinimo;
    }

    public double getCostoPorMetro() {
        return costoPorMetro;
    }

    public void setCostoPorMetro(double costoPorMetro) {
        this.costoPorMetro = costoPorMetro;
    }

    public boolean estaBajoStockMinimo() {
        return metrosStock < metrosMinimo;
    }

    
    
}
