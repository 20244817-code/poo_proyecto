package proyectotextil.tela;

import java.util.UUID;

public class TelaManager {

    private int contadorTelas;
    private Tela[] telas;

    public TelaManager() {
        this.contadorTelas = 0;
        this.telas = new Tela[20];
    }

    public Tela agregarTela(Tela tela) {
        if (obtenerTelaPorCodigo(tela.getCodigo()) != null) {
            System.out.println("!Esta tela ya existe!");
            return null;
        }
        if (contadorTelas >= telas.length) {
            System.out.println("La lista de telas esta llena");
            return null;
        }
        telas[contadorTelas] = tela;
        contadorTelas++;
        return tela;
    }

    public int getContadorTelas() {
        return contadorTelas;
    }

    public void setContadorTelas(int contadorTelas) {
        this.contadorTelas = contadorTelas;
    }

    public Tela[] getTelas() {
        return telas;
    }

    public void setTelas(Tela[] telas) {
        this.telas = telas;
    }
    
    

    public Boolean modificarTelaPorCodigo(UUID codigo, Tela telaModificada) {
        int indice = obtenerIndicePorCodigo(codigo);

        if (indice == -1) {
            return false;

        }

        telas[indice].setTipo(telaModificada.getTipo());
        telas[indice].setColor(telaModificada.getColor());
        telas[indice].setMetrosStock(telaModificada.getMetrosStock());
        telas[indice].setMetrosMinimo(telaModificada.getMetrosMinimo());
        telas[indice].setCostoPorMetro(telaModificada.getCostoPorMetro());
        return true;
    }

    public Boolean removerTelaPorCodigo(UUID codigo) {
        Tela tela = obtenerTelaPorCodigo(codigo);
        if (tela != null) {
            int indice = obtenerIndicePorCodigo(codigo);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorCodigo(UUID codigo) {
        for (int i = 0; i < contadorTelas; i++) {
            if (telas[i].getCodigo().equals(codigo)) {
                return i;
            }
        }
        return -1;
    }

    public Tela obtenerTelaPorCodigo(UUID codigo) {
        for (int i = 0; i < contadorTelas; i++) {
            if (telas[i].getCodigo().equals(codigo)) {
                return telas[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorTelas - 1; i++) {
            telas[i] = telas[i + 1];
        }

        telas[contadorTelas - 1] = null;
        contadorTelas--;
    }
}
