package proyectotextil.comprobante;

public class ComprobanteManager {

    private int contador;
    private Comprobante[] lista;
    private int ultimo;

    public ComprobanteManager() {
        this.contador = 0;
        this.lista = new Comprobante[50];
        this.ultimo = 0;
    } 
 
    public Comprobante agregar(Comprobante c) {
        if (contador >= lista.length) {
            System.out.println("La lista de comprobantes esta llena");
            return null;
        }
        ultimo++;
        c.setNumero(ultimo);
        lista[contador] = c;
        contador++; 
        return c; 
    }

    public int getContador() {
        return contador;
    }

    public Comprobante[] getLista() {
        return lista;
    } 
}