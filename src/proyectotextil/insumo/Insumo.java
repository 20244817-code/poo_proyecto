package proyectotextil.insumo;

import java.util.UUID;
import proyectotextil.inventario.Inventariable;

public class Insumo implements Inventariable {

    private final UUID codigo;
    private String tipo;
    private String nombre;
    private int stock;
    private int stockMinimo;

    public Insumo(String tipo, String nombre, int stock, int stockMinimo) {
        this.codigo = UUID.randomUUID();
        this.tipo = tipo;
        this.nombre = nombre;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    public UUID getCodigo() {
        return codigo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public int getStockMinimo() {
        return stockMinimo;
    }

    public void setStockMinimo(int stockMinimo) {
        this.stockMinimo = stockMinimo;
    }

    @Override
    public String getDescripcion() {
        return nombre;
    }

    @Override
    public String describirStock() {
        return String.valueOf(stock);
    }

    @Override
    public String describirMinimo() {
        return String.valueOf(stockMinimo);
    }

    @Override
    public boolean estaBajoStockMinimo() {
        return stock < stockMinimo;
    }

    
    
}
