package proyectotextil.paquete;

import java.util.UUID;

public class Paquete {

    private final UUID codigo;
    private String nombre;
    private double precioPromocional;
    private int contadorItems;
    private ItemPaquete[] items;

    public Paquete(String nombre, double precioPromocional) {
        this.codigo = UUID.randomUUID();
        this.nombre = nombre;
        this.precioPromocional = precioPromocional;
        this.contadorItems = 0;
        this.items = new ItemPaquete[20];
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

    public double getPrecioPromocional() {
        return precioPromocional;
    }

    public void setPrecioPromocional(double precioPromocional) {
        this.precioPromocional = precioPromocional;
    }

    public int getContadorItems() {
        return contadorItems;
    }

    public void setContadorItems(int contadorItems) {
        this.contadorItems = contadorItems;
    }

    public ItemPaquete[] getItems() {
        return items;
    }

    public void setItems(ItemPaquete[] items) {
        this.items = items;
    }

    public ItemPaquete agregarItem(ItemPaquete item) {
        if (contadorItems >= items.length) {
            System.out.println("El paquete ya no tiene espacio para mas items");
            return null;
        }
        items[contadorItems] = item;
        contadorItems++;
        return item;
    }

    public Boolean removerItemPorIndice(int indice) {
        if (indice < 0 || indice >= contadorItems) {
            return false;
        }
        for (int i = indice; i < contadorItems - 1; i++) {
            items[i] = items[i + 1];
        }

        items[contadorItems - 1] = null;
        contadorItems--;
        return true;
    }

    public double calcularPrecioNormal() {
        double suma = 0;
        for (int i = 0; i < contadorItems; i++) {
            suma = suma + items[i].calcularPrecioNormal();
        }
        return suma;
    }
    
    

}
