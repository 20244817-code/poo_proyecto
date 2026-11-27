package proyectotextil.empleado;

public interface Permisos {

    boolean puedeGestionarPersonal();

    boolean puedeGestionarCatalogo();

    boolean puedeGestionarClientes();

    boolean puedeGestionarPedidos();

    boolean puedeRegistrarProduccion();

    boolean puedeVerReportes();
}
