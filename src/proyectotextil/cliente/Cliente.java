package proyectotextil.cliente;

public abstract class Cliente {

    private String DNI_RUC;
    private String nombre;
    private String razonSocial;
    private String numero;
    private String correo;
    private String direccion;
    private String tipo;

    public Cliente(String DNI_RUC, String nombre, String razonSocial, String numero, String correo, String direccion, String tipo) {
        this.DNI_RUC = DNI_RUC;
        this.nombre = nombre;
        this.razonSocial = razonSocial;
        this.numero = numero;
        this.correo = correo;
        this.direccion = direccion;
        this.tipo = tipo;
    }

    public String getDNI_RUC() {
        return DNI_RUC;
    }

    public void setDNI_RUC(String DNI_RUC) {
        this.DNI_RUC = DNI_RUC;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    
    
    public abstract double calcularDescuento();

}
