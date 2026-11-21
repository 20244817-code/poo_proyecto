package proyectotextil.paquete;

import java.util.UUID;

public class ItemPaquete {

    private String tipo;
    private UUID codigo;
    private String nombre;
    private int cantidad;
    private double precioUnitario;

    public ItemPaquete(String tipo, UUID codigo, String nombre, int cantidad, double precioUnitario) {
        this.tipo = tipo;
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public UUID getCodigo() {
        return codigo;
    }

    public void setCodigo(UUID codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double calcularPrecioNormal() {
        return cantidad * precioUnitario;
    }

    
    
}
