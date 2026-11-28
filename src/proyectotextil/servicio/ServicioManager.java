package proyectotextil.servicio;

import java.util.UUID;

public class ServicioManager {

    private int contadorServicios;
    private Servicio[] servicios;

    public ServicioManager() {
        this.contadorServicios = 0;
        this.servicios = new Servicio[20];
    }

    public Servicio agregarServicio(Servicio servicio) {
        if (obtenerServicioPorCodigo(servicio.getCodigo()) != null) {
            System.out.println("!Este servicio ya existe!");
            return null;
        }
        if (contadorServicios >= servicios.length) {
            System.out.println("La lista de servicios esta llena");
            return null;
        }
        servicios[contadorServicios] = servicio;
        contadorServicios++;
        return servicio;
    }

    public int getContadorServicios() {
        return contadorServicios;
    }

    public void setContadorServicios(int contadorServicios) {
        this.contadorServicios = contadorServicios;
    }

    public Servicio[] getServicios() {
        return servicios;
    }

    public void setServicios(Servicio[] servicios) {
        this.servicios = servicios;
    }
    
    

    public Boolean modificarServicioPorCodigo(UUID codigo, Servicio servicioModificado) {
        int indice = obtenerIndicePorCodigo(codigo);

        if (indice == -1) {
            return false;

        }

        servicios[indice].setNombre(servicioModificado.getNombre());
        servicios[indice].setDescripcion(servicioModificado.getDescripcion());
        servicios[indice].setPrecioPorPrenda(servicioModificado.getPrecioPorPrenda());
        servicios[indice].setCostoPorPrenda(servicioModificado.getCostoPorPrenda());
        return true;
    }

    public Boolean removerServicioPorCodigo(UUID codigo) {
        Servicio servicio = obtenerServicioPorCodigo(codigo);
        if (servicio != null) {
            int indice = obtenerIndicePorCodigo(codigo);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorServicios; i++) {
            if (servicios[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Servicio obtenerServicioPorCodigo(UUID codigo) {
        for (int i = 0; i < contadorServicios; i++) {
            if (servicios[i].getCodigo().equals(codigo)) {
                return servicios[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorServicios - 1; i++) {
            servicios[i] = servicios[i + 1];
        }

        servicios[contadorServicios - 1] = null;
        contadorServicios--;
    }
}
