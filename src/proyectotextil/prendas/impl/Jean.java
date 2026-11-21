package proyectotextil.prendas.impl;

import proyectotextil.prendas.Prenda;
import proyectotextil.tela.Tela;

public class Jean extends Prenda {

    private double costoLavado;

    public Jean(String nombre, Tela tela, String tipo, double consumoS, double consumoM, double consumoL, double consumoXL, int minutosConfeccion, double precioVenta, double costoCostura, double costoLavado) {
        super(nombre, tela, tipo, consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura);
        this.costoLavado = costoLavado;
    }

    @Override
    public double calcularCostoProduccion(String talla) {
        return getCostoTela(talla) + getCostoCostura() + costoLavado;
    }

    @Override
    public String describirCosto() {
        return "Jean: tela + costura + lavado";
    }

    @Override
    public String[] getInsumosRequeridos() {
        String[] insumos = {"Hilo", "Etiqueta", "Botón", "Cierre"};
        return insumos;
    }

    public double getCostoLavado() {
        return costoLavado;
    }

    public void setCostoLavado(double costoLavado) {
        this.costoLavado = costoLavado;
    }
    
    
}
