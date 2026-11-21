package proyectotextil.paquete;

import java.util.UUID;

public class PaqueteManager {

    private int contadorPaquetes;
    private Paquete[] paquetes;

    public PaqueteManager() {
        this.contadorPaquetes = 0;
        this.paquetes = new Paquete[20];
    }

    public Paquete agregarPaquete(Paquete paquete) {
        if (obtenerPaquetePorCodigo(paquete.getCodigo()) != null) {
            System.out.println("!Este paquete ya existe!");
            return null;
        }
        if (contadorPaquetes >= paquetes.length) {
            System.out.println("La lista de paquetes esta llena");
            return null;
        }
        paquetes[contadorPaquetes] = paquete;
        contadorPaquetes++;
        return paquete;
    }

    public int getContadorPaquetes() {
        return contadorPaquetes;
    }

    public void setContadorPaquetes(int contadorPaquetes) {
        this.contadorPaquetes = contadorPaquetes;
    }

    public Paquete[] getPaquetes() {
        return paquetes;
    }

    public void setPaquetes(Paquete[] paquetes) {
        this.paquetes = paquetes;
    }
    
    

    public Boolean modificarPaquetePorCodigo(UUID codigo, Paquete paqueteModificado) {
        int indice = obtenerIndicePorCodigo(codigo);

        if (indice == -1) {
            return false;

        }

        paquetes[indice].setNombre(paqueteModificado.getNombre());
        paquetes[indice].setPrecioPromocional(paqueteModificado.getPrecioPromocional());
        paquetes[indice].setItems(paqueteModificado.getItems());
        paquetes[indice].setContadorItems(paqueteModificado.getContadorItems());
        return true;
    }

    public Boolean removerPaquetePorCodigo(UUID codigo) {
        Paquete paquete = obtenerPaquetePorCodigo(codigo);
        if (paquete != null) {
            int indice = obtenerIndicePorCodigo(codigo);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorPaquetes; i++) {
            if (paquetes[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Paquete obtenerPaquetePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorPaquetes; i++) {
            if (paquetes[i].getCodigo().equals(codigo)) {
                return paquetes[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorPaquetes - 1; i++) {
            paquetes[i] = paquetes[i + 1];
        }

        paquetes[contadorPaquetes - 1] = null;
        contadorPaquetes--;
    }
}
