package proyectotextil.prendas.impl;

import proyectotextil.prendas.Prenda;
import proyectotextil.tela.Tela;

public class Polo extends Prenda {

    public Polo(String nombre, Tela tela, String tipo, double consumoS, double consumoM, double consumoL, double consumoXL, int minutosConfeccion, double precioVenta, double costoCostura) {
        super(nombre, tela, tipo, consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura);
    }

    @Override
    public double calcularCostoProduccion(String talla) {
        return getCostoTela(talla) + getCostoCostura();
    }

    @Override
    public String describirCosto() {
        return "Polo: tela + costura";
    }

    @Override
    public String[] getInsumosRequeridos() {
        String[] insumos = {"Hilo", "Etiqueta"};
        return insumos;
    }
    
    
}
