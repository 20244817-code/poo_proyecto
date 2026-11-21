package proyectotextil.servicio;

import java.util.UUID;

public class Servicio {

    private final UUID codigo;
    private String nombre;
    private String descripcion;
    private double precioPorPrenda;
    private double costoPorPrenda;

    public Servicio(String nombre, String descripcion, double precioPorPrenda, double costoPorPrenda) {
        this.codigo = UUID.randomUUID();
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioPorPrenda = precioPorPrenda;
        this.costoPorPrenda = costoPorPrenda;
    }

    public UUID getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioPorPrenda() {
        return precioPorPrenda;
    }

    public void setPrecioPorPrenda(double precioPorPrenda) {
        this.precioPorPrenda = precioPorPrenda;
    }

    public double getCostoPorPrenda() {
        return costoPorPrenda;
    }

    public void setCostoPorPrenda(double costoPorPrenda) {
        this.costoPorPrenda = costoPorPrenda;
    }

    
    
}
