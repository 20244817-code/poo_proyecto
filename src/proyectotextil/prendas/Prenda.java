package proyectotextil.prendas;

import java.util.UUID;

public abstract class Prenda {

    private final UUID codigo;
    private String nombre;
    private String tipo;
    private String tela;
    private String talla;
    private int minutosConfeccion;
    private double precioVenta;
    private boolean activo;

    public Prenda(String nombre, String tela, String tipo, String talla, int minutosConfeccion, double precioVenta) {
        this.codigo = UUID.randomUUID();
        this.nombre = nombre;
        this.tela = tela;
        this.tipo = tipo;
        this.talla = talla;
        this.minutosConfeccion = minutosConfeccion;
        this.precioVenta = precioVenta;
        this.activo = true;
    }

    public abstract double calcularCostoProduccion(String talla);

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

    public String getTela() {
        return tela;
    }

    public void setTela(String tela) {
        this.tela = tela;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public int getMinutosConfeccion() {
        return minutosConfeccion;
    }

    public void setMinutosConfeccion(int minutosConfeccion) {
        this.minutosConfeccion = minutosConfeccion;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
