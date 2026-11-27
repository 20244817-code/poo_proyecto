package proyectotextil.empleado.impl;

import proyectotextil.empleado.Empleado;

public class EjecutivoVentas extends Empleado {

    public EjecutivoVentas(String DNI, String nombres, String apellidos, String usuario, String contrasenia, String rol) {
        super(DNI, nombres, apellidos, usuario, contrasenia, rol);
    }

    @Override
    public boolean puedeGestionarPersonal() {
        return false;
    }

    @Override
    public boolean puedeGestionarCatalogo() {
        return false;
    }

    @Override
    public boolean puedeGestionarClientes() {
        return true;
    }

    @Override
    public boolean puedeGestionarPedidos() {
        return true;
    }

    @Override
    public boolean puedeRegistrarProduccion() {
        return false;
    }

    @Override
    public boolean puedeVerReportes() {
        return false;
    }

}
