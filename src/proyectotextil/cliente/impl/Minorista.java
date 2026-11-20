package proyectotextil.cliente.impl;

import proyectotextil.cliente.Cliente;

public class Minorista extends Cliente {

    public Minorista(String DNI_RUC, String nombre, String numero, String correo, String direccion, String tipo) {
        super(DNI_RUC, nombre, numero, correo, direccion, tipo);
    }

    @Override
    public double calcularDescuento() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
    
}
