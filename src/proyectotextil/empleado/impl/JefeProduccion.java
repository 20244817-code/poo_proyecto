package proyectotextil.empleado.impl;

import proyectotextil.empleado.Empleado;

public class JefeProduccion extends Empleado {

    public JefeProduccion(String DNI, String nombres, String apellidos, String usuario, String contrasenia, String rol) {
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
        return false;
    }

    @Override
    public boolean puedeGestionarPedidos() {
        return false;
    }

    @Override
    public boolean puedeRegistrarProduccion() {
        return true;
    }

    @Override
    public boolean puedeVerReportes() {
        return false;
    }

}
