package proyectotextil.cliente.impl;

import proyectotextil.cliente.Cliente;

public class Mayorista extends Cliente {

    public Mayorista(String DNI_RUC, String nombre, String numero, String correo, String direccion, String tipo) {
        super(DNI_RUC, nombre, numero, correo, direccion, tipo);
    }

    @Override
    public double calcularDescuento(int totalPrendas) {
        if (totalPrendas >= 200) {
            return 0.10;
        }
        return 0;
    }
    
    
}
