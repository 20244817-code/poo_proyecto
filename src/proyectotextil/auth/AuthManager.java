package proyectotextil.auth;

import proyectotextil.empleado.Empleado;
import proyectotextil.empleado.EmpleadoManager;

public class AuthManager {

    private EmpleadoManager empleadoManager;

    public AuthManager(EmpleadoManager empleadoManager) {
        this.empleadoManager = empleadoManager;
    }

    public boolean validatePassword(String username, String password) {
        Empleado empleado = empleadoManager.obtenerEmpleadoPorUsuario(username);

        if (empleado == null) {
            System.out.println("ERROR: No existe ninguna persona con este usuario.");
            return false;
        }

        return empleado.getContrasenia().equals(password);
    }
}
