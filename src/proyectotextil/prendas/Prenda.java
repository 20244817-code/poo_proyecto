package proyectotextil.prendas;

import java.util.UUID;
import proyectotextil.tela.Tela;

public abstract class Prenda {

    private final UUID codigo;
    private String nombre;
    private String tipo;
    private Tela tela;
    private double consumoS;
    private double consumoM;
    private double consumoL;
    private double consumoXL;
    private int minutosConfeccion;
    private double precioVenta;
    private double costoCostura;
    private boolean activo;

    public Prenda(String nombre, Tela tela, String tipo, double consumoS, double consumoM, double consumoL, double consumoXL, int minutosConfeccion, double precioVenta, double costoCostura) {
        this.codigo = UUID.randomUUID();
        this.nombre = nombre;
        this.tela = tela;
        this.tipo = tipo;
        this.consumoS = consumoS;
        this.consumoM = consumoM;
        this.consumoL = consumoL;
        this.consumoXL = consumoXL;
        this.minutosConfeccion = minutosConfeccion;
        this.precioVenta = precioVenta;
        this.costoCostura = costoCostura;
        this.activo = true;
    }

    public abstract double calcularCostoProduccion(String talla);

    public abstract String describirCosto();

    public abstract String[] getInsumosRequeridos();

    public double getConsumoTela(String talla) {
        switch (talla) {
            case "S":
                return consumoS;
            case "M":
                return consumoM;
            case "L":
                return consumoL;
            case "XL":
                return consumoXL;
            default:
                return 0;
        }
    }

    public double getCostoTela(String talla) {
        return getConsumoTela(talla) * tela.getCostoPorMetro();
    }

    public boolean puedeIncluirseEnPedido() {
        return activo;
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

    public Tela getTela() {
        return tela;
    }

    public void setTela(Tela tela) {
        this.tela = tela;
    }

    public double getConsumoS() {
        return consumoS;
    }

    public void setConsumoS(double consumoS) {
        this.consumoS = consumoS;
    }

    public double getConsumoM() {
        return consumoM;
    }

    public void setConsumoM(double consumoM) {
        this.consumoM = consumoM;
    }

    public double getConsumoL() {
        return consumoL;
    }

    public void setConsumoL(double consumoL) {
        this.consumoL = consumoL;
    }

    public double getConsumoXL() {
        return consumoXL;
    }

    public void setConsumoXL(double consumoXL) {
        this.consumoXL = consumoXL;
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

    public double getCostoCostura() {
        return costoCostura;
    }

    public void setCostoCostura(double costoCostura) {
        this.costoCostura = costoCostura;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

}
