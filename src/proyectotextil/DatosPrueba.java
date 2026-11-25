package proyectotextil;

import java.time.LocalDate;
import proyectotextil.cliente.Cliente;
import proyectotextil.cliente.ClienteManager;
import proyectotextil.cliente.impl.Institucional;
import proyectotextil.cliente.impl.Mayorista;
import proyectotextil.cliente.impl.Minorista;
import proyectotextil.empleado.Empleado;
import proyectotextil.empleado.EmpleadoManager;
import proyectotextil.empleado.impl.EjecutivoVentas;
import proyectotextil.empleado.impl.JefeProduccion;
import proyectotextil.insumo.Insumo;
import proyectotextil.insumo.InsumoManager;
import proyectotextil.paquete.ItemPaquete;
import proyectotextil.paquete.Paquete;
import proyectotextil.paquete.PaqueteManager;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;
import proyectotextil.pedido.Pedido;
import proyectotextil.pedido.PedidoManager;
import proyectotextil.prendas.Prenda;
import proyectotextil.prendas.PrendaManager;
import proyectotextil.prendas.impl.Casaca;
import proyectotextil.prendas.impl.Jean;
import proyectotextil.prendas.impl.Polo;
import proyectotextil.servicio.Servicio;
import proyectotextil.servicio.ServicioManager;
import proyectotextil.tela.Tela;
import proyectotextil.tela.TelaManager;

public class DatosPrueba {

    private static TelaManager telaManager;
    private static InsumoManager insumoManager;
    private static PrendaManager prendaManager;
    private static PaqueteManager paqueteManager;
    private static PedidoManager pedidoManager;

    public static void cargarEmpleados(EmpleadoManager empleadoManager) {
        empleadoManager.agregarEmpleado(new EjecutivoVentas("45678912", "Ana", "Ruiz", "ana", "1234", "Ejecutivo de Ventas"));
        empleadoManager.agregarEmpleado(new EjecutivoVentas("46781234", "Rosa", "Mamani", "rosa", "1234", "Ejecutivo de Ventas"));
        empleadoManager.agregarEmpleado(new JefeProduccion("44556677", "Luis", "Quispe", "luis", "1234", "Jefe de Produccion"));
    }

    public static void cargarDatos(EmpleadoManager empleadoManager, ClienteManager clienteManager, TelaManager telas, InsumoManager insumos,
            ServicioManager servicioManager, PaqueteManager paquetes, PrendaManager prendas, PedidoManager pedidos) {
        telaManager = telas;
        insumoManager = insumos;
        prendaManager = prendas;
        paqueteManager = paquetes;
        pedidoManager = pedidos;

        Empleado ana = empleadoManager.obtenerEmpleadoPorUsuario("ana");
        Empleado rosa = empleadoManager.obtenerEmpleadoPorUsuario("rosa");
        Empleado luis = empleadoManager.obtenerEmpleadoPorUsuario("luis");

        Tela jerseyNegro = telaManager.agregarTela(new Tela("Jersey Pima", "Negro", 420, 80, 18.50));
        Tela jerseyBlanco = telaManager.agregarTela(new Tela("Jersey Pima", "Blanco", 380, 80, 18.50));
        Tela jerseyAzul = telaManager.agregarTela(new Tela("Jersey Pima", "Azul marino", 65, 80, 18.50));
        Tela pique = telaManager.agregarTela(new Tela("Piqué", "Blanco", 260, 60, 16.90));
        Tela denimIndigo = telaManager.agregarTela(new Tela("Denim 12 oz", "Índigo", 520, 100, 24.00));
        Tela denimNegro = telaManager.agregarTela(new Tela("Denim 12 oz", "Negro", 300, 100, 24.00));
        Tela drill = telaManager.agregarTela(new Tela("Drill", "Beige", 330, 70, 15.50));
        Tela polar = telaManager.agregarTela(new Tela("Polar", "Gris", 45, 60, 14.00));

        insumoManager.agregarInsumo(new Insumo("Hilo", "Hilo poliéster negro", 3000, 400));
        insumoManager.agregarInsumo(new Insumo("Hilo", "Hilo poliéster blanco", 2500, 400));
        insumoManager.agregarInsumo(new Insumo("Etiqueta", "Etiqueta tejida de marca", 1800, 300));
        insumoManager.agregarInsumo(new Insumo("Botón", "Botón metálico para jean", 600, 150));
        insumoManager.agregarInsumo(new Insumo("Cierre", "Cierre YKK metálico", 520, 120));
        insumoManager.agregarInsumo(new Insumo("Broche", "Broche de presión", 140, 150));
        insumoManager.agregarInsumo(new Insumo("Otro", "Bolsa de empaque", 40, 100));

        Servicio estampado = servicioManager.agregarServicio(new Servicio("Estampado en serigrafía", "Estampado a 1 color en pecho o espalda", 2.50, 1.10));
        Servicio bordado = servicioManager.agregarServicio(new Servicio("Bordado de logo", "Bordado de logo de hasta 8 cm", 4.50, 2.20));
        Servicio empaque = servicioManager.agregarServicio(new Servicio("Empaque personalizado", "Bolsa con la etiqueta del cliente", 1.20, 0.50));

        Prenda poloBasico = prendaManager.agregarPrenda(new Polo("Polo Básico Cuello Redondo", jerseyNegro, "Polo", 0.55, 0.60, 0.65, 0.70, 12, 25.00, 3.50));
        Prenda poloPique = prendaManager.agregarPrenda(new Polo("Polo Piqué Institucional", pique, "Polo", 0.65, 0.70, 0.75, 0.80, 15, 32.00, 4.50));
        Prenda jean = prendaManager.agregarPrenda(new Jean("Jean Clásico 5 Bolsillos", denimIndigo, "Jean", 1.10, 1.20, 1.30, 1.40, 35, 75.00, 9.00, 6.50));
        Prenda casacaDrill = prendaManager.agregarPrenda(new Casaca("Casaca Drill Corporativa", drill, "Casaca", 1.60, 1.75, 1.90, 2.05, 50, 120.00, 15.00, 12.00, 4.00, 2.50));
        Prenda casacaPolar = prendaManager.agregarPrenda(new Casaca("Casaca Polar Escolar", polar, "Casaca", 1.40, 1.50, 1.60, 1.70, 40, 85.00, 11.00, 8.00, 3.50, 1.50));
        casacaPolar.setActivo(false);

        Paquete uniforme = new Paquete("Uniforme Escolar Completo", 65.00);
        uniforme.agregarItem(new ItemPaquete("Prenda", poloPique.getCodigo(), poloPique.getNombre(), 2, poloPique.getPrecioVenta()));
        uniforme.agregarItem(new ItemPaquete("Servicio", bordado.getCodigo(), bordado.getNombre(), 2, bordado.getPrecioPorPrenda()));
        paqueteManager.agregarPaquete(uniforme);
        Paquete kit = new Paquete("Kit Corporativo", 150.00);
        kit.agregarItem(new ItemPaquete("Prenda", poloPique.getCodigo(), poloPique.getNombre(), 1, poloPique.getPrecioVenta()));
        kit.agregarItem(new ItemPaquete("Prenda", casacaDrill.getCodigo(), casacaDrill.getNombre(), 1, casacaDrill.getPrecioVenta()));
        kit.agregarItem(new ItemPaquete("Servicio", bordado.getCodigo(), bordado.getNombre(), 2, bordado.getPrecioPorPrenda()));
        paqueteManager.agregarPaquete(kit);

        Cliente rosita = clienteManager.agregarCliente(new Minorista("45871236", "Boutique Rosita", "987654321", "rosita.boutique@gmail.com", "Jr. Gamarra 650, La Victoria", "Minorista"));
        Cliente modaLima = clienteManager.agregarCliente(new Mayorista("20512345678", "Distribuidora Moda Lima S.A.C.", "014785236", "ventas@modalima.pe", "Av. Aviación 1230, La Victoria", "Mayorista"));
        Cliente colegio = clienteManager.agregarCliente(new Institucional("20498765432", "I.E. San Martín de Porres", "014563210", "direccion@iesmp.edu.pe", "Av. Grau 455, Lima", "Institucional"));
        Cliente andina = clienteManager.agregarCliente(new Institucional("20601234567", "Constructora Andina S.A.C.", "016547890", "compras@andina.pe", "Av. Javier Prado 2100, San Borja", "Institucional"));
        Cliente donPepe = clienteManager.agregarCliente(new Minorista("72345678", "Tienda Don Pepe", "945612378", "donpepe@hotmail.com", "Mercado Central, Lima", "Minorista"));

        Pedido pedido = nuevoPedido(modaLima, 20, 2);
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "S", 60));
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "M", 80));
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "L", 60));
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "XL", 40));
        pedido.agregarExtra(extraServicio(estampado, 240));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        cortar(pedido, luis);
        pedido.pasarAConfeccion(nombre(luis));
        pedido.pasarAAcabado(nombre(luis));
        pedido.registrarControlCalidad(0, 4, 0, 0, nombre(luis));
        pedido.pasarAAcabado(nombre(luis));
        pedido.registrarControlCalidad(0, 0, 0, 0, nombre(luis));
        pedido.registrarEntrega(nombre(ana));

        pedido = nuevoPedido(colegio, 25, -3);
        pedido.agregarExtra(extraPaquete(uniforme, 60));
        pedido.agregarDetalle(new DetallePedido(poloPique, pique, "S", 40));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        cortar(pedido, luis);
        pedido.pasarAConfeccion(nombre(luis));
        pedido.pasarAAcabado(nombre(luis));
        pedido.registrarControlCalidad(0, 0, 0, 0, nombre(luis));
        pedido.registrarEntrega(nombre(ana));

        pedido = nuevoPedido(andina, 12, 5);
        pedido.agregarDetalle(new DetallePedido(casacaDrill, drill, "M", 30));
        pedido.agregarDetalle(new DetallePedido(casacaDrill, drill, "L", 40));
        pedido.agregarDetalle(new DetallePedido(casacaDrill, drill, "XL", 10));
        pedido.agregarExtra(extraServicio(bordado, 80));
        registrar(pedido, rosa);
        pedido.registrarAdelanto(nombre(rosa));
        cortar(pedido, luis);
        pedido.pasarAConfeccion(nombre(luis));
        pedido.pasarAAcabado(nombre(luis));
        pedido.registrarControlCalidad(0, 0, 2, 0, nombre(luis));
        pedido.pasarAAcabado(nombre(luis));
        pedido.registrarControlCalidad(0, 0, 0, 0, nombre(luis));

        pedido = nuevoPedido(rosita, 8, 12);
        pedido.agregarDetalle(new DetallePedido(jean, denimIndigo, "M", 30));
        pedido.agregarDetalle(new DetallePedido(jean, denimIndigo, "L", 30));
        registrar(pedido, rosa);
        pedido.registrarAdelanto(nombre(rosa));
        cortar(pedido, luis);
        pedido.pasarAConfeccion(nombre(luis));

        pedido = nuevoPedido(andina, 10, 10);
        pedido.agregarExtra(extraPaquete(kit, 25));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        cortar(pedido, luis);
        pedido.pasarAConfeccion(nombre(luis));
        pedido.pasarAAcabado(nombre(luis));

        pedido = nuevoPedido(modaLima, 6, 15);
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyBlanco, "L", 100));
        pedido.agregarExtra(extraServicio(empaque, 100));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        cortar(pedido, luis);

        pedido = nuevoPedido(donPepe, 3, 18);
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "S", 30));
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyNegro, "M", 30));
        registrar(pedido, rosa);
        pedido.registrarAdelanto(nombre(rosa));

        pedido = nuevoPedido(rosita, 1, 20);
        pedido.agregarDetalle(new DetallePedido(jean, denimNegro, "M", 25));
        pedido.agregarDetalle(new DetallePedido(jean, denimNegro, "L", 25));
        registrar(pedido, rosa);

        pedido = nuevoPedido(donPepe, 9, 14);
        pedido.agregarDetalle(new DetallePedido(poloBasico, jerseyAzul, "M", 50));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        pedido.cancelar(nombre(ana));

        pedido = nuevoPedido(modaLima, 7, 14);
        pedido.agregarDetalle(new DetallePedido(jean, denimIndigo, "S", 40));
        pedido.agregarDetalle(new DetallePedido(jean, denimIndigo, "M", 40));
        registrar(pedido, ana);
        pedido.registrarAdelanto(nombre(ana));
        cortar(pedido, luis);
        pedido.cancelar(nombre(ana));
    }

    private static Pedido nuevoPedido(Cliente cliente, int diasDesdeRegistro, int diasParaEntrega) {
        return new Pedido(0, cliente, LocalDate.now().minusDays(diasDesdeRegistro), LocalDate.now().plusDays(diasParaEntrega));
    }

    private static void registrar(Pedido pedido, Empleado ejecutivo) {
        pedido.setEjecutivo(ejecutivo);
        pedidoManager.agregarPedido(pedido, nombre(ejecutivo));
    }

    private static void cortar(Pedido pedido, Empleado jefe) {
        if (pedidoManager.iniciarCorte(pedido, nombre(jefe), telaManager, insumoManager, prendaManager, paqueteManager).isEmpty()) {
            pedido.setJefeProduccion(jefe);
        }
    }

    private static ExtraPedido extraServicio(Servicio servicio, int cantidad) {
        return new ExtraPedido("Servicio", servicio.getCodigo(), servicio.getNombre(), cantidad, servicio.getPrecioPorPrenda(), 0, true);
    }

    private static ExtraPedido extraPaquete(Paquete paquete, int cantidad) {
        int prendasPorPaquete = 0;
        boolean incluyeAcabado = false;
        for (int i = 0; i < paquete.getContadorItems(); i++) {
            if (paquete.getItems()[i].getTipo().equals("Prenda")) {
                prendasPorPaquete = prendasPorPaquete + paquete.getItems()[i].getCantidad();
            } else {
                incluyeAcabado = true;
            }
        }
        return new ExtraPedido("Paquete", paquete.getCodigo(), paquete.getNombre(), cantidad, paquete.getPrecioPromocional(), prendasPorPaquete, incluyeAcabado);
    }

    private static String nombre(Empleado empleado) {
        if (empleado == null) {
            return "Sistema";
        }
        return empleado.getNombres() + " " + empleado.getApellidos();
    }
}
