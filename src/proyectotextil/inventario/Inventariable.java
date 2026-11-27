package proyectotextil.inventario;

public interface Inventariable {

    String getDescripcion();

    String describirStock();

    String describirMinimo();

    boolean estaBajoStockMinimo();
}
