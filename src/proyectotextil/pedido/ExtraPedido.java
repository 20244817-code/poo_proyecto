package proyectotextil.pedido;

import java.util.UUID;

public class ExtraPedido {

    private String tipo;
    private UUID codigo;
    private String nombre;
    private int cantidad;
    private double precioUnitario;
    private int prendasPorUnidad;
    private boolean incluyeAcabado;

    public ExtraPedido(String tipo, UUID codigo, String nombre, int cantidad, double precioUnitario, int prendasPorUnidad, boolean incluyeAcabado) {
        this.tipo = tipo;
        this.codigo = codigo;
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.prendasPorUnidad = prendasPorUnidad;
        this.incluyeAcabado = incluyeAcabado;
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

    public int getPrendasPorUnidad() {
        return prendasPorUnidad;
    }

    public void setPrendasPorUnidad(int prendasPorUnidad) {
        this.prendasPorUnidad = prendasPorUnidad;
    }

    public boolean isIncluyeAcabado() {
        return incluyeAcabado;
    }

    public void setIncluyeAcabado(boolean incluyeAcabado) {
        this.incluyeAcabado = incluyeAcabado;
    }

    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }
    
    

}
