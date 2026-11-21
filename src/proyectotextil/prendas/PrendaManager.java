package proyectotextil.prendas;

import java.util.UUID;
import proyectotextil.prendas.impl.Casaca;
import proyectotextil.prendas.impl.Jean;

public class PrendaManager {

    private int contadorPrendas;
    private Prenda[] prendas;

    public PrendaManager() {
        this.contadorPrendas = 0;
        this.prendas = new Prenda[20];
    }

    public Prenda agregarPrenda(Prenda prenda) {
        if (obtenerPrendaPorCodigo(prenda.getCodigo()) != null) {
            System.out.println("!Este modelo ya existe!");
            return null;
        }
        if (contadorPrendas >= prendas.length) {
            System.out.println("La lista de prendas esta llena");
            return null;
        }
        prendas[contadorPrendas] = prenda;
        contadorPrendas++;
        return prenda;
    }

    public int getContadorPrendas() {
        return contadorPrendas;
    }

    public void setContadorPrendas(int contadorPrendas) {
        this.contadorPrendas = contadorPrendas;
    }

    public Prenda[] getPrendas() {
        return prendas;
    }

    public void setPrendas(Prenda[] prendas) {
        this.prendas = prendas;
    }
    
    

    public Boolean modificarPrendaPorCodigo(UUID codigo, Prenda prendaModificada) {
        int indice = obtenerIndicePorCodigo(codigo);

        if (indice == -1) {
            return false;

        }

        if (!prendas[indice].getTipo().equals(prendaModificada.getTipo())) {
            System.out.println("¡No se puede cambiar el tipo de un modelo!");
            return false;
        }

        prendas[indice].setNombre(prendaModificada.getNombre());
        prendas[indice].setTela(prendaModificada.getTela());
        prendas[indice].setConsumoS(prendaModificada.getConsumoS());
        prendas[indice].setConsumoM(prendaModificada.getConsumoM());
        prendas[indice].setConsumoL(prendaModificada.getConsumoL());
        prendas[indice].setConsumoXL(prendaModificada.getConsumoXL());
        prendas[indice].setMinutosConfeccion(prendaModificada.getMinutosConfeccion());
        prendas[indice].setPrecioVenta(prendaModificada.getPrecioVenta());
        prendas[indice].setCostoCostura(prendaModificada.getCostoCostura());
        prendas[indice].setActivo(prendaModificada.isActivo());

        if (prendas[indice] instanceof Jean) {
            ((Jean) prendas[indice]).setCostoLavado(((Jean) prendaModificada).getCostoLavado());
        }
        if (prendas[indice] instanceof Casaca) {
            ((Casaca) prendas[indice]).setCostoForro(((Casaca) prendaModificada).getCostoForro());
            ((Casaca) prendas[indice]).setCostoCierres(((Casaca) prendaModificada).getCostoCierres());
            ((Casaca) prendas[indice]).setCostoBroches(((Casaca) prendaModificada).getCostoBroches());
        }
        return true;
    }

    public Boolean removerPrendaPorCodigo(UUID codigo) {
        Prenda prenda = obtenerPrendaPorCodigo(codigo);
        if (prenda != null) {
            int indice = obtenerIndicePorCodigo(codigo);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorPrendas; i++) {
            if (prendas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Prenda obtenerPrendaPorCodigo(UUID codigo) {
        for (int i = 0; i < contadorPrendas; i++) {
            if (prendas[i].getCodigo().equals(codigo)) {
                return prendas[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorPrendas - 1; i++) {
            prendas[i] = prendas[i + 1];
        }

        prendas[contadorPrendas - 1] = null;
        contadorPrendas--;
    }
}
