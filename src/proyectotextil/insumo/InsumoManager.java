package proyectotextil.insumo;

import java.util.UUID;

public class InsumoManager {

    private int contadorInsumos;
    private Insumo[] insumos;

    public InsumoManager() {
        this.contadorInsumos = 0;
        this.insumos = new Insumo[20];
    }

    public Insumo agregarInsumo(Insumo insumo) {
        if (obtenerInsumoPorCodigo(insumo.getCodigo()) != null) {
            System.out.println("!Este insumo ya existe!");
            return null;
        }
        if (contadorInsumos >= insumos.length) {
            System.out.println("La lista de insumos esta llena");
            return null;
        }
        insumos[contadorInsumos] = insumo;
        contadorInsumos++;
        return insumo;
    }

    public int getContadorInsumos() {
        return contadorInsumos;
    }

    public void setContadorInsumos(int contadorInsumos) {
        this.contadorInsumos = contadorInsumos;
    }

    public Insumo[] getInsumos() {
        return insumos;
    }

    public void setInsumos(Insumo[] insumos) {
        this.insumos = insumos;
    }
    
    

    public Boolean modificarInsumoPorCodigo(UUID codigo, Insumo insumoModificado) {
        int indice = obtenerIndicePorCodigo(codigo);

        if (indice == -1) {
            return false;

        }

        insumos[indice].setTipo(insumoModificado.getTipo());
        insumos[indice].setNombre(insumoModificado.getNombre());
        insumos[indice].setStock(insumoModificado.getStock());
        insumos[indice].setStockMinimo(insumoModificado.getStockMinimo());
        return true;
    }

    public Boolean removerInsumoPorCodigo(UUID codigo) {
        Insumo insumo = obtenerInsumoPorCodigo(codigo);
        if (insumo != null) {
            int indice = obtenerIndicePorCodigo(codigo);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorInsumos; i++) {
            if (insumos[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Insumo obtenerInsumoPorCodigo(UUID codigo) {
        for (int i = 0; i < contadorInsumos; i++) {
            if (insumos[i].getCodigo().equals(codigo)) {
                return insumos[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorInsumos - 1; i++) {
            insumos[i] = insumos[i + 1];
        }

        insumos[contadorInsumos - 1] = null;
        contadorInsumos--;
    }
}
