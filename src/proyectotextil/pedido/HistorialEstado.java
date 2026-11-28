package proyectotextil.pedido;

import java.time.LocalDateTime;

public class HistorialEstado {

    private LocalDateTime fechaHora;
    private String estado;
    private String detalle;
    private String usuario;

    public HistorialEstado(LocalDateTime fechaHora, String estado, String detalle, String usuario) {
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.detalle = detalle;
        this.usuario = usuario;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    

}
