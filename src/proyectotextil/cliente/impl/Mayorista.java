package proyectotextil.cliente.impl;

import proyectotextil.cliente.Cliente;

public class Mayorista extends Cliente {

    public Mayorista(String DNI_RUC, String nombre, String razonSocial, String numero, String correo, String direccion, String tipo) {
        super(DNI_RUC, nombre, razonSocial, numero, correo, direccion, tipo);
    }

    @Override
    public double calcularDescuento() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    
    
}
