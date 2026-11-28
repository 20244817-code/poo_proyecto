package proyectotextil.prendas.impl;

import proyectotextil.prendas.Prenda;
import proyectotextil.tela.Tela;

public class Casaca extends Prenda {

    private double costoForro;
    private double costoCierres;
    private double costoBroches;

    public Casaca(String nombre, Tela tela, String tipo, double consumoS, double consumoM, double consumoL, double consumoXL, int minutosConfeccion, double precioVenta, double costoCostura, double costoForro, double costoCierres, double costoBroches) {
        super(nombre, tela, tipo, consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura);
        this.costoForro = costoForro;
        this.costoCierres = costoCierres;
        this.costoBroches = costoBroches;
    }

    @Override
    public double calcularCostoProduccion(String talla) {
        return getCostoTela(talla) + getCostoCostura() + costoForro + costoCierres + costoBroches;
    }

    @Override
    public String describirCosto() {
        return "Casaca: tela + costura + forro + avios";
    }

    @Override
    public String[] getInsumosRequeridos() {
        String[] insumos = {"Hilo", "Etiqueta", "Cierre", "Broche"};
        return insumos;
    }

    public double getCostoForro() {
        return costoForro;
    }

    public void setCostoForro(double costoForro) {
        this.costoForro = costoForro;
    }

    public double getCostoCierres() {
        return costoCierres;
    }

    public void setCostoCierres(double costoCierres) {
        this.costoCierres = costoCierres;
    }

    public double getCostoBroches() {
        return costoBroches;
    }

    public void setCostoBroches(double costoBroches) {
        this.costoBroches = costoBroches;
    }
    
    
}
