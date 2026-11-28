package proyectotextil.empleado;

import java.util.List;

public class EmpleadoManager {

    private int contadorEmpleados;
    private Empleado[] empleados;

    public EmpleadoManager() {
        this.contadorEmpleados = 0;
        this.empleados = new Empleado[10];
    }

    public Empleado agregarEmpleado(Empleado empleado) {
        if (obtenerEmpleadoPorDNI(empleado.getDNI()) != null || obtenerEmpleadoPorUsuario(empleado.getUsuario()) != null) {
            System.out.println("!Este usuario ya existe! Dos usuarios no pueden tener el mismo DNI o Usuario");
            return null;
        }
        if (contadorEmpleados < empleados.length) {
            empleados[contadorEmpleados] = empleado;
            contadorEmpleados++;
            return empleado;
        }
        return null;
    }

    public int getContadorEmpleados() {
        return contadorEmpleados;
    }

    public void setContadorEmpleados(int contadorEmpleados) {
        this.contadorEmpleados = contadorEmpleados;
    }

    public Empleado[] getEmpleados() {
        return empleados;
    }

    public void setEmpleados(Empleado[] empleados) {
        this.empleados = empleados;
    }
    
    

    public Boolean modificarEmpleadoPorDNI(String DNI, Empleado empleadoModificado) {
        int indice = obtenerIndicePorDNI(DNI);

        if (indice == -1) {
            return false;

        }

        Empleado empleadoPorDNI = obtenerEmpleadoPorDNI(empleadoModificado.getDNI());
        Empleado empleadoPorUsuario = obtenerEmpleadoPorUsuario(empleadoModificado.getUsuario());

        if ((empleadoPorDNI != null && empleadoPorDNI != empleados[indice])
                || (empleadoPorUsuario != null && empleadoPorUsuario != empleados[indice])) {
            System.out.println("¡Ya existe otro empleado con ese DNI o Usuario!");
            return false;
        }

        if (empleados[indice].getClass() != empleadoModificado.getClass()) {
            empleados[indice] = empleadoModificado;
            return true;
        }
        empleados[indice].setDNI(empleadoModificado.getDNI());
        empleados[indice].setNombres(empleadoModificado.getNombres());
        empleados[indice].setApellidos(empleadoModificado.getApellidos());
        empleados[indice].setUsuario(empleadoModificado.getUsuario());
        empleados[indice].setContrasenia(empleadoModificado.getContrasenia());
        empleados[indice].setRol(empleadoModificado.getRol());
        return true;
    }

    public Boolean removerEmpleadoPorDNI(String DNI) {
        Empleado empleado = obtenerEmpleadoPorDNI(DNI);
        if (empleado != null) {
            int indice = obtenerIndicePorDNI(DNI);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorDNI(String DNI) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getDNI().equalsIgnoreCase(DNI)) {
                return i;
            }
        }
        return -1;
    }

    public Empleado obtenerEmpleadoPorDNI(String DNI) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getDNI().equalsIgnoreCase(DNI)) {
                return empleados[i];
            }
        }
        return null;
    }

    public Empleado obtenerEmpleadoPorUsuario(String USUARIO) {
        for (int i = 0; i < contadorEmpleados; i++) {
            if (empleados[i].getUsuario().equalsIgnoreCase(USUARIO)) {
                return empleados[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorEmpleados - 1; i++) {
            empleados[i] = empleados[i + 1];
        }

        empleados[contadorEmpleados - 1] = null;
        contadorEmpleados--;
    }
}
