package proyectotextil.comprobante;

public class ComprobanteManager {

    private int contadorComprobantes;
    private Comprobante[] comprobantes;
    private int ultimoNumero;

    public ComprobanteManager() {
        this.contadorComprobantes = 0;
        this.comprobantes = new Comprobante[50];
        this.ultimoNumero = 0;
    }

    public Comprobante agregarComprobante(Comprobante comprobante) {
        if (contadorComprobantes >= comprobantes.length) {
            System.out.println("La lista de comprobantes esta llena");
            return null;
        }
        ultimoNumero++;
        comprobante.setNumero(ultimoNumero);
        comprobantes[contadorComprobantes] = comprobante;
        contadorComprobantes++;
        return comprobante;
    }

    public int getContadorComprobantes() {
        return contadorComprobantes;
    }

    public Comprobante[] getComprobantes() {
        return comprobantes;
    }
}