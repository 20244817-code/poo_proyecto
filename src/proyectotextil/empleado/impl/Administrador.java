package proyectotextil.empleado.impl;

import proyectotextil.empleado.Empleado;

public class Administrador extends Empleado {

    public Administrador(String DNI, String nombres, String apellidos, String usuario, String contrasenia, String rol) {
        super(DNI, nombres, apellidos, usuario, contrasenia, rol);
    }

    @Override
    public boolean puedeGestionarPersonal() {
        return true;
    }

    @Override
    public boolean puedeGestionarCatalogo() {
        return true;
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
        return true;
    }

    @Override
    public boolean puedeVerReportes() {
        return true;
    }

}
