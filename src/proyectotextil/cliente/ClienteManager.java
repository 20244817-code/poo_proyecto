package proyectotextil.cliente;


public class ClienteManager {

    private int contadorCliente;
    private Cliente[] clientes;

    public ClienteManager() {
        this.contadorCliente = 0;
        this.clientes = new Cliente[10];
    }

    public int getContadorCliente() {
        return contadorCliente;
    }

    public void setContadorCliente(int contadorCliente) {
        this.contadorCliente = contadorCliente;
    }

    public Cliente[] getClientes() {
        return clientes;
    }

    public void setClientes(Cliente[] clientes) {
        this.clientes = clientes;
    }

    
    
    public Cliente agregarCliente(Cliente cliente) {
        if (obtenerClientePorDNI_RUC(cliente.getDNI_RUC()) != null) {
            System.out.println("!Este cliente ya existe! Dos usuarios no pueden tener el mismo DNI o RUC");
            return null;
        }
        if (contadorCliente >= clientes.length) {
            System.out.println("La lista de clientes est\u00e1 llena");
            return null;
        }
        clientes[contadorCliente] = cliente;
        contadorCliente++;
        return cliente;
    }

    public Boolean modificarClientePorDNI(String DNI, Cliente clienteModificado) {
        int indice = obtenerIndicePorDNI_RUC(DNI);

        if (indice == -1) {
            return false;

        }

        Cliente clientePorDNI = obtenerClientePorDNI_RUC(clienteModificado.getDNI_RUC());

        if ((clientePorDNI != null && clientePorDNI != clientes[indice])) {
            System.out.println("¡Ya existe otro cliente con ese DNI o Usuario!");
            return false;
        }

        clientes[indice] = clienteModificado;
        return true;
    }

    public Boolean removerClientePorDNI_RUC(String DNI_RUC) {
        Cliente cliente = obtenerClientePorDNI_RUC(DNI_RUC);
        if (cliente != null) {
            int indice = obtenerIndicePorDNI_RUC(DNI_RUC);
            removerPorIndiceEnLista(indice);
            return true;
        }
        return false;
    }

    public int obtenerIndicePorDNI_RUC(String DNI_RUC) {
        for (int i = 0; i < contadorCliente; i++) {
            if (clientes[i].getDNI_RUC().equalsIgnoreCase(DNI_RUC)) {
                return i;
            }
        }
        return -1;
    }

    public Cliente obtenerClientePorDNI_RUC(String DNI_RUC) {
        for (int i = 0; i < contadorCliente; i++) {
            if (clientes[i].getDNI_RUC().equalsIgnoreCase(DNI_RUC)) {
                return clientes[i];
            }
        }
        return null;
    }

    private void removerPorIndiceEnLista(int indice) {
        for (int i = indice; i < contadorCliente - 1; i++) {
            clientes[i] = clientes[i + 1];
        }

        clientes[contadorCliente - 1] = null;
        contadorCliente--;
    }
}
