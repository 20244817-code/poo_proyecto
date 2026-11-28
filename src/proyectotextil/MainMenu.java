package proyectotextil;

import proyectotextil.comprobante.Boleta;
import proyectotextil.comprobante.Comprobante;
import proyectotextil.comprobante.ComprobanteManager;
import proyectotextil.comprobante.Factura;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import javax.swing.table.DefaultTableModel;
import proyectotextil.cliente.Cliente;
import proyectotextil.cliente.ClienteManager;
import proyectotextil.cliente.impl.Institucional;
import proyectotextil.cliente.impl.Mayorista;
import proyectotextil.cliente.impl.Minorista;
import proyectotextil.empleado.Empleado;
import proyectotextil.empleado.EmpleadoManager;
import proyectotextil.empleado.impl.Administrador;
import proyectotextil.empleado.impl.EjecutivoVentas;
import proyectotextil.empleado.impl.JefeProduccion;
import proyectotextil.insumo.Insumo;
import proyectotextil.insumo.InsumoManager;
import proyectotextil.inventario.Inventariable;
import proyectotextil.paquete.ItemPaquete;
import proyectotextil.paquete.Paquete;
import proyectotextil.paquete.PaqueteManager;
import proyectotextil.pedido.DetallePedido;
import proyectotextil.pedido.ExtraPedido;
import proyectotextil.pedido.HistorialEstado;
import proyectotextil.pedido.Pedido;
import proyectotextil.pedido.PedidoManager;
import proyectotextil.prendas.Prenda;
import proyectotextil.prendas.PrendaManager;
import proyectotextil.prendas.impl.Casaca;
import proyectotextil.prendas.impl.Jean;
import proyectotextil.prendas.impl.Polo;
import proyectotextil.reporte.ReporteManager;
import proyectotextil.servicio.Servicio;
import proyectotextil.servicio.ServicioManager;
import proyectotextil.tela.Tela;
import proyectotextil.tela.TelaManager;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
/**
 *
 * @author User
 */
public class MainMenu extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainMenu.class.getName());
    private Empleado empleado;
    private EmpleadoManager empleadoManager;
    private ClienteManager clienteManager;
    private int limiteDocumento;
    private TelaManager telaManager;
    private InsumoManager insumoManager;
    private ServicioManager servicioManager;
    private PaqueteManager paqueteManager;
    private Paquete paqueteActual;
    private PrendaManager prendaManager;
    private String tipoPrenda;
    private String tallaCosto;
    private PedidoManager pedidoManager;
    private Pedido pedidoActual;
    private Pedido pedidoSeleccionado;
    private ReporteManager reporteManager;
    private ComprobanteManager  compManager;

    /**
     * Creates new form MainMenu
     */
    public MainMenu(Empleado empleado, EmpleadoManager empleadoManager) {
        initComponents();
        this.empleado = empleado;
        this.empleadoManager = empleadoManager;
        this.clienteManager = new ClienteManager();
        this.telaManager = new TelaManager();
        this.insumoManager = new InsumoManager();
        this.servicioManager = new ServicioManager();
        this.paqueteManager = new PaqueteManager();
        this.prendaManager = new PrendaManager();
        this.pedidoManager = new PedidoManager();
        this.compManager = new ComprobanteManager();
        this.reporteManager = new ReporteManager(pedidoManager, prendaManager, servicioManager, paqueteManager);
        DatosPrueba.cargarDatos(empleadoManager, clienteManager, telaManager, insumoManager, servicioManager, paqueteManager, prendaManager, pedidoManager);
        mostrar("prendas"); 
        elegirDocumento(true); 
        mostrarMateria("telas");
        mostrarReporte("produccion");
        elegirTalla("M");
        elegirTipoPrenda("Polo");

        String nombre = empleado.getNombres().trim();
        String apellido = empleado.getApellidos().trim();
        inicialesText.setText(("" + nombre.charAt(0) + apellido.charAt(0)).toUpperCase());

        usernameDisplay.setText(nombre + " " + apellido);
        setLocationRelativeTo(null);
        updateClientesTab(clienteManager);
        updateTelasTab(telaManager);
        updateInsumosTab(insumoManager);
        updateServiciosTab(servicioManager);
        updatePaquetesTab(paqueteManager);
        updatePrendasTab(prendaManager);
        limpiarFormularioPaquete();
        updatePedidosTab(pedidoManager);
        limpiarFormularioPedido();
        updatePersonalTab(empleadoManager);
        updateReportesTab();
        aplicarPermisos();

    }

    public void updateClientesTab(ClienteManager clienteManager) {
        table_clients.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_clients.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_clients.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_clients.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_clients.getTableHeader().setPreferredSize(new java.awt.Dimension(table_clients.getColumnModel().getTotalColumnWidth(), 34));
        clients_num_display.setText(clienteManager.getContadorCliente() + " Clientes");

        DefaultTableModel model = (DefaultTableModel) table_clients.getModel();
        model.setRowCount(0); 
        
        for (Cliente cliente : clienteManager.getClientes()) {
            if (cliente != null) {
                model.addRow(new Object[]{cliente.getDNI_RUC(), cliente.getNombre(), cliente.getTipo(), cliente.getNumero()});
            }
        }
        updateComboClientesPedido();
    }

    public void updateTelasTab(TelaManager telaManager) {
        table_telas.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_telas.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_telas.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_telas.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_telas.getTableHeader().setPreferredSize(new java.awt.Dimension(table_telas.getColumnModel().getTotalColumnWidth(), 34));
        telas_num_display.setText(telaManager.getContadorTelas() + " Telas");

        DefaultTableModel model = (DefaultTableModel) table_telas.getModel();
        model.setRowCount(0);
        combo_tela_prenda.removeAllItems();
        combo_tela_prenda.addItem("Elige una tela...");

        for (Tela tela : telaManager.getTelas()) {
            if (tela != null) {
                model.addRow(new Object[]{tela.getCodigo().toString().substring(0, 8), tela.getTipo(), tela.getColor(), tela.getMetrosStock(), tela.getMetrosMinimo(), tela.getCostoPorMetro()});
                combo_tela_prenda.addItem(tela.getTipo() + " - " + tela.getColor() + " - S/ " + String.format("%.2f", tela.getCostoPorMetro()) + " el metro");
            }
        }
    }

    public void updateInsumosTab(InsumoManager insumoManager) {
        table_insumos.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_insumos.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_insumos.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_insumos.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_insumos.getTableHeader().setPreferredSize(new java.awt.Dimension(table_insumos.getColumnModel().getTotalColumnWidth(), 34));
        insumos_num_display.setText(insumoManager.getContadorInsumos() + " Insumos");

        DefaultTableModel model = (DefaultTableModel) table_insumos.getModel();
        model.setRowCount(0);
        javax.swing.DefaultListModel<String> stockBajo = new javax.swing.DefaultListModel<>();

        for (Insumo insumo : insumoManager.getInsumos()) {
            if (insumo != null) {
                model.addRow(new Object[]{insumo.getCodigo().toString().substring(0, 8), insumo.getNombre(), insumo.getTipo(), insumo.getStock(), insumo.getStockMinimo()});
                if (insumo.estaBajoStockMinimo()) {
                    stockBajo.addElement(insumo.getNombre() + "   " + insumo.getStock() + " / min. " + insumo.getStockMinimo());
                }
            }
        }
        list_stock_bajo.setModel(stockBajo);
    }

    public void updateServiciosTab(ServicioManager servicioManager) {
        table_servicios.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_servicios.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_servicios.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_servicios.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_servicios.getTableHeader().setPreferredSize(new java.awt.Dimension(table_servicios.getColumnModel().getTotalColumnWidth(), 34));
        servicios_num_display.setText(servicioManager.getContadorServicios() + " Servicios");

        DefaultTableModel model = (DefaultTableModel) table_servicios.getModel();
        model.setRowCount(0);

        for (Servicio servicio : servicioManager.getServicios()) {
            if (servicio != null) {
                model.addRow(new Object[]{servicio.getCodigo().toString().substring(0, 8), servicio.getNombre(), servicio.getPrecioPorPrenda(), servicio.getCostoPorPrenda()});
            }
        }
        updateComboPaquete();
    }

    public void updatePaquetesTab(PaqueteManager paqueteManager) {
        table_paquetes.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_paquetes.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_paquetes.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_paquetes.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_paquetes.getTableHeader().setPreferredSize(new java.awt.Dimension(table_paquetes.getColumnModel().getTotalColumnWidth(), 34));
        paquetes_num_display.setText(paqueteManager.getContadorPaquetes() + " Paquetes");

        DefaultTableModel model = (DefaultTableModel) table_paquetes.getModel();
        model.setRowCount(0);

        for (Paquete paquete : paqueteManager.getPaquetes()) {
            if (paquete != null) {
                model.addRow(new Object[]{paquete.getCodigo().toString().substring(0, 8), paquete.getNombre(), paquete.getContadorItems(), paquete.getPrecioPromocional()});
            }
        }
        updateCombosPedido();
    }

    public void updateItemsPaquete(Paquete paquete) {
        table_items_paquete.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_items_paquete.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_items_paquete.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_items_paquete.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_items_paquete.getTableHeader().setPreferredSize(new java.awt.Dimension(table_items_paquete.getColumnModel().getTotalColumnWidth(), 30));
        suma_normal_display.setText("S/ " + String.format("%.2f", paquete.calcularPrecioNormal()));

        DefaultTableModel model = (DefaultTableModel) table_items_paquete.getModel();
        model.setRowCount(0);

        for (int i = 0; i < paquete.getContadorItems(); i++) {
            ItemPaquete item = paquete.getItems()[i];
            model.addRow(new Object[]{item.getTipo(), item.getNombre(), item.getCantidad(), String.format("%.2f", item.calcularPrecioNormal())});
        }
    }

    public void updatePrendasTab(PrendaManager prendaManager) {
        table_prendas.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_prendas.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_prendas.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_prendas.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_prendas.getTableHeader().setPreferredSize(new java.awt.Dimension(table_prendas.getColumnModel().getTotalColumnWidth(), 34));
        prendas_num_display.setText(prendaManager.getContadorPrendas() + " Modelos");

        DefaultTableModel model = (DefaultTableModel) table_prendas.getModel();
        model.setRowCount(0);

        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda != null) {
                String estado;
                if (prenda.isActivo()) {
                    estado = "Activo";
                } else {
                    estado = "Descontinuado";
                }
                model.addRow(new Object[]{prenda.getCodigo().toString().substring(0, 8), prenda.getNombre(), prenda.getTipo(), prenda.getPrecioVenta(), String.format("%.2f", prenda.calcularCostoProduccion("M")), estado});
            }
        }
        updateComboPaquete();
    }

    public void updateComboPaquete() {
        combo_agregar_paquete.removeAllItems();
        combo_agregar_paquete.addItem("Agregar prenda o servicio...");

        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda != null && prenda.puedeIncluirseEnPedido()) {
                combo_agregar_paquete.addItem("Prenda - " + prenda.getNombre());
            }
        }
        for (Servicio servicio : servicioManager.getServicios()) {
            if (servicio != null) {
                combo_agregar_paquete.addItem("Servicio - " + servicio.getNombre());
            }
        }
        updateCombosPedido();
    }

    public void updatePedidosTab(PedidoManager pedidoManager) {
        table_pedidos.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_pedidos.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_pedidos.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_pedidos.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_pedidos.getTableHeader().setPreferredSize(new java.awt.Dimension(table_pedidos.getColumnModel().getTotalColumnWidth(), 34));
        pedidos_num_display.setText(pedidoManager.getContadorPedidos() + " Pedidos");

        DefaultTableModel model = (DefaultTableModel) table_pedidos.getModel();
        model.setRowCount(0);

        for (Pedido pedido : pedidoManager.getPedidos()) {
            if (pedido != null) {
                model.addRow(new Object[]{String.format("%04d", pedido.getNumero()), pedido.getCliente().getNombre(),
                    pedido.getFechaEntrega().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), pedido.calcularTotalPrendas(),
                    String.format("%.2f", pedido.calcularTotal()), pedido.getEstado()});
            }
        }
    }

    public void updateItemsPedido(Pedido pedido) {
        table_detalle_pedido.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_detalle_pedido.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_detalle_pedido.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_detalle_pedido.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_detalle_pedido.getTableHeader().setPreferredSize(new java.awt.Dimension(table_detalle_pedido.getColumnModel().getTotalColumnWidth(), 28));
        table_extras_pedido.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_extras_pedido.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_extras_pedido.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_extras_pedido.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_extras_pedido.getTableHeader().setPreferredSize(new java.awt.Dimension(table_extras_pedido.getColumnModel().getTotalColumnWidth(), 28));

        DefaultTableModel model = (DefaultTableModel) table_detalle_pedido.getModel();
        model.setRowCount(0);
        for (int i = 0; i < pedido.getContadorDetalles(); i++) {
            DetallePedido detalle = pedido.getDetalles()[i];
            model.addRow(new Object[]{detalle.getPrenda().getNombre(), detalle.getTela().getColor(), detalle.getTalla(), detalle.getCantidad(), String.format("%.2f", detalle.calcularSubtotal())});
        }

        DefaultTableModel modelExtras = (DefaultTableModel) table_extras_pedido.getModel();
        modelExtras.setRowCount(0);
        for (int i = 0; i < pedido.getContadorExtras(); i++) {
            ExtraPedido extra = pedido.getExtras()[i];
            modelExtras.addRow(new Object[]{extra.getTipo(), extra.getNombre(), extra.getCantidad(), String.format("%.2f", extra.calcularSubtotal())});
        }

        total_prendas_display.setText(String.valueOf(pedido.calcularTotalPrendas()));
        total_pedido_display.setText("S/ " + String.format("%.2f", pedido.calcularTotal()));
        if (pedido.calcularDescuento() > 0) {
            descuento_display.setText("Total del pedido (descuento de S/ " + String.format("%.2f", pedido.calcularDescuento()) + ")");
        } else {
            descuento_display.setText("Total del pedido");
        }
    }

    public void updateComboClientesPedido() {
        combo_cliente_pedido.removeAllItems();
        combo_cliente_pedido.addItem("Elige un cliente...");

        for (Cliente cliente : clienteManager.getClientes()) {
            if (cliente != null) {
                combo_cliente_pedido.addItem(cliente.getNombre() + " (" + cliente.getDNI_RUC() + ")");
            }
        }
    }

    public void updateCombosPedido() {
        combo_modelo_pedido.removeAllItems();
        combo_modelo_pedido.addItem("Elige un modelo...");
        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda != null && prenda.puedeIncluirseEnPedido()) {
                combo_modelo_pedido.addItem(prenda.getNombre() + " (" + prenda.getTipo() + ")");
            }
        }

        combo_extra_pedido.removeAllItems();
        combo_extra_pedido.addItem("Agregar servicio o paquete...");
        for (Servicio servicio : servicioManager.getServicios()) {
            if (servicio != null) {
                combo_extra_pedido.addItem("Servicio - " + servicio.getNombre());
            }
        }
        for (Paquete paquete : paqueteManager.getPaquetes()) {
            if (paquete != null) {
                combo_extra_pedido.addItem("Paquete - " + paquete.getNombre());
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        grupo_tipo_cliente = new javax.swing.ButtonGroup();
        grupo_estado_prenda = new javax.swing.ButtonGroup();
        grupo_rol_empleado = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        hub_tab7 = new javax.swing.JPanel();
        tableroClick = new javax.swing.JLabel();
        hub_tab1 = new javax.swing.JPanel();
        prendasClick = new javax.swing.JLabel();
        hub_tab2 = new javax.swing.JPanel();
        personalClick = new javax.swing.JLabel();
        hub_tab3 = new javax.swing.JPanel();
        clientesClick = new javax.swing.JLabel();
        hub_tab4 = new javax.swing.JPanel();
        MPClick = new javax.swing.JLabel();
        hub_tab5 = new javax.swing.JPanel();
        pedidosClick = new javax.swing.JLabel();
        hub_tab6 = new javax.swing.JPanel();
        reportesClick = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel9 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        inicialesText = new javax.swing.JLabel();
        usernameDisplay = new javax.swing.JLabel();
        btn_cerrar_sesion = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        tab_personal = new javax.swing.JPanel();
        jLabel102 = new javax.swing.JLabel();
        jLabel103 = new javax.swing.JLabel();
        jPanel44 = new javax.swing.JPanel();
        jLabel104 = new javax.swing.JLabel();
        empleados_num_display = new javax.swing.JLabel();
        jScrollPane18 = new javax.swing.JScrollPane();
        table_empleados = new javax.swing.JTable();
        jPanel45 = new javax.swing.JPanel();
        jLabel105 = new javax.swing.JLabel();
        jLabel106 = new javax.swing.JLabel();
        text_dni_empleado = new javax.swing.JTextField();
        jLabel107 = new javax.swing.JLabel();
        jLabel108 = new javax.swing.JLabel();
        text_nombres_empleado = new javax.swing.JTextField();
        text_apellidos_empleado = new javax.swing.JTextField();
        jLabel109 = new javax.swing.JLabel();
        jLabel110 = new javax.swing.JLabel();
        text_usuario_empleado = new javax.swing.JTextField();
        text_contrasenia_empleado = new javax.swing.JPasswordField();
        jLabel111 = new javax.swing.JLabel();
        opti_administrador = new javax.swing.JRadioButton();
        opti_ejecutivo = new javax.swing.JRadioButton();
        opti_jefe = new javax.swing.JRadioButton();
        btn_registrar_empleado = new javax.swing.JButton();
        btn_modificar_empleado = new javax.swing.JButton();
        btn_eliminar_empleado = new javax.swing.JButton();
        tab_clientes = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        clients_num_display = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        table_clients = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        nota_descuento = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        btn_dni = new javax.swing.JButton();
        btn_ruc = new javax.swing.JButton();
        number_set_display = new javax.swing.JLabel();
        number_set_display1 = new javax.swing.JLabel();
        text_correo = new javax.swing.JTextField();
        text_ruc_dni = new javax.swing.JTextField();
        aviso_documento = new javax.swing.JLabel();
        number_set_display2 = new javax.swing.JLabel();
        text_direccion = new javax.swing.JTextField();
        number_set_display3 = new javax.swing.JLabel();
        text_phone = new javax.swing.JTextField();
        number_set_display4 = new javax.swing.JLabel();
        text_name = new javax.swing.JTextField();
        number_set_display5 = new javax.swing.JLabel();
        opti_minorista = new javax.swing.JRadioButton();
        opti_mayorista = new javax.swing.JRadioButton();
        opti_insti = new javax.swing.JRadioButton();
        btn_registrar = new javax.swing.JButton();
        btn_modificar = new javax.swing.JButton();
        btn_eliminar = new javax.swing.JButton();
        tab_materia = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        btn_telas = new javax.swing.JButton();
        btn_insumos = new javax.swing.JButton();
        btn_servicios = new javax.swing.JButton();
        btn_paquetes = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JSeparator();
        jPanel20 = new javax.swing.JPanel();
        tab_telas = new javax.swing.JPanel();
        jPanel9 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        telas_num_display = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        table_telas = new javax.swing.JTable();
        jLabel13 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        text_tipo_tela = new javax.swing.JTextField();
        text_color_tela = new javax.swing.JTextField();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        text_metros_tela = new javax.swing.JTextField();
        text_costo_tela = new javax.swing.JTextField();
        jLabel90 = new javax.swing.JLabel();
        text_minimo_tela = new javax.swing.JTextField();
        btn_registrar_tela = new javax.swing.JButton();
        btn_modificar_tela = new javax.swing.JButton();
        btn_eliminar_tela = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        list_stock_bajo = new javax.swing.JList<>();
        tab_insumos = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        insumos_num_display = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        table_insumos = new javax.swing.JTable();
        jLabel22 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        text_nombre_insumo = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        combo_tipo_insumo = new javax.swing.JComboBox<>();
        text_stock_insumo = new javax.swing.JTextField();
        text_minimo_insumo = new javax.swing.JTextField();
        btn_registrar_insumo = new javax.swing.JButton();
        btn_modificar_insumo = new javax.swing.JButton();
        btn_eliminar_insumo = new javax.swing.JButton();
        tab_servicios = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        servicios_num_display = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        table_servicios = new javax.swing.JTable();
        jLabel29 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        text_nombre_servicio = new javax.swing.JTextField();
        text_precio_servicio = new javax.swing.JTextField();
        jLabel33 = new javax.swing.JLabel();
        text_descripcion_servicio = new javax.swing.JTextField();
        jLabel91 = new javax.swing.JLabel();
        text_costo_servicio = new javax.swing.JTextField();
        btn_registrar_servicio = new javax.swing.JButton();
        btn_modificar_servicio = new javax.swing.JButton();
        btn_eliminar_servicio = new javax.swing.JButton();
        tab_paquetes = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        jLabel34 = new javax.swing.JLabel();
        paquetes_num_display = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        table_paquetes = new javax.swing.JTable();
        jLabel35 = new javax.swing.JLabel();
        jPanel19 = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        text_nombre_paquete = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        table_items_paquete = new javax.swing.JTable();
        combo_agregar_paquete = new javax.swing.JComboBox<>();
        text_cantidad_paquete = new javax.swing.JTextField();
        btn_agregar_paquete = new javax.swing.JButton();
        jLabel39 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        suma_normal_display = new javax.swing.JLabel();
        text_precio_promo = new javax.swing.JTextField();
        btn_registrar_paquete = new javax.swing.JButton();
        btn_modificar_paquete = new javax.swing.JButton();
        btn_eliminar_paquete = new javax.swing.JButton();
        tab_pedidos = new javax.swing.JPanel();
        jLabel64 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jPanel26 = new javax.swing.JPanel();
        jLabel66 = new javax.swing.JLabel();
        pedidos_num_display = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        table_pedidos = new javax.swing.JTable();
        jLabel67 = new javax.swing.JLabel();
        jPanel31 = new javax.swing.JPanel();
        jPanel28 = new javax.swing.JPanel();
        jLabel68 = new javax.swing.JLabel();
        pedido_num_display = new javax.swing.JLabel();
        jLabel69 = new javax.swing.JLabel();
        jLabel70 = new javax.swing.JLabel();
        combo_cliente_pedido = new javax.swing.JComboBox<>();
        text_entrega_pedido = new javax.swing.JTextField();
        jLabel71 = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        combo_modelo_pedido = new javax.swing.JComboBox<>();
        combo_color_pedido = new javax.swing.JComboBox<>();
        combo_talla_pedido = new javax.swing.JComboBox<>();
        text_cantidad_pedido = new javax.swing.JTextField();
        btn_agregar_detalle = new javax.swing.JButton();
        jScrollPane9 = new javax.swing.JScrollPane();
        table_detalle_pedido = new javax.swing.JTable();
        jLabel77 = new javax.swing.JLabel();
        combo_extra_pedido = new javax.swing.JComboBox<>();
        text_cantidad_extra = new javax.swing.JTextField();
        btn_agregar_extra = new javax.swing.JButton();
        jScrollPane10 = new javax.swing.JScrollPane();
        table_extras_pedido = new javax.swing.JTable();
        jPanel27 = new javax.swing.JPanel();
        jLabel78 = new javax.swing.JLabel();
        descuento_display = new javax.swing.JLabel();
        total_prendas_display = new javax.swing.JLabel();
        total_pedido_display = new javax.swing.JLabel();
        btn_registrar_pedido = new javax.swing.JButton();
        btn_limpiar_pedido = new javax.swing.JButton();
        jPanel30 = new javax.swing.JPanel();
        seguimiento_titulo_display = new javax.swing.JLabel();
        estado_pedido_display = new javax.swing.JLabel();
        jLabel79 = new javax.swing.JLabel();
        jLabel80 = new javax.swing.JLabel();
        cliente_seg_display = new javax.swing.JLabel();
        entrega_seg_display = new javax.swing.JLabel();
        jLabel81 = new javax.swing.JLabel();
        jLabel82 = new javax.swing.JLabel();
        prendas_seg_display = new javax.swing.JLabel();
        total_seg_display = new javax.swing.JLabel();
        jLabel83 = new javax.swing.JLabel();
        adelanto_display = new javax.swing.JLabel();
        btn_avanzar_pedido = new javax.swing.JButton();
        jPanel29 = new javax.swing.JPanel();
        jLabel84 = new javax.swing.JLabel();
        jLabel85 = new javax.swing.JLabel();
        jLabel86 = new javax.swing.JLabel();
        jLabel87 = new javax.swing.JLabel();
        jLabel88 = new javax.swing.JLabel();
        text_defecto_s = new javax.swing.JTextField();
        text_defecto_m = new javax.swing.JTextField();
        text_defecto_l = new javax.swing.JTextField();
        text_defecto_xl = new javax.swing.JTextField();
        btn_registrar_calidad = new javax.swing.JButton();
        jLabel89 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        table_historial_pedido = new javax.swing.JTable();
        btn_cancelar_pedido = new javax.swing.JButton();
        btn_nuevo_pedido = new javax.swing.JButton();
        tab_reportes = new javax.swing.JPanel();
        tab_tablero = new javax.swing.JPanel();
        jLabel112 = new javax.swing.JLabel();
        jLabel113 = new javax.swing.JLabel();
        jPanel46 = new javax.swing.JPanel();
        jLabel115 = new javax.swing.JLabel();
        jLabel114 = new javax.swing.JLabel();
        registrado_num_display = new javax.swing.JLabel();
        jScrollPane19 = new javax.swing.JScrollPane();
        list_registrado = new javax.swing.JList<>();
        jPanel47 = new javax.swing.JPanel();
        jLabel117 = new javax.swing.JLabel();
        jLabel116 = new javax.swing.JLabel();
        confirmado_num_display = new javax.swing.JLabel();
        jScrollPane20 = new javax.swing.JScrollPane();
        list_confirmado = new javax.swing.JList<>();
        jPanel48 = new javax.swing.JPanel();
        jLabel119 = new javax.swing.JLabel();
        jLabel118 = new javax.swing.JLabel();
        corte_num_display = new javax.swing.JLabel();
        jScrollPane21 = new javax.swing.JScrollPane();
        list_corte = new javax.swing.JList<>();
        jPanel49 = new javax.swing.JPanel();
        jLabel121 = new javax.swing.JLabel();
        jLabel120 = new javax.swing.JLabel();
        confeccion_num_display = new javax.swing.JLabel();
        jScrollPane22 = new javax.swing.JScrollPane();
        list_confeccion = new javax.swing.JList<>();
        jPanel50 = new javax.swing.JPanel();
        jLabel123 = new javax.swing.JLabel();
        jLabel122 = new javax.swing.JLabel();
        acabado_num_display = new javax.swing.JLabel();
        jScrollPane23 = new javax.swing.JScrollPane();
        list_acabado = new javax.swing.JList<>();
        jPanel51 = new javax.swing.JPanel();
        jLabel125 = new javax.swing.JLabel();
        jLabel124 = new javax.swing.JLabel();
        listo_num_display = new javax.swing.JLabel();
        jScrollPane24 = new javax.swing.JScrollPane();
        list_listo = new javax.swing.JList<>();
        jLabel92 = new javax.swing.JLabel();
        jLabel93 = new javax.swing.JLabel();
        jPanel32 = new javax.swing.JPanel();
        btn_reporte_produccion = new javax.swing.JButton();
        btn_reporte_consumo = new javax.swing.JButton();
        btn_reporte_personal = new javax.swing.JButton();
        btn_reporte_ingresos = new javax.swing.JButton();
        jLabel94 = new javax.swing.JLabel();
        text_desde_reporte = new javax.swing.JTextField();
        jLabel95 = new javax.swing.JLabel();
        text_hasta_reporte = new javax.swing.JTextField();
        btn_generar_reporte = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JSeparator();
        jPanel43 = new javax.swing.JPanel();
        jPanel34 = new javax.swing.JPanel();
        jPanel33 = new javax.swing.JPanel();
        jLabel96 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        table_reporte_produccion = new javax.swing.JTable();
        jPanel37 = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        jLabel97 = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        table_reporte_consumo = new javax.swing.JTable();
        jPanel36 = new javax.swing.JPanel();
        jLabel98 = new javax.swing.JLabel();
        stock_bajo_num_display = new javax.swing.JLabel();
        jScrollPane14 = new javax.swing.JScrollPane();
        table_stock_bajo = new javax.swing.JTable();
        jPanel40 = new javax.swing.JPanel();
        jPanel38 = new javax.swing.JPanel();
        jLabel99 = new javax.swing.JLabel();
        jScrollPane15 = new javax.swing.JScrollPane();
        table_ventas_ejecutivo = new javax.swing.JTable();
        jPanel39 = new javax.swing.JPanel();
        jLabel100 = new javax.swing.JLabel();
        jScrollPane16 = new javax.swing.JScrollPane();
        table_entregas_jefe = new javax.swing.JTable();
        jPanel42 = new javax.swing.JPanel();
        jPanel41 = new javax.swing.JPanel();
        jLabel101 = new javax.swing.JLabel();
        jScrollPane17 = new javax.swing.JScrollPane();
        table_reporte_ingresos = new javax.swing.JTable();
        modelo_prendas_tab = new javax.swing.JPanel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jPanel21 = new javax.swing.JPanel();
        jLabel48 = new javax.swing.JLabel();
        prendas_num_display = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        table_prendas = new javax.swing.JTable();
        jLabel49 = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        jPanel22 = new javax.swing.JPanel();
        btn_polo = new javax.swing.JButton();
        btn_jean = new javax.swing.JButton();
        btn_casaca = new javax.swing.JButton();
        jLabel52 = new javax.swing.JLabel();
        jLabel53 = new javax.swing.JLabel();
        text_nombre_prenda = new javax.swing.JTextField();
        combo_tela_prenda = new javax.swing.JComboBox<>();
        jLabel54 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        text_consumo_s = new javax.swing.JTextField();
        text_consumo_m = new javax.swing.JTextField();
        text_consumo_l = new javax.swing.JTextField();
        text_consumo_xl = new javax.swing.JTextField();
        jLabel59 = new javax.swing.JLabel();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        text_minutos_prenda = new javax.swing.JTextField();
        text_precio_prenda = new javax.swing.JTextField();
        text_costura_prenda = new javax.swing.JTextField();
        label_lavado_prenda = new javax.swing.JLabel();
        label_forro_prenda = new javax.swing.JLabel();
        label_cierres_prenda = new javax.swing.JLabel();
        label_broches_prenda = new javax.swing.JLabel();
        text_lavado_prenda = new javax.swing.JTextField();
        text_forro_prenda = new javax.swing.JTextField();
        text_cierres_prenda = new javax.swing.JTextField();
        text_broches_prenda = new javax.swing.JTextField();
        jLabel62 = new javax.swing.JLabel();
        opti_activo = new javax.swing.JRadioButton();
        opti_descontinuado = new javax.swing.JRadioButton();
        jPanel24 = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        jPanel23 = new javax.swing.JPanel();
        btn_talla_s = new javax.swing.JButton();
        btn_talla_m = new javax.swing.JButton();
        btn_talla_l = new javax.swing.JButton();
        btn_talla_xl = new javax.swing.JButton();
        costo_prenda_display = new javax.swing.JLabel();
        detalle_costo_display = new javax.swing.JLabel();
        btn_registrar_prenda = new javax.swing.JButton();
        btn_modificar_prenda = new javax.swing.JButton();
        btn_eliminar_prenda = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(11, 11, 11));

        jPanel1.setBackground(new java.awt.Color(18, 18, 18));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(36, 36, 36)));
        jPanel1.setPreferredSize(new java.awt.Dimension(240, 544));

        hub_tab7.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab7.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab7.setLayout(new java.awt.BorderLayout());

        tableroClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableroClick.setForeground(new java.awt.Color(189, 189, 189));
        tableroClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        tableroClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-tablero.png"))); // NOI18N
        tableroClick.setText("Tablero");
        tableroClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        tableroClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        tableroClick.setIconTextGap(12);
        tableroClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                tableroClickMousePressed(evt);
            }
        });
        hub_tab7.add(tableroClick, java.awt.BorderLayout.CENTER);

        hub_tab1.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab1.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab1.setLayout(new java.awt.BorderLayout());

        prendasClick.setDisplayedMnemonic('1');
        prendasClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        prendasClick.setForeground(new java.awt.Color(189, 189, 189));
        prendasClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        prendasClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-prendas.png"))); // NOI18N
        prendasClick.setText("Modelos de Prendas");
        prendasClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        prendasClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        prendasClick.setIconTextGap(12);
        prendasClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                prendasClickMousePressed(evt);
            }
        });
        hub_tab1.add(prendasClick, java.awt.BorderLayout.CENTER);

        hub_tab2.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab2.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab2.setLayout(new java.awt.BorderLayout());

        personalClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        personalClick.setForeground(new java.awt.Color(189, 189, 189));
        personalClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        personalClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-personal.png"))); // NOI18N
        personalClick.setText("Personal");
        personalClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        personalClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        personalClick.setIconTextGap(12);
        personalClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                personalClickMousePressed(evt);
            }
        });
        hub_tab2.add(personalClick, java.awt.BorderLayout.CENTER);

        hub_tab3.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab3.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab3.setLayout(new java.awt.BorderLayout());

        clientesClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        clientesClick.setForeground(new java.awt.Color(189, 189, 189));
        clientesClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        clientesClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-clientes.png"))); // NOI18N
        clientesClick.setText("Clientes");
        clientesClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        clientesClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clientesClick.setIconTextGap(12);
        clientesClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                clientesClickMousePressed(evt);
            }
        });
        hub_tab3.add(clientesClick, java.awt.BorderLayout.CENTER);

        hub_tab4.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab4.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab4.setLayout(new java.awt.BorderLayout());

        MPClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        MPClick.setForeground(new java.awt.Color(189, 189, 189));
        MPClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        MPClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-materia.png"))); // NOI18N
        MPClick.setText("Materia Prima");
        MPClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        MPClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        MPClick.setIconTextGap(12);
        MPClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                MPClickMousePressed(evt);
            }
        });
        hub_tab4.add(MPClick, java.awt.BorderLayout.CENTER);

        hub_tab5.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab5.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab5.setLayout(new java.awt.BorderLayout());

        pedidosClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        pedidosClick.setForeground(new java.awt.Color(189, 189, 189));
        pedidosClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        pedidosClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-pedidos.png"))); // NOI18N
        pedidosClick.setText("Pedidos");
        pedidosClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        pedidosClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        pedidosClick.setIconTextGap(12);
        pedidosClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pedidosClickMousePressed(evt);
            }
        });
        hub_tab5.add(pedidosClick, java.awt.BorderLayout.CENTER);

        hub_tab6.setBackground(new java.awt.Color(18, 18, 18));
        hub_tab6.setPreferredSize(new java.awt.Dimension(212, 42));
        hub_tab6.setLayout(new java.awt.BorderLayout());

        reportesClick.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        reportesClick.setForeground(new java.awt.Color(189, 189, 189));
        reportesClick.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        reportesClick.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-reportes.png"))); // NOI18N
        reportesClick.setText("Reportes Gerenciales");
        reportesClick.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 12, 0, 0));
        reportesClick.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        reportesClick.setIconTextGap(12);
        reportesClick.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                reportesClickMousePressed(evt);
            }
        });
        hub_tab6.add(reportesClick, java.awt.BorderLayout.CENTER);

        jLabel8.setBackground(new java.awt.Color(255, 255, 102));
        jLabel8.setFont(new java.awt.Font("Arial Black", 0, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 230, 0));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/Universidad_de_Lima_logo.png"))); // NOI18N
        jLabel8.setText("POO");
        jLabel8.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 0));

        jSeparator1.setBackground(new java.awt.Color(36, 36, 36));
        jSeparator1.setForeground(new java.awt.Color(36, 36, 36));

        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/cinta-gamarra-v2.png"))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 153, 153));
        jLabel1.setText("Taller . Gamarra");

        jPanel3.setBackground(new java.awt.Color(255, 255, 0));
        jPanel3.setLayout(new java.awt.BorderLayout());

        inicialesText.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        inicialesText.setForeground(new java.awt.Color(11, 11, 11));
        inicialesText.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        inicialesText.setText("AP");
        inicialesText.setPreferredSize(new java.awt.Dimension(44, 44));
        jPanel3.add(inicialesText, java.awt.BorderLayout.CENTER);

        usernameDisplay.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        usernameDisplay.setForeground(new java.awt.Color(255, 255, 255));
        usernameDisplay.setText("Usuario");

        btn_cerrar_sesion.setBackground(new java.awt.Color(26, 26, 26));
        btn_cerrar_sesion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        btn_cerrar_sesion.setForeground(new java.awt.Color(189, 189, 189));
        btn_cerrar_sesion.setText("Cerrar sesión");
        btn_cerrar_sesion.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_cerrar_sesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_cerrar_sesion.setFocusPainted(false);
        btn_cerrar_sesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cerrar_sesionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 206, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(hub_tab1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(hub_tab6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(13, 13, 13))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(usernameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26))
                    .addComponent(btn_cerrar_sesion, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addGap(20, 20, 20)
                .addComponent(hub_tab7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(hub_tab6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(usernameDisplay)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14)
                .addComponent(btn_cerrar_sesion, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.WEST);

        jPanel2.setBackground(new java.awt.Color(204, 255, 102));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel4.setBackground(new java.awt.Color(153, 255, 153));
        jPanel4.setPreferredSize(new java.awt.Dimension(1040, 720));
        jPanel4.setLayout(new java.awt.CardLayout());

        tab_personal.setBackground(new java.awt.Color(11, 11, 11));

        jLabel102.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel102.setForeground(new java.awt.Color(255, 255, 255));
        jLabel102.setText("Personal");

        jLabel103.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel103.setForeground(new java.awt.Color(163, 163, 163));
        jLabel103.setText("Registra, modifica y elimina a los empleados del taller.");

        jPanel44.setBackground(new java.awt.Color(20, 20, 20));
        jPanel44.setPreferredSize(new java.awt.Dimension(528, 610));

        jLabel104.setForeground(new java.awt.Color(163, 163, 163));
        jLabel104.setText("Empleados Registrados");

        empleados_num_display.setForeground(new java.awt.Color(163, 163, 163));
        empleados_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        empleados_num_display.setText("X Empleados");

        jScrollPane18.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane18.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_empleados.setBackground(new java.awt.Color(20, 20, 20));
        table_empleados.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_empleados.setForeground(new java.awt.Color(229, 229, 229));
        table_empleados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DNI", "Nombres", "Apellidos", "Usuario", "Rol"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_empleados.setFillsViewportHeight(true);
        table_empleados.setGridColor(new java.awt.Color(30, 30, 30));
        table_empleados.setRowHeight(42);
        table_empleados.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_empleados.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_empleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_empleadosMouseReleased(evt);
            }
        });
        jScrollPane18.setViewportView(table_empleados);

        javax.swing.GroupLayout jPanel44Layout = new javax.swing.GroupLayout(jPanel44);
        jPanel44.setLayout(jPanel44Layout);
        jPanel44Layout.setHorizontalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel44Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel44Layout.createSequentialGroup()
                        .addComponent(jLabel104, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(empleados_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel44Layout.setVerticalGroup(
            jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel44Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel44Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel104, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(empleados_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane18, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel45.setBackground(new java.awt.Color(20, 20, 20));
        jPanel45.setPreferredSize(new java.awt.Dimension(440, 610));

        jLabel105.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel105.setForeground(new java.awt.Color(255, 255, 255));
        jLabel105.setText("Nuevo Empleado");

        jLabel106.setForeground(new java.awt.Color(163, 163, 163));
        jLabel106.setText("Número de DNI");

        text_dni_empleado.setBackground(new java.awt.Color(26, 26, 26));
        text_dni_empleado.setForeground(new java.awt.Color(255, 255, 255));
        text_dni_empleado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_dni_empleado.setCaretColor(new java.awt.Color(255, 45, 149));
        text_dni_empleado.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_dni_empleado.setSelectionColor(new java.awt.Color(255, 45, 149));
        text_dni_empleado.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                text_dni_empleadoKeyTyped(evt);
            }
        });

        jLabel107.setForeground(new java.awt.Color(163, 163, 163));
        jLabel107.setText("Nombres");

        jLabel108.setForeground(new java.awt.Color(163, 163, 163));
        jLabel108.setText("Apellidos");

        text_nombres_empleado.setBackground(new java.awt.Color(26, 26, 26));
        text_nombres_empleado.setForeground(new java.awt.Color(255, 255, 255));
        text_nombres_empleado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_nombres_empleado.setCaretColor(new java.awt.Color(255, 45, 149));
        text_nombres_empleado.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_nombres_empleado.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_apellidos_empleado.setBackground(new java.awt.Color(26, 26, 26));
        text_apellidos_empleado.setForeground(new java.awt.Color(255, 255, 255));
        text_apellidos_empleado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_apellidos_empleado.setCaretColor(new java.awt.Color(255, 45, 149));
        text_apellidos_empleado.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_apellidos_empleado.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel109.setForeground(new java.awt.Color(163, 163, 163));
        jLabel109.setText("Usuario");

        jLabel110.setForeground(new java.awt.Color(163, 163, 163));
        jLabel110.setText("Contraseña");

        text_usuario_empleado.setBackground(new java.awt.Color(26, 26, 26));
        text_usuario_empleado.setForeground(new java.awt.Color(255, 255, 255));
        text_usuario_empleado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_usuario_empleado.setCaretColor(new java.awt.Color(255, 45, 149));
        text_usuario_empleado.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_usuario_empleado.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_contrasenia_empleado.setBackground(new java.awt.Color(26, 26, 26));
        text_contrasenia_empleado.setForeground(new java.awt.Color(255, 255, 255));
        text_contrasenia_empleado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_contrasenia_empleado.setCaretColor(new java.awt.Color(255, 45, 149));
        text_contrasenia_empleado.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_contrasenia_empleado.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel111.setForeground(new java.awt.Color(163, 163, 163));
        jLabel111.setText("Rol");

        grupo_rol_empleado.add(opti_administrador);
        opti_administrador.setBackground(new java.awt.Color(26, 26, 26));
        opti_administrador.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_administrador.setForeground(new java.awt.Color(255, 45, 149));
        opti_administrador.setSelected(true);
        opti_administrador.setText("<html><b><font color='#FF2D95'>Administrador</font></b></html>");
        opti_administrador.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_administrador.setBorderPainted(true);
        opti_administrador.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_administrador.setFocusPainted(false);
        opti_administrador.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                rolEmpleadoItemStateChanged(evt);
            }
        });

        grupo_rol_empleado.add(opti_ejecutivo);
        opti_ejecutivo.setBackground(new java.awt.Color(26, 26, 26));
        opti_ejecutivo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_ejecutivo.setForeground(new java.awt.Color(255, 45, 149));
        opti_ejecutivo.setText("<html><b><font color='#FFE600'>Ejecutivo de Ventas</font></b></html>");
        opti_ejecutivo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_ejecutivo.setBorderPainted(true);
        opti_ejecutivo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_ejecutivo.setFocusPainted(false);
        opti_ejecutivo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                rolEmpleadoItemStateChanged(evt);
            }
        });

        grupo_rol_empleado.add(opti_jefe);
        opti_jefe.setBackground(new java.awt.Color(26, 26, 26));
        opti_jefe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_jefe.setForeground(new java.awt.Color(255, 45, 149));
        opti_jefe.setText("<html><b><font color='#00C2FF'>Jefe de Producción</font></b></html>");
        opti_jefe.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_jefe.setBorderPainted(true);
        opti_jefe.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_jefe.setFocusPainted(false);
        opti_jefe.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                rolEmpleadoItemStateChanged(evt);
            }
        });

        btn_registrar_empleado.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_empleado.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_empleado.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_empleado.setText("REGISTRAR");
        btn_registrar_empleado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_empleado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_empleado.setFocusPainted(false);
        btn_registrar_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_empleadoActionPerformed(evt);
            }
        });

        btn_modificar_empleado.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_empleado.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_empleado.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_empleado.setText("Modificar");
        btn_modificar_empleado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_empleado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_empleado.setFocusPainted(false);
        btn_modificar_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_empleadoActionPerformed(evt);
            }
        });

        btn_eliminar_empleado.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_empleado.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_empleado.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_empleado.setText("Eliminar");
        btn_eliminar_empleado.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_empleado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_empleado.setFocusPainted(false);
        btn_eliminar_empleado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_empleadoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel45Layout = new javax.swing.GroupLayout(jPanel45);
        jPanel45.setLayout(jPanel45Layout);
        jPanel45Layout.setHorizontalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel45Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel105, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel106, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_dni_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel45Layout.createSequentialGroup()
                        .addComponent(jLabel107, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel108, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel45Layout.createSequentialGroup()
                        .addComponent(text_nombres_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_apellidos_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel45Layout.createSequentialGroup()
                        .addComponent(jLabel109, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel110, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel45Layout.createSequentialGroup()
                        .addComponent(text_usuario_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_contrasenia_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel111, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(opti_administrador, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(opti_ejecutivo, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(opti_jefe, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel45Layout.createSequentialGroup()
                        .addComponent(btn_registrar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel45Layout.setVerticalGroup(
            jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel45Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel105, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel106, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(text_dni_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel107, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel108, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_nombres_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_apellidos_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel109, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel110, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_usuario_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_contrasenia_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jLabel111, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(opti_administrador, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(opti_ejecutivo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(opti_jefe, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20)
                .addGroup(jPanel45Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_empleado, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_personalLayout = new javax.swing.GroupLayout(tab_personal);
        tab_personal.setLayout(tab_personalLayout);
        tab_personalLayout.setHorizontalGroup(
            tab_personalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_personalLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_personalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel102, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel103, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tab_personalLayout.createSequentialGroup()
                        .addComponent(jPanel44, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel45, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_personalLayout.setVerticalGroup(
            tab_personalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_personalLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel102, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel103, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(tab_personalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel44, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel45, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_personal, "personal");

        tab_clientes.setBackground(new java.awt.Color(11, 11, 11));

        jLabel2.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Clientes");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(163, 163, 163));
        jLabel3.setText("Registra, modifica y elimina tiendas, colegios, empresas y personas.");

        jPanel5.setBackground(new java.awt.Color(20, 20, 20));
        jPanel5.setForeground(new java.awt.Color(20, 20, 20));
        jPanel5.setPreferredSize(new java.awt.Dimension(576, 590));

        jLabel4.setForeground(new java.awt.Color(163, 163, 163));
        jLabel4.setText("Clientes Registrados");

        clients_num_display.setForeground(new java.awt.Color(163, 163, 163));
        clients_num_display.setText("X Clientes");

        jScrollPane1.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane1.setPreferredSize(new java.awt.Dimension(536, 510));
        jScrollPane1.setRequestFocusEnabled(false);

        table_clients.setBackground(new java.awt.Color(20, 20, 20));
        table_clients.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_clients.setForeground(new java.awt.Color(229, 229, 229));
        table_clients.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Documento", "Nombre o razón social", "Tipo", "Teléfono"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_clients.setFillsViewportHeight(true);
        table_clients.setGridColor(new java.awt.Color(30, 30, 30));
        table_clients.setInheritsPopupMenu(true);
        table_clients.setRowHeight(42);
        table_clients.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_clients.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_clients.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_clientsMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(table_clients);

        nota_descuento.setBackground(new java.awt.Color(26, 26, 26));
        nota_descuento.setForeground(new java.awt.Color(189, 189, 189));
        nota_descuento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        nota_descuento.setText("El descuento de cada pedido se aplica según el tipo de cliente.");
        nota_descuento.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        nota_descuento.setIconTextGap(8);
        nota_descuento.setOpaque(true);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nota_descuento, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(clients_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(clients_num_display)
                    .addComponent(jLabel7))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 496, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(nota_descuento)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(20, 20, 20));
        jPanel6.setPreferredSize(new java.awt.Dimension(392, 590));
        jPanel6.setRequestFocusEnabled(false);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Nuevo Cliente");

        jLabel6.setForeground(new java.awt.Color(163, 163, 163));
        jLabel6.setText("Tipo de documento");

        jPanel7.setPreferredSize(new java.awt.Dimension(356, 34));
        jPanel7.setLayout(new java.awt.GridLayout(1, 2));

        btn_dni.setBackground(new java.awt.Color(26, 26, 26));
        btn_dni.setForeground(new java.awt.Color(189, 189, 189));
        btn_dni.setText("DNI · 8 digitos");
        btn_dni.setAlignmentY(0.0F);
        btn_dni.setAutoscrolls(true);
        btn_dni.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_dni.setFocusPainted(false);
        btn_dni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_dniActionPerformed(evt);
            }
        });
        jPanel7.add(btn_dni);

        btn_ruc.setBackground(new java.awt.Color(26, 26, 26));
        btn_ruc.setForeground(new java.awt.Color(189, 189, 189));
        btn_ruc.setText("RUC · 11 dígitos");
        btn_ruc.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_ruc.setFocusPainted(false);
        btn_ruc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_rucActionPerformed(evt);
            }
        });
        jPanel7.add(btn_ruc);

        number_set_display.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display.setText("Teléfono");

        number_set_display1.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display1.setText("Número de DNI");

        text_correo.setBackground(new java.awt.Color(26, 26, 26));
        text_correo.setForeground(new java.awt.Color(255, 255, 255));
        text_correo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_correo.setCaretColor(new java.awt.Color(255, 45, 149));
        text_correo.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_correo.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_ruc_dni.setBackground(new java.awt.Color(26, 26, 26));
        text_ruc_dni.setForeground(new java.awt.Color(255, 255, 255));
        text_ruc_dni.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_ruc_dni.setCaretColor(new java.awt.Color(255, 45, 149));
        text_ruc_dni.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_ruc_dni.setSelectionColor(new java.awt.Color(255, 45, 149));
        text_ruc_dni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                text_ruc_dniKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                text_ruc_dniKeyTyped(evt);
            }
        });

        aviso_documento.setForeground(new java.awt.Color(255, 92, 173));
        aviso_documento.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-alerta.png"))); // NOI18N
        aviso_documento.setText("<html>Ya existe un cliente con este RUC.<br>En su lugar se modificará su información<br>si le das a Modificar.</html>");
        aviso_documento.setIconTextGap(6);
        aviso_documento.setVerticalTextPosition(javax.swing.SwingConstants.TOP);

        number_set_display2.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display2.setText("Nombre o razón social");

        text_direccion.setBackground(new java.awt.Color(26, 26, 26));
        text_direccion.setForeground(new java.awt.Color(255, 255, 255));
        text_direccion.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_direccion.setCaretColor(new java.awt.Color(255, 45, 149));
        text_direccion.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_direccion.setSelectionColor(new java.awt.Color(255, 45, 149));

        number_set_display3.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display3.setText("Correo electronico");

        text_phone.setBackground(new java.awt.Color(26, 26, 26));
        text_phone.setForeground(new java.awt.Color(255, 255, 255));
        text_phone.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_phone.setCaretColor(new java.awt.Color(255, 45, 149));
        text_phone.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_phone.setSelectionColor(new java.awt.Color(255, 45, 149));

        number_set_display4.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display4.setText("Dirección");

        text_name.setBackground(new java.awt.Color(26, 26, 26));
        text_name.setForeground(new java.awt.Color(255, 255, 255));
        text_name.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_name.setCaretColor(new java.awt.Color(255, 45, 149));
        text_name.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_name.setSelectionColor(new java.awt.Color(255, 45, 149));

        number_set_display5.setForeground(new java.awt.Color(163, 163, 163));
        number_set_display5.setText("Tipo de cliente");

        opti_minorista.setBackground(new java.awt.Color(26, 26, 26));
        grupo_tipo_cliente.add(opti_minorista);
        opti_minorista.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_minorista.setForeground(new java.awt.Color(255, 45, 149));
        opti_minorista.setSelected(true);
        opti_minorista.setText("<html><b><font color='#BDBDBD'>Minorista</font></b><font color='#A3A3A3'>  ·  sin descuento</font></html>");
        opti_minorista.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_minorista.setBorderPainted(true);
        opti_minorista.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_minorista.setFocusPainted(false);
        opti_minorista.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                tipoClienteItemStateChanged(evt);
            }
        });

        opti_mayorista.setBackground(new java.awt.Color(26, 26, 26));
        grupo_tipo_cliente.add(opti_mayorista);
        opti_mayorista.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_mayorista.setForeground(new java.awt.Color(255, 45, 149));
        opti_mayorista.setText("<html><b><font color='#FFE600'>Mayorista</font></b><font color='#A3A3A3'>  ·  descuento desde 200 prendas</font></html>");
        opti_mayorista.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_mayorista.setBorderPainted(true);
        opti_mayorista.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_mayorista.setFocusPainted(false);
        opti_mayorista.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                tipoClienteItemStateChanged(evt);
            }
        });

        opti_insti.setBackground(new java.awt.Color(26, 26, 26));
        grupo_tipo_cliente.add(opti_insti);
        opti_insti.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_insti.setForeground(new java.awt.Color(255, 45, 149));
        opti_insti.setText("<html><b><font color='#00C2FF'>Institucional</font></b><font color='#A3A3A3'>  ·  uniformes con logo</font></html>");
        opti_insti.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_insti.setBorderPainted(true);
        opti_insti.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_insti.setFocusPainted(false);
        opti_insti.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                tipoClienteItemStateChanged(evt);
            }
        });

        btn_registrar.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar.setText("REGISTRAR");
        btn_registrar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar.setFocusPainted(false);
        btn_registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrarActionPerformed(evt);
            }
        });

        btn_modificar.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar.setText("Modificar");
        btn_modificar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar.setFocusPainted(false);
        btn_modificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificarActionPerformed(evt);
            }
        });

        btn_eliminar.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar.setText("Eliminar");
        btn_eliminar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar.setFocusPainted(false);
        btn_eliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(0, 21, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(number_set_display4)
                    .addComponent(number_set_display5)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(text_phone, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(text_correo, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(opti_minorista, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(text_direccion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 356, Short.MAX_VALUE)
                        .addComponent(opti_mayorista, javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(opti_insti, javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel6Layout.createSequentialGroup()
                            .addComponent(btn_registrar, javax.swing.GroupLayout.DEFAULT_SIZE, 114, Short.MAX_VALUE)
                            .addGap(8, 8, 8)
                            .addComponent(btn_modificar, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE)
                            .addGap(8, 8, 8)
                            .addComponent(btn_eliminar, javax.swing.GroupLayout.DEFAULT_SIZE, 113, Short.MAX_VALUE))))
                .addGap(12, 12, 12))
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(number_set_display2)
                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(number_set_display1)
                        .addGroup(jPanel6Layout.createSequentialGroup()
                            .addComponent(number_set_display)
                            .addGap(137, 137, 137)
                            .addComponent(number_set_display3))
                        .addComponent(jLabel5)
                        .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addComponent(text_ruc_dni)
                        .addComponent(aviso_documento)
                        .addComponent(text_name)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(number_set_display1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(text_ruc_dni, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(aviso_documento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(number_set_display2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(text_name, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(number_set_display)
                    .addComponent(number_set_display3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_phone, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_correo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(number_set_display4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(text_direccion, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(number_set_display5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(opti_minorista, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(opti_mayorista, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(opti_insti, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_clientesLayout = new javax.swing.GroupLayout(tab_clientes);
        tab_clientes.setLayout(tab_clientesLayout);
        tab_clientesLayout.setHorizontalGroup(
            tab_clientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_clientesLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_clientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab_clientesLayout.createSequentialGroup()
                        .addGroup(tab_clientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel2))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(tab_clientesLayout.createSequentialGroup()
                        .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
        );
        tab_clientesLayout.setVerticalGroup(
            tab_clientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_clientesLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(18, 18, 18)
                .addGroup(tab_clientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, 610, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, 610, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_clientes, "clientes");

        tab_materia.setBackground(new java.awt.Color(11, 11, 11));

        jLabel10.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Materia Prima");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(163, 163, 163));
        jLabel11.setText("Telas, insumos y avíos, servicios de acabado y paquetes promocionales.");

        jPanel8.setPreferredSize(new java.awt.Dimension(600, 34));
        jPanel8.setLayout(new java.awt.GridLayout(1, 4));

        btn_telas.setBackground(new java.awt.Color(255, 45, 149));
        btn_telas.setForeground(new java.awt.Color(11, 11, 11));
        btn_telas.setText("Telas");
        btn_telas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_telas.setFocusPainted(false);
        btn_telas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_telasActionPerformed(evt);
            }
        });
        jPanel8.add(btn_telas);

        btn_insumos.setBackground(new java.awt.Color(26, 26, 26));
        btn_insumos.setForeground(new java.awt.Color(189, 189, 189));
        btn_insumos.setText("Insumos y avíos");
        btn_insumos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_insumos.setFocusPainted(false);
        btn_insumos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_insumosActionPerformed(evt);
            }
        });
        jPanel8.add(btn_insumos);

        btn_servicios.setBackground(new java.awt.Color(26, 26, 26));
        btn_servicios.setForeground(new java.awt.Color(189, 189, 189));
        btn_servicios.setText("Servicios de acabado");
        btn_servicios.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_servicios.setFocusPainted(false);
        btn_servicios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_serviciosActionPerformed(evt);
            }
        });
        jPanel8.add(btn_servicios);

        btn_paquetes.setBackground(new java.awt.Color(26, 26, 26));
        btn_paquetes.setForeground(new java.awt.Color(189, 189, 189));
        btn_paquetes.setText("Paquetes");
        btn_paquetes.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_paquetes.setFocusPainted(false);
        btn_paquetes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_paquetesActionPerformed(evt);
            }
        });
        jPanel8.add(btn_paquetes);


        jSeparator2.setBackground(new java.awt.Color(36, 36, 36));
        jSeparator2.setForeground(new java.awt.Color(36, 36, 36));

        jPanel20.setBackground(new java.awt.Color(11, 11, 11));
        jPanel20.setLayout(new java.awt.CardLayout());

        tab_telas.setBackground(new java.awt.Color(11, 11, 11));

        jPanel9.setBackground(new java.awt.Color(20, 20, 20));
        jPanel9.setPreferredSize(new java.awt.Dimension(576, 544));

        jLabel12.setForeground(new java.awt.Color(163, 163, 163));
        jLabel12.setText("Telas Registradas");

        telas_num_display.setForeground(new java.awt.Color(163, 163, 163));
        telas_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        telas_num_display.setText("X Telas");

        jScrollPane2.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane2.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_telas.setBackground(new java.awt.Color(20, 20, 20));
        table_telas.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_telas.setForeground(new java.awt.Color(229, 229, 229));
        table_telas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Tipo", "Color", "Stock (m)", "Mínimo (m)", "Costo por m"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_telas.setFillsViewportHeight(true);
        table_telas.setGridColor(new java.awt.Color(30, 30, 30));
        table_telas.setRowHeight(42);
        table_telas.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_telas.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_telas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_telasMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(table_telas);

        jLabel13.setBackground(new java.awt.Color(26, 26, 26));
        jLabel13.setForeground(new java.awt.Color(189, 189, 189));
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel13.setText("Las telas registradas aparecen como tela principal al crear un modelo de prenda.");
        jLabel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel13.setIconTextGap(8);
        jLabel13.setOpaque(true);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(telas_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(telas_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel12.setBackground(new java.awt.Color(11, 11, 11));

        jPanel10.setBackground(new java.awt.Color(20, 20, 20));
        jPanel10.setPreferredSize(new java.awt.Dimension(392, 248));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Nueva Tela");

        jLabel15.setForeground(new java.awt.Color(163, 163, 163));
        jLabel15.setText("Tipo de tela");

        jLabel16.setForeground(new java.awt.Color(163, 163, 163));
        jLabel16.setText("Color");

        text_tipo_tela.setBackground(new java.awt.Color(26, 26, 26));
        text_tipo_tela.setForeground(new java.awt.Color(255, 255, 255));
        text_tipo_tela.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_tipo_tela.setCaretColor(new java.awt.Color(255, 45, 149));
        text_tipo_tela.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_tipo_tela.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_color_tela.setBackground(new java.awt.Color(26, 26, 26));
        text_color_tela.setForeground(new java.awt.Color(255, 255, 255));
        text_color_tela.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_color_tela.setCaretColor(new java.awt.Color(255, 45, 149));
        text_color_tela.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_color_tela.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel17.setForeground(new java.awt.Color(163, 163, 163));
        jLabel17.setText("Metros en stock");

        jLabel18.setForeground(new java.awt.Color(163, 163, 163));
        jLabel18.setText("Costo por metro (S/)");

        text_metros_tela.setBackground(new java.awt.Color(26, 26, 26));
        text_metros_tela.setForeground(new java.awt.Color(255, 255, 255));
        text_metros_tela.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_metros_tela.setCaretColor(new java.awt.Color(255, 45, 149));
        text_metros_tela.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_metros_tela.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_costo_tela.setBackground(new java.awt.Color(26, 26, 26));
        text_costo_tela.setForeground(new java.awt.Color(255, 255, 255));
        text_costo_tela.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_costo_tela.setCaretColor(new java.awt.Color(255, 45, 149));
        text_costo_tela.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_costo_tela.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel90.setForeground(new java.awt.Color(163, 163, 163));
        jLabel90.setText("Stock mínimo (m)");

        text_minimo_tela.setBackground(new java.awt.Color(26, 26, 26));
        text_minimo_tela.setForeground(new java.awt.Color(255, 255, 255));
        text_minimo_tela.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_minimo_tela.setCaretColor(new java.awt.Color(255, 45, 149));
        text_minimo_tela.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_minimo_tela.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_registrar_tela.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_tela.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_tela.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_tela.setText("REGISTRAR");
        btn_registrar_tela.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_tela.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_tela.setFocusPainted(false);
        btn_registrar_tela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_telaActionPerformed(evt);
            }
        });

        btn_modificar_tela.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_tela.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_tela.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_tela.setText("Modificar");
        btn_modificar_tela.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_tela.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_tela.setFocusPainted(false);
        btn_modificar_tela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_telaActionPerformed(evt);
            }
        });

        btn_eliminar_tela.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_tela.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_tela.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_tela.setText("Eliminar");
        btn_eliminar_tela.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_tela.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_tela.setFocusPainted(false);
        btn_eliminar_tela.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_telaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(text_tipo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_color_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 172, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel90, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(text_metros_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_minimo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_costo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(btn_registrar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_tipo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_color_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel90, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_metros_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_minimo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_costo_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_tela, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel11.setBackground(new java.awt.Color(20, 20, 20));
        jPanel11.setPreferredSize(new java.awt.Dimension(392, 280));

        jLabel19.setForeground(new java.awt.Color(163, 163, 163));
        jLabel19.setText("Insumos bajo el stock mínimo");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(138, 138, 138));
        jLabel20.setText("Aquí aparecen los insumos con stock menor al mínimo.");

        list_stock_bajo.setBackground(new java.awt.Color(20, 20, 20));
        list_stock_bajo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        list_stock_bajo.setForeground(new java.awt.Color(229, 229, 229));
        list_stock_bajo.setFixedCellHeight(34);
        list_stock_bajo.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_stock_bajo.setSelectionForeground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(list_stock_bajo, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(list_stock_bajo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_telasLayout = new javax.swing.GroupLayout(tab_telas);
        tab_telas.setLayout(tab_telasLayout);
        tab_telasLayout.setHorizontalGroup(
            tab_telasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_telasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_telasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab_telasLayout.createSequentialGroup()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_telasLayout.setVerticalGroup(
            tab_telasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_telasLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_telasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel20.add(tab_telas, "telas");

        tab_insumos.setBackground(new java.awt.Color(11, 11, 11));

        jPanel13.setBackground(new java.awt.Color(20, 20, 20));
        jPanel13.setPreferredSize(new java.awt.Dimension(576, 544));

        jLabel21.setForeground(new java.awt.Color(163, 163, 163));
        jLabel21.setText("Insumos Registrados");

        insumos_num_display.setForeground(new java.awt.Color(163, 163, 163));
        insumos_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        insumos_num_display.setText("X Insumos");

        jScrollPane3.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane3.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_insumos.setBackground(new java.awt.Color(20, 20, 20));
        table_insumos.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_insumos.setForeground(new java.awt.Color(229, 229, 229));
        table_insumos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Insumo", "Tipo", "Stock", "Stock mínimo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_insumos.setFillsViewportHeight(true);
        table_insumos.setGridColor(new java.awt.Color(30, 30, 30));
        table_insumos.setRowHeight(42);
        table_insumos.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_insumos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_insumos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_insumosMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(table_insumos);

        jLabel22.setBackground(new java.awt.Color(26, 26, 26));
        jLabel22.setForeground(new java.awt.Color(189, 189, 189));
        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel22.setText("Registra el stock mínimo de cada insumo para saber cuándo reponerlo.");
        jLabel22.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel22.setIconTextGap(8);
        jLabel22.setOpaque(true);

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(insumos_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(insumos_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel14.setBackground(new java.awt.Color(20, 20, 20));
        jPanel14.setPreferredSize(new java.awt.Dimension(392, 248));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Nuevo Insumo");

        jLabel24.setForeground(new java.awt.Color(163, 163, 163));
        jLabel24.setText("Nombre o descripción");

        text_nombre_insumo.setBackground(new java.awt.Color(26, 26, 26));
        text_nombre_insumo.setForeground(new java.awt.Color(255, 255, 255));
        text_nombre_insumo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_nombre_insumo.setCaretColor(new java.awt.Color(255, 45, 149));
        text_nombre_insumo.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_nombre_insumo.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel25.setForeground(new java.awt.Color(163, 163, 163));
        jLabel25.setText("Tipo");

        jLabel26.setForeground(new java.awt.Color(163, 163, 163));
        jLabel26.setText("Stock");

        jLabel27.setForeground(new java.awt.Color(163, 163, 163));
        jLabel27.setText("Stock mínimo");

        combo_tipo_insumo.setBackground(new java.awt.Color(26, 26, 26));
        combo_tipo_insumo.setForeground(new java.awt.Color(255, 255, 255));
        combo_tipo_insumo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Botón", "Cierre", "Etiqueta", "Hilo", "Broche", "Otro" }));

        text_stock_insumo.setBackground(new java.awt.Color(26, 26, 26));
        text_stock_insumo.setForeground(new java.awt.Color(255, 255, 255));
        text_stock_insumo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_stock_insumo.setCaretColor(new java.awt.Color(255, 45, 149));
        text_stock_insumo.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_stock_insumo.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_minimo_insumo.setBackground(new java.awt.Color(26, 26, 26));
        text_minimo_insumo.setForeground(new java.awt.Color(255, 255, 255));
        text_minimo_insumo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_minimo_insumo.setCaretColor(new java.awt.Color(255, 45, 149));
        text_minimo_insumo.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_minimo_insumo.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_registrar_insumo.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_insumo.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_insumo.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_insumo.setText("REGISTRAR");
        btn_registrar_insumo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_insumo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_insumo.setFocusPainted(false);
        btn_registrar_insumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_insumoActionPerformed(evt);
            }
        });

        btn_modificar_insumo.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_insumo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_insumo.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_insumo.setText("Modificar");
        btn_modificar_insumo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_insumo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_insumo.setFocusPainted(false);
        btn_modificar_insumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_insumoActionPerformed(evt);
            }
        });

        btn_eliminar_insumo.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_insumo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_insumo.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_insumo.setText("Eliminar");
        btn_eliminar_insumo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_insumo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_insumo.setFocusPainted(false);
        btn_eliminar_insumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_insumoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_nombre_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(combo_tipo_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_stock_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_minimo_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(btn_registrar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(text_nombre_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combo_tipo_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_stock_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_minimo_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_insumo, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_insumosLayout = new javax.swing.GroupLayout(tab_insumos);
        tab_insumos.setLayout(tab_insumosLayout);
        tab_insumosLayout.setHorizontalGroup(
            tab_insumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_insumosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_insumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab_insumosLayout.createSequentialGroup()
                        .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_insumosLayout.setVerticalGroup(
            tab_insumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_insumosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_insumosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel20.add(tab_insumos, "insumos");

        tab_servicios.setBackground(new java.awt.Color(11, 11, 11));

        jPanel15.setBackground(new java.awt.Color(20, 20, 20));
        jPanel15.setPreferredSize(new java.awt.Dimension(576, 544));

        jLabel28.setForeground(new java.awt.Color(163, 163, 163));
        jLabel28.setText("Servicios Registrados");

        servicios_num_display.setForeground(new java.awt.Color(163, 163, 163));
        servicios_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        servicios_num_display.setText("X Servicios");

        jScrollPane4.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane4.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_servicios.setBackground(new java.awt.Color(20, 20, 20));
        table_servicios.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_servicios.setForeground(new java.awt.Color(229, 229, 229));
        table_servicios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Servicio", "Precio por prenda", "Costo por prenda"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_servicios.setFillsViewportHeight(true);
        table_servicios.setGridColor(new java.awt.Color(30, 30, 30));
        table_servicios.setRowHeight(42);
        table_servicios.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_servicios.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_servicios.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_serviciosMouseReleased(evt);
            }
        });
        jScrollPane4.setViewportView(table_servicios);

        jLabel29.setBackground(new java.awt.Color(26, 26, 26));
        jLabel29.setForeground(new java.awt.Color(189, 189, 189));
        jLabel29.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel29.setText("El precio del servicio se cobra por cada prenda del pedido.");
        jLabel29.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel29.setIconTextGap(8);
        jLabel29.setOpaque(true);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(servicios_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(servicios_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel16.setBackground(new java.awt.Color(20, 20, 20));
        jPanel16.setPreferredSize(new java.awt.Dimension(392, 248));

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Nuevo Servicio");

        jLabel31.setForeground(new java.awt.Color(163, 163, 163));
        jLabel31.setText("Nombre del servicio");

        jLabel32.setForeground(new java.awt.Color(163, 163, 163));
        jLabel32.setText("Precio por prenda (S/)");

        text_nombre_servicio.setBackground(new java.awt.Color(26, 26, 26));
        text_nombre_servicio.setForeground(new java.awt.Color(255, 255, 255));
        text_nombre_servicio.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_nombre_servicio.setCaretColor(new java.awt.Color(255, 45, 149));
        text_nombre_servicio.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_nombre_servicio.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_precio_servicio.setBackground(new java.awt.Color(26, 26, 26));
        text_precio_servicio.setForeground(new java.awt.Color(255, 255, 255));
        text_precio_servicio.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_precio_servicio.setCaretColor(new java.awt.Color(255, 45, 149));
        text_precio_servicio.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_precio_servicio.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel33.setForeground(new java.awt.Color(163, 163, 163));
        jLabel33.setText("Descripción");

        text_descripcion_servicio.setBackground(new java.awt.Color(26, 26, 26));
        text_descripcion_servicio.setForeground(new java.awt.Color(255, 255, 255));
        text_descripcion_servicio.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_descripcion_servicio.setCaretColor(new java.awt.Color(255, 45, 149));
        text_descripcion_servicio.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_descripcion_servicio.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel91.setForeground(new java.awt.Color(163, 163, 163));
        jLabel91.setText("Costo por prenda (S/)");

        text_costo_servicio.setBackground(new java.awt.Color(26, 26, 26));
        text_costo_servicio.setForeground(new java.awt.Color(255, 255, 255));
        text_costo_servicio.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_costo_servicio.setCaretColor(new java.awt.Color(255, 45, 149));
        text_costo_servicio.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_costo_servicio.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_registrar_servicio.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_servicio.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_servicio.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_servicio.setText("REGISTRAR");
        btn_registrar_servicio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_servicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_servicio.setFocusPainted(false);
        btn_registrar_servicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_servicioActionPerformed(evt);
            }
        });

        btn_modificar_servicio.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_servicio.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_servicio.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_servicio.setText("Modificar");
        btn_modificar_servicio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_servicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_servicio.setFocusPainted(false);
        btn_modificar_servicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_servicioActionPerformed(evt);
            }
        });

        btn_eliminar_servicio.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_servicio.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_servicio.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_servicio.setText("Eliminar");
        btn_eliminar_servicio.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_servicio.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_servicio.setFocusPainted(false);
        btn_eliminar_servicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_servicioActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(text_nombre_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_precio_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel91, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(text_descripcion_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_costo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel16Layout.createSequentialGroup()
                        .addComponent(btn_registrar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_nombre_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_precio_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel91, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_descripcion_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_costo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_serviciosLayout = new javax.swing.GroupLayout(tab_servicios);
        tab_servicios.setLayout(tab_serviciosLayout);
        tab_serviciosLayout.setHorizontalGroup(
            tab_serviciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_serviciosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_serviciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab_serviciosLayout.createSequentialGroup()
                        .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_serviciosLayout.setVerticalGroup(
            tab_serviciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_serviciosLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_serviciosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel20.add(tab_servicios, "servicios");

        tab_paquetes.setBackground(new java.awt.Color(11, 11, 11));

        jPanel17.setBackground(new java.awt.Color(20, 20, 20));
        jPanel17.setPreferredSize(new java.awt.Dimension(576, 544));

        jLabel34.setForeground(new java.awt.Color(163, 163, 163));
        jLabel34.setText("Paquetes Registrados");

        paquetes_num_display.setForeground(new java.awt.Color(163, 163, 163));
        paquetes_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        paquetes_num_display.setText("X Paquetes");

        jScrollPane5.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane5.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_paquetes.setBackground(new java.awt.Color(20, 20, 20));
        table_paquetes.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_paquetes.setForeground(new java.awt.Color(229, 229, 229));
        table_paquetes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Paquete", "Ítems", "Precio promo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_paquetes.setFillsViewportHeight(true);
        table_paquetes.setGridColor(new java.awt.Color(30, 30, 30));
        table_paquetes.setRowHeight(42);
        table_paquetes.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_paquetes.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_paquetes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_paquetesMouseReleased(evt);
            }
        });
        jScrollPane5.setViewportView(table_paquetes);

        jLabel35.setBackground(new java.awt.Color(26, 26, 26));
        jLabel35.setForeground(new java.awt.Color(189, 189, 189));
        jLabel35.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel35.setText("Al agregar un paquete a un pedido se cobra su precio promocional.");
        jLabel35.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel35.setIconTextGap(8);
        jLabel35.setOpaque(true);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(paquetes_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, 536, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paquetes_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel35, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel19.setBackground(new java.awt.Color(20, 20, 20));
        jPanel19.setPreferredSize(new java.awt.Dimension(392, 544));

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("Nuevo Paquete");

        jLabel37.setForeground(new java.awt.Color(163, 163, 163));
        jLabel37.setText("Nombre del paquete");

        text_nombre_paquete.setBackground(new java.awt.Color(26, 26, 26));
        text_nombre_paquete.setForeground(new java.awt.Color(255, 255, 255));
        text_nombre_paquete.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_nombre_paquete.setCaretColor(new java.awt.Color(255, 45, 149));
        text_nombre_paquete.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_nombre_paquete.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel38.setForeground(new java.awt.Color(163, 163, 163));
        jLabel38.setText("Prendas y servicios incluidos");

        jScrollPane6.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane6.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_items_paquete.setBackground(new java.awt.Color(20, 20, 20));
        table_items_paquete.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_items_paquete.setForeground(new java.awt.Color(229, 229, 229));
        table_items_paquete.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tipo", "Nombre", "Cant.", "Precio normal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_items_paquete.setFillsViewportHeight(true);
        table_items_paquete.setGridColor(new java.awt.Color(30, 30, 30));
        table_items_paquete.setRowHeight(30);
        table_items_paquete.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_items_paquete.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_items_paquete.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_items_paqueteMouseReleased(evt);
            }
        });
        jScrollPane6.setViewportView(table_items_paquete);

        combo_agregar_paquete.setBackground(new java.awt.Color(26, 26, 26));
        combo_agregar_paquete.setForeground(new java.awt.Color(189, 189, 189));
        combo_agregar_paquete.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Agregar prenda o servicio..." }));

        text_cantidad_paquete.setBackground(new java.awt.Color(26, 26, 26));
        text_cantidad_paquete.setForeground(new java.awt.Color(255, 255, 255));
        text_cantidad_paquete.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_cantidad_paquete.setText("1");
        text_cantidad_paquete.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_cantidad_paquete.setCaretColor(new java.awt.Color(255, 45, 149));
        text_cantidad_paquete.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_cantidad_paquete.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_agregar_paquete.setBackground(new java.awt.Color(31, 31, 31));
        btn_agregar_paquete.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_agregar_paquete.setForeground(new java.awt.Color(255, 255, 255));
        btn_agregar_paquete.setText("Agregar");
        btn_agregar_paquete.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_agregar_paquete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_agregar_paquete.setFocusPainted(false);
        btn_agregar_paquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_paqueteActionPerformed(evt);
            }
        });

        jLabel39.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(138, 138, 138));
        jLabel39.setText("Solo aparecen modelos activos y servicios registrados.");

        jPanel18.setBackground(new java.awt.Color(16, 16, 16));
        jPanel18.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 42)));
        jPanel18.setPreferredSize(new java.awt.Dimension(356, 74));

        jLabel40.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel40.setForeground(new java.awt.Color(163, 163, 163));
        jLabel40.setText("Suma a precio normal");

        jLabel41.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel41.setForeground(new java.awt.Color(163, 163, 163));
        jLabel41.setText("Precio promocional (S/)");

        suma_normal_display.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        suma_normal_display.setForeground(new java.awt.Color(163, 163, 163));
        suma_normal_display.setText("S/ 0.00");

        text_precio_promo.setBackground(new java.awt.Color(26, 26, 26));
        text_precio_promo.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        text_precio_promo.setForeground(new java.awt.Color(255, 255, 255));
        text_precio_promo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_precio_promo.setCaretColor(new java.awt.Color(255, 45, 149));
        text_precio_promo.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_precio_promo.setSelectionColor(new java.awt.Color(255, 45, 149));

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel18Layout.createSequentialGroup()
                        .addComponent(suma_normal_display, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_precio_promo, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel40, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel41, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(suma_normal_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_precio_promo, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_registrar_paquete.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_paquete.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_paquete.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_paquete.setText("REGISTRAR");
        btn_registrar_paquete.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_paquete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_paquete.setFocusPainted(false);
        btn_registrar_paquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_paqueteActionPerformed(evt);
            }
        });

        btn_modificar_paquete.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_paquete.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_paquete.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_paquete.setText("Modificar");
        btn_modificar_paquete.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_paquete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_paquete.setFocusPainted(false);
        btn_modificar_paquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_paqueteActionPerformed(evt);
            }
        });

        btn_eliminar_paquete.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_paquete.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_paquete.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_paquete.setText("Eliminar");
        btn_eliminar_paquete.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_paquete.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_paquete.setFocusPainted(false);
        btn_eliminar_paquete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_paqueteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_nombre_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addComponent(combo_agregar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_cantidad_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(btn_agregar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, 356, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel19Layout.createSequentialGroup()
                        .addComponent(btn_registrar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 114, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(text_nombre_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel38, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combo_agregar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_cantidad_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_agregar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_paquetesLayout = new javax.swing.GroupLayout(tab_paquetes);
        tab_paquetes.setLayout(tab_paquetesLayout);
        tab_paquetesLayout.setHorizontalGroup(
            tab_paquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_paquetesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_paquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tab_paquetesLayout.createSequentialGroup()
                        .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, 576, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_paquetesLayout.setVerticalGroup(
            tab_paquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_paquetesLayout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(tab_paquetesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel20.add(tab_paquetes, "paquetes");


        javax.swing.GroupLayout tab_materiaLayout = new javax.swing.GroupLayout(tab_materia);
        tab_materia.setLayout(tab_materiaLayout);
        tab_materiaLayout.setHorizontalGroup(
            tab_materiaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_materiaLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_materiaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_materiaLayout.setVerticalGroup(
            tab_materiaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_materiaLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_materia, "materia");

        tab_pedidos.setBackground(new java.awt.Color(11, 11, 11));

        jLabel64.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel64.setForeground(new java.awt.Color(255, 255, 255));
        jLabel64.setText("Pedidos");

        jLabel65.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel65.setForeground(new java.awt.Color(163, 163, 163));
        jLabel65.setText("Registra pedidos de producción validando tela, insumos y capacidad de planta.");

        jPanel26.setBackground(new java.awt.Color(20, 20, 20));
        jPanel26.setPreferredSize(new java.awt.Dimension(448, 610));

        jLabel66.setForeground(new java.awt.Color(163, 163, 163));
        jLabel66.setText("Pedidos Registrados");

        pedidos_num_display.setForeground(new java.awt.Color(163, 163, 163));
        pedidos_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pedidos_num_display.setText("X Pedidos");

        jScrollPane8.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane8.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_pedidos.setBackground(new java.awt.Color(20, 20, 20));
        table_pedidos.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_pedidos.setForeground(new java.awt.Color(229, 229, 229));
        table_pedidos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Cliente", "Entrega", "Prendas", "Total", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_pedidos.setFillsViewportHeight(true);
        table_pedidos.setGridColor(new java.awt.Color(30, 30, 30));
        table_pedidos.setRowHeight(42);
        table_pedidos.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_pedidos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_pedidos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_pedidosMouseReleased(evt);
            }
        });
        jScrollPane8.setViewportView(table_pedidos);

        jLabel67.setBackground(new java.awt.Color(26, 26, 26));
        jLabel67.setForeground(new java.awt.Color(189, 189, 189));
        jLabel67.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel67.setText("Un pedido solo se registra si pasa todas las validaciones.");
        jLabel67.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel67.setIconTextGap(8);
        jLabel67.setOpaque(true);

        javax.swing.GroupLayout jPanel26Layout = new javax.swing.GroupLayout(jPanel26);
        jPanel26.setLayout(jPanel26Layout);
        jPanel26Layout.setHorizontalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel26Layout.createSequentialGroup()
                        .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, 272, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pedidos_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel67, javax.swing.GroupLayout.PREFERRED_SIZE, 408, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel26Layout.setVerticalGroup(
            jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel26Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel26Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel66, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pedidos_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel67, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel31.setBackground(new java.awt.Color(11, 11, 11));
        jPanel31.setPreferredSize(new java.awt.Dimension(520, 610));
        jPanel31.setLayout(new java.awt.CardLayout());

        jPanel28.setBackground(new java.awt.Color(20, 20, 20));
        jPanel28.setPreferredSize(new java.awt.Dimension(520, 610));

        jLabel68.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(255, 255, 255));
        jLabel68.setText("Nuevo Pedido");

        pedido_num_display.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        pedido_num_display.setForeground(new java.awt.Color(255, 45, 149));
        pedido_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pedido_num_display.setText("N° 0001");

        jLabel69.setForeground(new java.awt.Color(163, 163, 163));
        jLabel69.setText("Cliente");

        jLabel70.setForeground(new java.awt.Color(163, 163, 163));
        jLabel70.setText("Fecha de entrega");

        combo_cliente_pedido.setBackground(new java.awt.Color(26, 26, 26));
        combo_cliente_pedido.setForeground(new java.awt.Color(255, 255, 255));
        combo_cliente_pedido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elige un cliente..." }));
        combo_cliente_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_cliente_pedidoActionPerformed(evt);
            }
        });

        text_entrega_pedido.setBackground(new java.awt.Color(26, 26, 26));
        text_entrega_pedido.setForeground(new java.awt.Color(255, 255, 255));
        text_entrega_pedido.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_entrega_pedido.setCaretColor(new java.awt.Color(255, 45, 149));
        text_entrega_pedido.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_entrega_pedido.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel71.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(138, 138, 138));
        jLabel71.setText("Fecha como dd/mm/aaaa. Mínimo 50 prendas y 7 días para la entrega.");

        jLabel72.setForeground(new java.awt.Color(163, 163, 163));
        jLabel72.setText("Prendas del pedido");

        jLabel73.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel73.setForeground(new java.awt.Color(138, 138, 138));
        jLabel73.setText("Modelo");

        jLabel74.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(138, 138, 138));
        jLabel74.setText("Color");

        jLabel75.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel75.setForeground(new java.awt.Color(138, 138, 138));
        jLabel75.setText("Talla");

        jLabel76.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel76.setForeground(new java.awt.Color(138, 138, 138));
        jLabel76.setText("Cant.");

        combo_modelo_pedido.setBackground(new java.awt.Color(26, 26, 26));
        combo_modelo_pedido.setForeground(new java.awt.Color(255, 255, 255));
        combo_modelo_pedido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elige un modelo..." }));
        combo_modelo_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                combo_modelo_pedidoActionPerformed(evt);
            }
        });

        combo_color_pedido.setBackground(new java.awt.Color(26, 26, 26));
        combo_color_pedido.setForeground(new java.awt.Color(255, 255, 255));
        combo_color_pedido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Color..." }));

        combo_talla_pedido.setBackground(new java.awt.Color(26, 26, 26));
        combo_talla_pedido.setForeground(new java.awt.Color(255, 255, 255));
        combo_talla_pedido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "S", "M", "L", "XL" }));

        text_cantidad_pedido.setBackground(new java.awt.Color(26, 26, 26));
        text_cantidad_pedido.setForeground(new java.awt.Color(255, 255, 255));
        text_cantidad_pedido.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_cantidad_pedido.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_cantidad_pedido.setCaretColor(new java.awt.Color(255, 45, 149));
        text_cantidad_pedido.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_cantidad_pedido.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_agregar_detalle.setBackground(new java.awt.Color(31, 31, 31));
        btn_agregar_detalle.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_agregar_detalle.setForeground(new java.awt.Color(255, 255, 255));
        btn_agregar_detalle.setText("Agregar");
        btn_agregar_detalle.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_agregar_detalle.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_agregar_detalle.setFocusPainted(false);
        btn_agregar_detalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_detalleActionPerformed(evt);
            }
        });

        jScrollPane9.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane9.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_detalle_pedido.setBackground(new java.awt.Color(20, 20, 20));
        table_detalle_pedido.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_detalle_pedido.setForeground(new java.awt.Color(229, 229, 229));
        table_detalle_pedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Modelo", "Color", "Talla", "Cant.", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_detalle_pedido.setFillsViewportHeight(true);
        table_detalle_pedido.setGridColor(new java.awt.Color(30, 30, 30));
        table_detalle_pedido.setRowHeight(28);
        table_detalle_pedido.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_detalle_pedido.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_detalle_pedido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_detalle_pedidoMouseReleased(evt);
            }
        });
        jScrollPane9.setViewportView(table_detalle_pedido);

        jLabel77.setForeground(new java.awt.Color(163, 163, 163));
        jLabel77.setText("Servicios de acabado y paquetes");

        combo_extra_pedido.setBackground(new java.awt.Color(26, 26, 26));
        combo_extra_pedido.setForeground(new java.awt.Color(255, 255, 255));
        combo_extra_pedido.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Agregar servicio o paquete..." }));

        text_cantidad_extra.setBackground(new java.awt.Color(26, 26, 26));
        text_cantidad_extra.setForeground(new java.awt.Color(255, 255, 255));
        text_cantidad_extra.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_cantidad_extra.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_cantidad_extra.setCaretColor(new java.awt.Color(255, 45, 149));
        text_cantidad_extra.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_cantidad_extra.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_agregar_extra.setBackground(new java.awt.Color(31, 31, 31));
        btn_agregar_extra.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_agregar_extra.setForeground(new java.awt.Color(255, 255, 255));
        btn_agregar_extra.setText("Agregar");
        btn_agregar_extra.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_agregar_extra.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_agregar_extra.setFocusPainted(false);
        btn_agregar_extra.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_agregar_extraActionPerformed(evt);
            }
        });

        jScrollPane10.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane10.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_extras_pedido.setBackground(new java.awt.Color(20, 20, 20));
        table_extras_pedido.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_extras_pedido.setForeground(new java.awt.Color(229, 229, 229));
        table_extras_pedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Tipo", "Nombre", "Cant.", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_extras_pedido.setFillsViewportHeight(true);
        table_extras_pedido.setGridColor(new java.awt.Color(30, 30, 30));
        table_extras_pedido.setRowHeight(28);
        table_extras_pedido.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_extras_pedido.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_extras_pedido.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_extras_pedidoMouseReleased(evt);
            }
        });
        jScrollPane10.setViewportView(table_extras_pedido);

        jPanel27.setBackground(new java.awt.Color(16, 16, 16));
        jPanel27.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 42)));
        jPanel27.setPreferredSize(new java.awt.Dimension(476, 58));

        jLabel78.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(138, 138, 138));
        jLabel78.setText("Total de prendas");

        descuento_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        descuento_display.setForeground(new java.awt.Color(138, 138, 138));
        descuento_display.setText("Total del pedido");

        total_prendas_display.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        total_prendas_display.setForeground(new java.awt.Color(255, 255, 255));
        total_prendas_display.setText("0");

        total_pedido_display.setFont(new java.awt.Font("Segoe UI Semibold", 0, 18)); // NOI18N
        total_pedido_display.setForeground(new java.awt.Color(255, 255, 255));
        total_pedido_display.setText("S/ 0.00");

        javax.swing.GroupLayout jPanel27Layout = new javax.swing.GroupLayout(jPanel27);
        jPanel27.setLayout(jPanel27Layout);
        jPanel27Layout.setHorizontalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel27Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel27Layout.createSequentialGroup()
                        .addComponent(jLabel78, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(descuento_display, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel27Layout.createSequentialGroup()
                        .addComponent(total_prendas_display, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(total_pedido_display, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel27Layout.setVerticalGroup(
            jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel27Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel78, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(descuento_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2, 2, 2)
                .addGroup(jPanel27Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(total_prendas_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(total_pedido_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_registrar_pedido.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_pedido.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_pedido.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_pedido.setText("REGISTRAR PEDIDO");
        btn_registrar_pedido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_pedido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_pedido.setFocusPainted(false);
        btn_registrar_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_pedidoActionPerformed(evt);
            }
        });

        btn_limpiar_pedido.setBackground(new java.awt.Color(31, 31, 31));
        btn_limpiar_pedido.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_limpiar_pedido.setForeground(new java.awt.Color(255, 255, 255));
        btn_limpiar_pedido.setText("Limpiar");
        btn_limpiar_pedido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_limpiar_pedido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_limpiar_pedido.setFocusPainted(false);
        btn_limpiar_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_limpiar_pedidoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel28Layout = new javax.swing.GroupLayout(jPanel28);
        jPanel28.setLayout(jPanel28Layout);
        jPanel28Layout.setHorizontalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(jLabel68, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pedido_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(combo_cliente_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_entrega_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel74, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(combo_modelo_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(combo_color_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(combo_talla_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_cantidad_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(btn_agregar_detalle, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel77, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(combo_extra_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 332, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_cantidad_extra, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(btn_agregar_extra, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel27, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel28Layout.createSequentialGroup()
                        .addComponent(btn_registrar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_limpiar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel28Layout.setVerticalGroup(
            jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel28Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel68, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pedido_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel70, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combo_cliente_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_entrega_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel72, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel74, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combo_modelo_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_color_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_talla_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_cantidad_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_agregar_detalle, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jLabel77, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(combo_extra_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_cantidad_extra, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_agregar_extra, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(jPanel27, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel28Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_limpiar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel31.add(jPanel28, "nuevo");

        jPanel30.setBackground(new java.awt.Color(20, 20, 20));
        jPanel30.setPreferredSize(new java.awt.Dimension(520, 610));

        seguimiento_titulo_display.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        seguimiento_titulo_display.setForeground(new java.awt.Color(255, 255, 255));
        seguimiento_titulo_display.setText("Pedido N° 0001");

        estado_pedido_display.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        estado_pedido_display.setForeground(new java.awt.Color(0, 194, 255));
        estado_pedido_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        estado_pedido_display.setText("Registrado");

        jLabel79.setForeground(new java.awt.Color(163, 163, 163));
        jLabel79.setText("Cliente");

        jLabel80.setForeground(new java.awt.Color(163, 163, 163));
        jLabel80.setText("Entrega");

        cliente_seg_display.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cliente_seg_display.setForeground(new java.awt.Color(255, 255, 255));
        cliente_seg_display.setText("Cliente");

        entrega_seg_display.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        entrega_seg_display.setForeground(new java.awt.Color(255, 255, 255));
        entrega_seg_display.setText("01/01/2026");

        jLabel81.setForeground(new java.awt.Color(163, 163, 163));
        jLabel81.setText("Prendas");

        jLabel82.setForeground(new java.awt.Color(163, 163, 163));
        jLabel82.setText("Total");

        prendas_seg_display.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        prendas_seg_display.setForeground(new java.awt.Color(255, 255, 255));
        prendas_seg_display.setText("0");

        total_seg_display.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        total_seg_display.setForeground(new java.awt.Color(255, 255, 255));
        total_seg_display.setText("S/ 0.00");

        jLabel83.setForeground(new java.awt.Color(163, 163, 163));
        jLabel83.setText("Adelanto (50%)");

        adelanto_display.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        adelanto_display.setForeground(new java.awt.Color(255, 255, 255));
        adelanto_display.setText("S/ 0.00 - Pendiente");

        btn_avanzar_pedido.setBackground(new java.awt.Color(255, 45, 149));
        btn_avanzar_pedido.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_avanzar_pedido.setForeground(new java.awt.Color(11, 11, 11));
        btn_avanzar_pedido.setText("REGISTRAR ADELANTO 50%");
        btn_avanzar_pedido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_avanzar_pedido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_avanzar_pedido.setFocusPainted(false);
        btn_avanzar_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_avanzar_pedidoActionPerformed(evt);
            }
        });

        jPanel29.setBackground(new java.awt.Color(16, 16, 16));
        jPanel29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 42)));
        jPanel29.setPreferredSize(new java.awt.Dimension(476, 96));

        jLabel84.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel84.setForeground(new java.awt.Color(138, 138, 138));
        jLabel84.setText("Control de calidad: prendas defectuosas por talla");

        jLabel85.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel85.setForeground(new java.awt.Color(138, 138, 138));
        jLabel85.setText("S");

        jLabel86.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel86.setForeground(new java.awt.Color(138, 138, 138));
        jLabel86.setText("M");

        jLabel87.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel87.setForeground(new java.awt.Color(138, 138, 138));
        jLabel87.setText("L");

        jLabel88.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel88.setForeground(new java.awt.Color(138, 138, 138));
        jLabel88.setText("XL");

        text_defecto_s.setBackground(new java.awt.Color(26, 26, 26));
        text_defecto_s.setForeground(new java.awt.Color(255, 255, 255));
        text_defecto_s.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_defecto_s.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_defecto_s.setCaretColor(new java.awt.Color(255, 45, 149));
        text_defecto_s.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_defecto_s.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_defecto_m.setBackground(new java.awt.Color(26, 26, 26));
        text_defecto_m.setForeground(new java.awt.Color(255, 255, 255));
        text_defecto_m.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_defecto_m.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_defecto_m.setCaretColor(new java.awt.Color(255, 45, 149));
        text_defecto_m.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_defecto_m.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_defecto_l.setBackground(new java.awt.Color(26, 26, 26));
        text_defecto_l.setForeground(new java.awt.Color(255, 255, 255));
        text_defecto_l.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_defecto_l.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_defecto_l.setCaretColor(new java.awt.Color(255, 45, 149));
        text_defecto_l.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_defecto_l.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_defecto_xl.setBackground(new java.awt.Color(26, 26, 26));
        text_defecto_xl.setForeground(new java.awt.Color(255, 255, 255));
        text_defecto_xl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_defecto_xl.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_defecto_xl.setCaretColor(new java.awt.Color(255, 45, 149));
        text_defecto_xl.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_defecto_xl.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_registrar_calidad.setBackground(new java.awt.Color(31, 31, 31));
        btn_registrar_calidad.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_registrar_calidad.setForeground(new java.awt.Color(255, 255, 255));
        btn_registrar_calidad.setText("Registrar");
        btn_registrar_calidad.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_registrar_calidad.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_calidad.setFocusPainted(false);
        btn_registrar_calidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_calidadActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel29Layout = new javax.swing.GroupLayout(jPanel29);
        jPanel29.setLayout(jPanel29Layout);
        jPanel29Layout.setHorizontalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel29Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel84, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel29Layout.createSequentialGroup()
                        .addComponent(jLabel85, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel86, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel87, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(jLabel88, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel29Layout.createSequentialGroup()
                        .addComponent(text_defecto_s, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_defecto_m, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_defecto_l, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_defecto_xl, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(btn_registrar_calidad, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel29Layout.setVerticalGroup(
            jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel29Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel84, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel85, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel86, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel87, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel88, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel29Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_defecto_s, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_defecto_m, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_defecto_l, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_defecto_xl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_registrar_calidad, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel89.setForeground(new java.awt.Color(163, 163, 163));
        jLabel89.setText("Historial");

        jScrollPane11.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane11.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_historial_pedido.setBackground(new java.awt.Color(20, 20, 20));
        table_historial_pedido.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_historial_pedido.setForeground(new java.awt.Color(229, 229, 229));
        table_historial_pedido.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha", "Estado", "Detalle", "Usuario"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_historial_pedido.setFillsViewportHeight(true);
        table_historial_pedido.setGridColor(new java.awt.Color(30, 30, 30));
        table_historial_pedido.setRowHeight(28);
        table_historial_pedido.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_historial_pedido.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane11.setViewportView(table_historial_pedido);

        btn_cancelar_pedido.setBackground(new java.awt.Color(20, 20, 20));
        btn_cancelar_pedido.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_cancelar_pedido.setForeground(new java.awt.Color(255, 45, 149));
        btn_cancelar_pedido.setText("Cancelar pedido");
        btn_cancelar_pedido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_cancelar_pedido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_cancelar_pedido.setFocusPainted(false);
        btn_cancelar_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_cancelar_pedidoActionPerformed(evt);
            }
        });

        btn_nuevo_pedido.setBackground(new java.awt.Color(31, 31, 31));
        btn_nuevo_pedido.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_nuevo_pedido.setForeground(new java.awt.Color(255, 255, 255));
        btn_nuevo_pedido.setText("Nuevo pedido");
        btn_nuevo_pedido.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_nuevo_pedido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_nuevo_pedido.setFocusPainted(false);
        btn_nuevo_pedido.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_nuevo_pedidoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel30Layout = new javax.swing.GroupLayout(jPanel30);
        jPanel30.setLayout(jPanel30Layout);
        jPanel30Layout.setHorizontalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(seguimiento_titulo_display, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(estado_pedido_display, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(jLabel79, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jLabel80, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(cliente_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(entrega_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(jLabel81, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jLabel82, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(prendas_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(total_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel83, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(adelanto_display, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_avanzar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel29, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel89, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 476, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel30Layout.createSequentialGroup()
                        .addComponent(btn_cancelar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_nuevo_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 234, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel30Layout.setVerticalGroup(
            jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel30Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(seguimiento_titulo_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(estado_pedido_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel79, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel80, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cliente_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(entrega_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel81, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel82, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(prendas_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(total_seg_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(jLabel83, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(adelanto_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(btn_avanzar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel29, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel89, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(jPanel30Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_cancelar_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_nuevo_pedido, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel31.add(jPanel30, "seguimiento");


        javax.swing.GroupLayout tab_pedidosLayout = new javax.swing.GroupLayout(tab_pedidos);
        tab_pedidos.setLayout(tab_pedidosLayout);
        tab_pedidosLayout.setHorizontalGroup(
            tab_pedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_pedidosLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_pedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tab_pedidosLayout.createSequentialGroup()
                        .addComponent(jPanel26, javax.swing.GroupLayout.PREFERRED_SIZE, 448, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel31, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_pedidosLayout.setVerticalGroup(
            tab_pedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_pedidosLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(tab_pedidosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel26, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel31, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_pedidos, "pedidos");

        tab_reportes.setBackground(new java.awt.Color(11, 11, 11));

        jLabel92.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel92.setForeground(new java.awt.Color(255, 255, 255));
        jLabel92.setText("Reportes Gerenciales");

        jLabel93.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel93.setForeground(new java.awt.Color(163, 163, 163));
        jLabel93.setText("Informes para la toma de decisiones, generados con los pedidos, la materia prima y el personal registrados.");

        jPanel32.setPreferredSize(new java.awt.Dimension(528, 34));
        jPanel32.setLayout(new java.awt.GridLayout(1, 4));

        btn_reporte_produccion.setBackground(new java.awt.Color(255, 45, 149));
        btn_reporte_produccion.setForeground(new java.awt.Color(11, 11, 11));
        btn_reporte_produccion.setText("Producción");
        btn_reporte_produccion.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_reporte_produccion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_reporte_produccion.setFocusPainted(false);
        btn_reporte_produccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_reporte_produccionActionPerformed(evt);
            }
        });
        jPanel32.add(btn_reporte_produccion);

        btn_reporte_consumo.setBackground(new java.awt.Color(26, 26, 26));
        btn_reporte_consumo.setForeground(new java.awt.Color(189, 189, 189));
        btn_reporte_consumo.setText("Consumo y stock");
        btn_reporte_consumo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_reporte_consumo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_reporte_consumo.setFocusPainted(false);
        btn_reporte_consumo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_reporte_consumoActionPerformed(evt);
            }
        });
        jPanel32.add(btn_reporte_consumo);

        btn_reporte_personal.setBackground(new java.awt.Color(26, 26, 26));
        btn_reporte_personal.setForeground(new java.awt.Color(189, 189, 189));
        btn_reporte_personal.setText("Personal");
        btn_reporte_personal.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_reporte_personal.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_reporte_personal.setFocusPainted(false);
        btn_reporte_personal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_reporte_personalActionPerformed(evt);
            }
        });
        jPanel32.add(btn_reporte_personal);

        btn_reporte_ingresos.setBackground(new java.awt.Color(26, 26, 26));
        btn_reporte_ingresos.setForeground(new java.awt.Color(189, 189, 189));
        btn_reporte_ingresos.setText("Ingresos y margen");
        btn_reporte_ingresos.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_reporte_ingresos.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_reporte_ingresos.setFocusPainted(false);
        btn_reporte_ingresos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_reporte_ingresosActionPerformed(evt);
            }
        });
        jPanel32.add(btn_reporte_ingresos);


        jLabel94.setForeground(new java.awt.Color(163, 163, 163));
        jLabel94.setText("Desde");

        text_desde_reporte.setBackground(new java.awt.Color(26, 26, 26));
        text_desde_reporte.setForeground(new java.awt.Color(255, 255, 255));
        text_desde_reporte.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_desde_reporte.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_desde_reporte.setCaretColor(new java.awt.Color(255, 45, 149));
        text_desde_reporte.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_desde_reporte.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel95.setForeground(new java.awt.Color(163, 163, 163));
        jLabel95.setText("Hasta");

        text_hasta_reporte.setBackground(new java.awt.Color(26, 26, 26));
        text_hasta_reporte.setForeground(new java.awt.Color(255, 255, 255));
        text_hasta_reporte.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        text_hasta_reporte.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_hasta_reporte.setCaretColor(new java.awt.Color(255, 45, 149));
        text_hasta_reporte.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_hasta_reporte.setSelectionColor(new java.awt.Color(255, 45, 149));

        btn_generar_reporte.setBackground(new java.awt.Color(255, 45, 149));
        btn_generar_reporte.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_generar_reporte.setForeground(new java.awt.Color(11, 11, 11));
        btn_generar_reporte.setText("GENERAR");
        btn_generar_reporte.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_generar_reporte.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_generar_reporte.setFocusPainted(false);
        btn_generar_reporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_generar_reporteActionPerformed(evt);
            }
        });

        jSeparator3.setBackground(new java.awt.Color(36, 36, 36));
        jSeparator3.setForeground(new java.awt.Color(36, 36, 36));

        jPanel43.setBackground(new java.awt.Color(11, 11, 11));
        jPanel43.setLayout(new java.awt.CardLayout());

        jPanel34.setBackground(new java.awt.Color(11, 11, 11));

        jPanel33.setBackground(new java.awt.Color(20, 20, 20));
        jPanel33.setPreferredSize(new java.awt.Dimension(984, 544));

        jLabel96.setForeground(new java.awt.Color(163, 163, 163));
        jLabel96.setText("Producción por modelo, talla y color");

        jScrollPane12.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane12.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_reporte_produccion.setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_produccion.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_reporte_produccion.setForeground(new java.awt.Color(229, 229, 229));
        table_reporte_produccion.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Modelo", "Color", "S", "M", "L", "XL", "Total"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_reporte_produccion.setFillsViewportHeight(true);
        table_reporte_produccion.setGridColor(new java.awt.Color(30, 30, 30));
        table_reporte_produccion.setRowHeight(34);
        table_reporte_produccion.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_reporte_produccion.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane12.setViewportView(table_reporte_produccion);

        javax.swing.GroupLayout jPanel33Layout = new javax.swing.GroupLayout(jPanel33);
        jPanel33.setLayout(jPanel33Layout);
        jPanel33Layout.setHorizontalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel33Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel96, javax.swing.GroupLayout.PREFERRED_SIZE, 944, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 944, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel33Layout.setVerticalGroup(
            jPanel33Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel33Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel96, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel34Layout = new javax.swing.GroupLayout(jPanel34);
        jPanel34.setLayout(jPanel34Layout);
        jPanel34Layout.setHorizontalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel34Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel33, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel34Layout.setVerticalGroup(
            jPanel34Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel34Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel33, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel43.add(jPanel34, "produccion");

        jPanel37.setBackground(new java.awt.Color(11, 11, 11));

        jPanel35.setBackground(new java.awt.Color(20, 20, 20));
        jPanel35.setPreferredSize(new java.awt.Dimension(600, 544));

        jLabel97.setForeground(new java.awt.Color(163, 163, 163));
        jLabel97.setText("Consumo de tela, merma y prendas defectuosas por pedido");

        jScrollPane13.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane13.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_reporte_consumo.setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_consumo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_reporte_consumo.setForeground(new java.awt.Color(229, 229, 229));
        table_reporte_consumo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N° de pedido", "Tela (m)", "Merma (m)", "Defectuosas"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_reporte_consumo.setFillsViewportHeight(true);
        table_reporte_consumo.setGridColor(new java.awt.Color(30, 30, 30));
        table_reporte_consumo.setRowHeight(34);
        table_reporte_consumo.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_reporte_consumo.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane13.setViewportView(table_reporte_consumo);

        javax.swing.GroupLayout jPanel35Layout = new javax.swing.GroupLayout(jPanel35);
        jPanel35.setLayout(jPanel35Layout);
        jPanel35Layout.setHorizontalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel35Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel97, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel35Layout.setVerticalGroup(
            jPanel35Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel35Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel97, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel36.setBackground(new java.awt.Color(20, 20, 20));
        jPanel36.setPreferredSize(new java.awt.Dimension(368, 544));

        jLabel98.setForeground(new java.awt.Color(163, 163, 163));
        jLabel98.setText("Telas e insumos bajo el mínimo");

        stock_bajo_num_display.setForeground(new java.awt.Color(163, 163, 163));
        stock_bajo_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        stock_bajo_num_display.setText("0 por reponer");

        jScrollPane14.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane14.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_stock_bajo.setBackground(new java.awt.Color(20, 20, 20));
        table_stock_bajo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_stock_bajo.setForeground(new java.awt.Color(229, 229, 229));
        table_stock_bajo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Material", "Nombre", "Stock", "Mínimo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_stock_bajo.setFillsViewportHeight(true);
        table_stock_bajo.setGridColor(new java.awt.Color(30, 30, 30));
        table_stock_bajo.setRowHeight(34);
        table_stock_bajo.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_stock_bajo.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane14.setViewportView(table_stock_bajo);

        javax.swing.GroupLayout jPanel36Layout = new javax.swing.GroupLayout(jPanel36);
        jPanel36.setLayout(jPanel36Layout);
        jPanel36Layout.setHorizontalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel36Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel36Layout.createSequentialGroup()
                        .addComponent(jLabel98, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(stock_bajo_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel36Layout.setVerticalGroup(
            jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel36Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel36Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel98, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(stock_bajo_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel37Layout = new javax.swing.GroupLayout(jPanel37);
        jPanel37.setLayout(jPanel37Layout);
        jPanel37Layout.setHorizontalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel37Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel37Layout.createSequentialGroup()
                        .addComponent(jPanel35, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel36, javax.swing.GroupLayout.PREFERRED_SIZE, 368, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel37Layout.setVerticalGroup(
            jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel37Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel37Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel35, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel36, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel43.add(jPanel37, "consumo");

        jPanel40.setBackground(new java.awt.Color(11, 11, 11));

        jPanel38.setBackground(new java.awt.Color(20, 20, 20));
        jPanel38.setPreferredSize(new java.awt.Dimension(484, 544));

        jLabel99.setForeground(new java.awt.Color(163, 163, 163));
        jLabel99.setText("Pedidos vendidos por ejecutivo");

        jScrollPane15.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane15.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_ventas_ejecutivo.setBackground(new java.awt.Color(20, 20, 20));
        table_ventas_ejecutivo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_ventas_ejecutivo.setForeground(new java.awt.Color(229, 229, 229));
        table_ventas_ejecutivo.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Ejecutivo", "Pedidos vendidos"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_ventas_ejecutivo.setFillsViewportHeight(true);
        table_ventas_ejecutivo.setGridColor(new java.awt.Color(30, 30, 30));
        table_ventas_ejecutivo.setRowHeight(34);
        table_ventas_ejecutivo.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_ventas_ejecutivo.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane15.setViewportView(table_ventas_ejecutivo);

        javax.swing.GroupLayout jPanel38Layout = new javax.swing.GroupLayout(jPanel38);
        jPanel38.setLayout(jPanel38Layout);
        jPanel38Layout.setHorizontalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel99, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel38Layout.setVerticalGroup(
            jPanel38Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel38Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel99, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel39.setBackground(new java.awt.Color(20, 20, 20));
        jPanel39.setPreferredSize(new java.awt.Dimension(484, 544));

        jLabel100.setForeground(new java.awt.Color(163, 163, 163));
        jLabel100.setText("Pedidos entregados a tiempo por jefe de producción");

        jScrollPane16.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane16.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_entregas_jefe.setBackground(new java.awt.Color(20, 20, 20));
        table_entregas_jefe.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_entregas_jefe.setForeground(new java.awt.Color(229, 229, 229));
        table_entregas_jefe.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Jefe de producción", "Entregados a tiempo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_entregas_jefe.setFillsViewportHeight(true);
        table_entregas_jefe.setGridColor(new java.awt.Color(30, 30, 30));
        table_entregas_jefe.setRowHeight(34);
        table_entregas_jefe.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_entregas_jefe.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane16.setViewportView(table_entregas_jefe);

        javax.swing.GroupLayout jPanel39Layout = new javax.swing.GroupLayout(jPanel39);
        jPanel39.setLayout(jPanel39Layout);
        jPanel39Layout.setHorizontalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel39Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel100, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel39Layout.setVerticalGroup(
            jPanel39Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel39Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel100, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane16, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel40Layout = new javax.swing.GroupLayout(jPanel40);
        jPanel40.setLayout(jPanel40Layout);
        jPanel40Layout.setHorizontalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel40Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel40Layout.createSequentialGroup()
                        .addComponent(jPanel38, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel39, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel40Layout.setVerticalGroup(
            jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel40Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel40Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel38, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel39, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel43.add(jPanel40, "personal");

        jPanel42.setBackground(new java.awt.Color(11, 11, 11));

        jPanel41.setBackground(new java.awt.Color(20, 20, 20));
        jPanel41.setPreferredSize(new java.awt.Dimension(984, 544));

        jLabel101.setForeground(new java.awt.Color(163, 163, 163));
        jLabel101.setText("Ingresos y margen por tipo de prenda, servicios de acabado y paquetes");

        jScrollPane17.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane17.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_reporte_ingresos.setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_ingresos.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_reporte_ingresos.setForeground(new java.awt.Color(229, 229, 229));
        table_reporte_ingresos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Concepto", "Ingresos (S/)", "Costo de producción (S/)", "Margen (S/)"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_reporte_ingresos.setFillsViewportHeight(true);
        table_reporte_ingresos.setGridColor(new java.awt.Color(30, 30, 30));
        table_reporte_ingresos.setRowHeight(34);
        table_reporte_ingresos.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_reporte_ingresos.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane17.setViewportView(table_reporte_ingresos);

        javax.swing.GroupLayout jPanel41Layout = new javax.swing.GroupLayout(jPanel41);
        jPanel41.setLayout(jPanel41Layout);
        jPanel41Layout.setHorizontalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel41Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel101, javax.swing.GroupLayout.PREFERRED_SIZE, 944, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, 944, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel41Layout.setVerticalGroup(
            jPanel41Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel41Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel101, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane17, javax.swing.GroupLayout.PREFERRED_SIZE, 484, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel42Layout = new javax.swing.GroupLayout(jPanel42);
        jPanel42.setLayout(jPanel42Layout);
        jPanel42Layout.setHorizontalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel42Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addGroup(jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel41, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel42Layout.setVerticalGroup(
            jPanel42Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel42Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jPanel41, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel43.add(jPanel42, "ingresos");


        javax.swing.GroupLayout tab_reportesLayout = new javax.swing.GroupLayout(tab_reportes);
        tab_reportes.setLayout(tab_reportesLayout);
        tab_reportesLayout.setHorizontalGroup(
            tab_reportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_reportesLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_reportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel92, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel93, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tab_reportesLayout.createSequentialGroup()
                        .addComponent(jPanel32, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel94, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_desde_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel95, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(6, 6, 6)
                        .addComponent(text_hasta_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(btn_generar_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel43, javax.swing.GroupLayout.PREFERRED_SIZE, 984, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_reportesLayout.setVerticalGroup(
            tab_reportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_reportesLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel92, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel93, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(tab_reportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel32, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel94, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_desde_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel95, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_hasta_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_generar_reporte, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jSeparator3, javax.swing.GroupLayout.PREFERRED_SIZE, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jPanel43, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_reportes, "reportes");

        tab_tablero.setBackground(new java.awt.Color(11, 11, 11));

        jLabel112.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel112.setForeground(new java.awt.Color(255, 255, 255));
        jLabel112.setText("Tablero de Producción");

        jLabel113.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel113.setForeground(new java.awt.Color(163, 163, 163));
        jLabel113.setText("Pedidos activos agrupados por etapa de producción, con su fecha de entrega.");

        jPanel46.setBackground(new java.awt.Color(20, 20, 20));
        jPanel46.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel115.setBackground(new java.awt.Color(189, 189, 189));
        jLabel115.setOpaque(true);

        jLabel114.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel114.setForeground(new java.awt.Color(189, 189, 189));
        jLabel114.setText("Registrado");

        registrado_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        registrado_num_display.setForeground(new java.awt.Color(138, 138, 138));
        registrado_num_display.setText("0 pedidos");

        jScrollPane19.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane19.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane19.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_registrado.setBackground(new java.awt.Color(20, 20, 20));
        list_registrado.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_registrado.setForeground(new java.awt.Color(229, 229, 229));
        list_registrado.setFixedCellHeight(64);
        list_registrado.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_registrado.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane19.setViewportView(list_registrado);

        javax.swing.GroupLayout jPanel46Layout = new javax.swing.GroupLayout(jPanel46);
        jPanel46.setLayout(jPanel46Layout);
        jPanel46Layout.setHorizontalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel46Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel115, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel114, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(registrado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel46Layout.setVerticalGroup(
            jPanel46Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel46Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel115, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel114, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(registrado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane19, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel47.setBackground(new java.awt.Color(20, 20, 20));
        jPanel47.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel117.setBackground(new java.awt.Color(0, 194, 255));
        jLabel117.setOpaque(true);

        jLabel116.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel116.setForeground(new java.awt.Color(0, 194, 255));
        jLabel116.setText("Confirmado");

        confirmado_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        confirmado_num_display.setForeground(new java.awt.Color(138, 138, 138));
        confirmado_num_display.setText("0 pedidos");

        jScrollPane20.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane20.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane20.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_confirmado.setBackground(new java.awt.Color(20, 20, 20));
        list_confirmado.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_confirmado.setForeground(new java.awt.Color(229, 229, 229));
        list_confirmado.setFixedCellHeight(64);
        list_confirmado.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_confirmado.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane20.setViewportView(list_confirmado);

        javax.swing.GroupLayout jPanel47Layout = new javax.swing.GroupLayout(jPanel47);
        jPanel47.setLayout(jPanel47Layout);
        jPanel47Layout.setHorizontalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel47Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel117, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel116, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(confirmado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel47Layout.setVerticalGroup(
            jPanel47Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel47Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel117, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel116, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(confirmado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel48.setBackground(new java.awt.Color(20, 20, 20));
        jPanel48.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel119.setBackground(new java.awt.Color(255, 230, 0));
        jLabel119.setOpaque(true);

        jLabel118.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel118.setForeground(new java.awt.Color(255, 230, 0));
        jLabel118.setText("En Corte");

        corte_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        corte_num_display.setForeground(new java.awt.Color(138, 138, 138));
        corte_num_display.setText("0 pedidos");

        jScrollPane21.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane21.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane21.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_corte.setBackground(new java.awt.Color(20, 20, 20));
        list_corte.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_corte.setForeground(new java.awt.Color(229, 229, 229));
        list_corte.setFixedCellHeight(64);
        list_corte.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_corte.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane21.setViewportView(list_corte);

        javax.swing.GroupLayout jPanel48Layout = new javax.swing.GroupLayout(jPanel48);
        jPanel48.setLayout(jPanel48Layout);
        jPanel48Layout.setHorizontalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel48Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel119, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel118, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(corte_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane21, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel48Layout.setVerticalGroup(
            jPanel48Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel48Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel119, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel118, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(corte_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane21, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel49.setBackground(new java.awt.Color(20, 20, 20));
        jPanel49.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel121.setBackground(new java.awt.Color(255, 230, 0));
        jLabel121.setOpaque(true);

        jLabel120.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel120.setForeground(new java.awt.Color(255, 230, 0));
        jLabel120.setText("En Confección");

        confeccion_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        confeccion_num_display.setForeground(new java.awt.Color(138, 138, 138));
        confeccion_num_display.setText("0 pedidos");

        jScrollPane22.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane22.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane22.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_confeccion.setBackground(new java.awt.Color(20, 20, 20));
        list_confeccion.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_confeccion.setForeground(new java.awt.Color(229, 229, 229));
        list_confeccion.setFixedCellHeight(64);
        list_confeccion.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_confeccion.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane22.setViewportView(list_confeccion);

        javax.swing.GroupLayout jPanel49Layout = new javax.swing.GroupLayout(jPanel49);
        jPanel49.setLayout(jPanel49Layout);
        jPanel49Layout.setHorizontalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel49Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel121, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel120, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(confeccion_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel49Layout.setVerticalGroup(
            jPanel49Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel49Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel121, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel120, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(confeccion_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane22, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel50.setBackground(new java.awt.Color(20, 20, 20));
        jPanel50.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel123.setBackground(new java.awt.Color(255, 230, 0));
        jLabel123.setOpaque(true);

        jLabel122.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel122.setForeground(new java.awt.Color(255, 230, 0));
        jLabel122.setText("En Acabado");

        acabado_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        acabado_num_display.setForeground(new java.awt.Color(138, 138, 138));
        acabado_num_display.setText("0 pedidos");

        jScrollPane23.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane23.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane23.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_acabado.setBackground(new java.awt.Color(20, 20, 20));
        list_acabado.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_acabado.setForeground(new java.awt.Color(229, 229, 229));
        list_acabado.setFixedCellHeight(64);
        list_acabado.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_acabado.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane23.setViewportView(list_acabado);

        javax.swing.GroupLayout jPanel50Layout = new javax.swing.GroupLayout(jPanel50);
        jPanel50.setLayout(jPanel50Layout);
        jPanel50Layout.setHorizontalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel50Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel123, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel122, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(acabado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel50Layout.setVerticalGroup(
            jPanel50Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel50Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel123, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel122, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(acabado_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane23, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel51.setBackground(new java.awt.Color(20, 20, 20));
        jPanel51.setPreferredSize(new java.awt.Dimension(154, 610));

        jLabel125.setBackground(new java.awt.Color(0, 230, 118));
        jLabel125.setOpaque(true);

        jLabel124.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        jLabel124.setForeground(new java.awt.Color(0, 230, 118));
        jLabel124.setText("Listo para Despacho");

        listo_num_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        listo_num_display.setForeground(new java.awt.Color(138, 138, 138));
        listo_num_display.setText("0 pedidos");

        jScrollPane24.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane24.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane24.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        list_listo.setBackground(new java.awt.Color(20, 20, 20));
        list_listo.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        list_listo.setForeground(new java.awt.Color(229, 229, 229));
        list_listo.setFixedCellHeight(64);
        list_listo.setSelectionBackground(new java.awt.Color(36, 18, 27));
        list_listo.setSelectionForeground(new java.awt.Color(255, 255, 255));
        jScrollPane24.setViewportView(list_listo);

        javax.swing.GroupLayout jPanel51Layout = new javax.swing.GroupLayout(jPanel51);
        jPanel51.setLayout(jPanel51Layout);
        jPanel51Layout.setHorizontalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel51Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel125, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel124, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(listo_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane24, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel51Layout.setVerticalGroup(
            jPanel51Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel51Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel125, javax.swing.GroupLayout.PREFERRED_SIZE, 3, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel124, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addComponent(listo_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jScrollPane24, javax.swing.GroupLayout.PREFERRED_SIZE, 520, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout tab_tableroLayout = new javax.swing.GroupLayout(tab_tablero);
        tab_tablero.setLayout(tab_tableroLayout);
        tab_tableroLayout.setHorizontalGroup(
            tab_tableroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_tableroLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(tab_tableroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel112, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel113, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(tab_tableroLayout.createSequentialGroup()
                        .addComponent(jPanel46, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel47, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel48, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel49, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel50, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel51, javax.swing.GroupLayout.PREFERRED_SIZE, 154, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        tab_tableroLayout.setVerticalGroup(
            tab_tableroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tab_tableroLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel112, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel113, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(tab_tableroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel46, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel47, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel48, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel49, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel50, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel51, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(tab_tablero, "tablero");

        modelo_prendas_tab.setBackground(new java.awt.Color(11, 11, 11));

        jLabel46.setFont(new java.awt.Font("Segoe UI Semibold", 0, 26)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(255, 255, 255));
        jLabel46.setText("Modelos de Prendas");

        jLabel47.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(163, 163, 163));
        jLabel47.setText("Registra, modifica y elimina los modelos de polos, jeans y casacas.");

        jPanel21.setBackground(new java.awt.Color(20, 20, 20));
        jPanel21.setPreferredSize(new java.awt.Dimension(528, 610));

        jLabel48.setForeground(new java.awt.Color(163, 163, 163));
        jLabel48.setText("Modelos Registrados");

        prendas_num_display.setForeground(new java.awt.Color(163, 163, 163));
        prendas_num_display.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        prendas_num_display.setText("X Modelos");

        jScrollPane7.setBackground(new java.awt.Color(20, 20, 20));
        jScrollPane7.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        table_prendas.setBackground(new java.awt.Color(20, 20, 20));
        table_prendas.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        table_prendas.setForeground(new java.awt.Color(229, 229, 229));
        table_prendas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nombre", "Tipo", "Precio", "Costo (M)", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        table_prendas.setFillsViewportHeight(true);
        table_prendas.setGridColor(new java.awt.Color(30, 30, 30));
        table_prendas.setRowHeight(42);
        table_prendas.setSelectionBackground(new java.awt.Color(36, 18, 27));
        table_prendas.setSelectionForeground(new java.awt.Color(255, 255, 255));
        table_prendas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                table_prendasMouseReleased(evt);
            }
        });
        jScrollPane7.setViewportView(table_prendas);

        jLabel49.setBackground(new java.awt.Color(26, 26, 26));
        jLabel49.setForeground(new java.awt.Color(189, 189, 189));
        jLabel49.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-info.png"))); // NOI18N
        jLabel49.setText("Los modelos descontinuados no se pueden incluir en nuevos pedidos.");
        jLabel49.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 12, 10, 12));
        jLabel49.setIconTextGap(8);
        jLabel49.setOpaque(true);

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel21Layout.createSequentialGroup()
                        .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(prendas_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 488, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel48, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(prendas_num_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 490, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel25.setBackground(new java.awt.Color(20, 20, 20));
        jPanel25.setPreferredSize(new java.awt.Dimension(440, 610));

        jLabel50.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel50.setForeground(new java.awt.Color(255, 255, 255));
        jLabel50.setText("Nuevo Modelo");

        jLabel51.setForeground(new java.awt.Color(163, 163, 163));
        jLabel51.setText("Tipo");

        jPanel22.setPreferredSize(new java.awt.Dimension(396, 34));
        jPanel22.setLayout(new java.awt.GridLayout(1, 3));

        btn_polo.setBackground(new java.awt.Color(255, 45, 149));
        btn_polo.setForeground(new java.awt.Color(11, 11, 11));
        btn_polo.setText("Polo");
        btn_polo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_polo.setFocusPainted(false);
        btn_polo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_poloActionPerformed(evt);
            }
        });
        jPanel22.add(btn_polo);

        btn_jean.setBackground(new java.awt.Color(26, 26, 26));
        btn_jean.setForeground(new java.awt.Color(189, 189, 189));
        btn_jean.setText("Jean");
        btn_jean.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_jean.setFocusPainted(false);
        btn_jean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_jeanActionPerformed(evt);
            }
        });
        jPanel22.add(btn_jean);

        btn_casaca.setBackground(new java.awt.Color(26, 26, 26));
        btn_casaca.setForeground(new java.awt.Color(189, 189, 189));
        btn_casaca.setText("Casaca");
        btn_casaca.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_casaca.setFocusPainted(false);
        btn_casaca.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_casacaActionPerformed(evt);
            }
        });
        jPanel22.add(btn_casaca);


        jLabel52.setForeground(new java.awt.Color(163, 163, 163));
        jLabel52.setText("Nombre");

        jLabel53.setForeground(new java.awt.Color(163, 163, 163));
        jLabel53.setText("Tela principal");

        text_nombre_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_nombre_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_nombre_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_nombre_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_nombre_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_nombre_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        combo_tela_prenda.setBackground(new java.awt.Color(26, 26, 26));
        combo_tela_prenda.setForeground(new java.awt.Color(255, 255, 255));
        combo_tela_prenda.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Elige una tela..." }));

        jLabel54.setForeground(new java.awt.Color(163, 163, 163));
        jLabel54.setText("Consumo de tela por prenda (metros)");

        jLabel55.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(138, 138, 138));
        jLabel55.setText("S");

        jLabel56.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel56.setForeground(new java.awt.Color(138, 138, 138));
        jLabel56.setText("M");

        jLabel57.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(138, 138, 138));
        jLabel57.setText("L");

        jLabel58.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(138, 138, 138));
        jLabel58.setText("XL");

        text_consumo_s.setBackground(new java.awt.Color(26, 26, 26));
        text_consumo_s.setForeground(new java.awt.Color(255, 255, 255));
        text_consumo_s.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_consumo_s.setCaretColor(new java.awt.Color(255, 45, 149));
        text_consumo_s.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_consumo_s.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_consumo_m.setBackground(new java.awt.Color(26, 26, 26));
        text_consumo_m.setForeground(new java.awt.Color(255, 255, 255));
        text_consumo_m.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_consumo_m.setCaretColor(new java.awt.Color(255, 45, 149));
        text_consumo_m.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_consumo_m.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_consumo_l.setBackground(new java.awt.Color(26, 26, 26));
        text_consumo_l.setForeground(new java.awt.Color(255, 255, 255));
        text_consumo_l.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_consumo_l.setCaretColor(new java.awt.Color(255, 45, 149));
        text_consumo_l.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_consumo_l.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_consumo_xl.setBackground(new java.awt.Color(26, 26, 26));
        text_consumo_xl.setForeground(new java.awt.Color(255, 255, 255));
        text_consumo_xl.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_consumo_xl.setCaretColor(new java.awt.Color(255, 45, 149));
        text_consumo_xl.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_consumo_xl.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel59.setForeground(new java.awt.Color(163, 163, 163));
        jLabel59.setText("Confección (min)");

        jLabel60.setForeground(new java.awt.Color(163, 163, 163));
        jLabel60.setText("Precio de venta (S/)");

        jLabel61.setForeground(new java.awt.Color(163, 163, 163));
        jLabel61.setText("Costura (S/)");

        text_minutos_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_minutos_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_minutos_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_minutos_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_minutos_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_minutos_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_precio_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_precio_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_precio_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_precio_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_precio_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_precio_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_costura_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_costura_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_costura_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_costura_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_costura_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_costura_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        label_lavado_prenda.setForeground(new java.awt.Color(163, 163, 163));
        label_lavado_prenda.setText("Lavado (S/)");

        label_forro_prenda.setForeground(new java.awt.Color(163, 163, 163));
        label_forro_prenda.setText("Forro (S/)");

        label_cierres_prenda.setForeground(new java.awt.Color(163, 163, 163));
        label_cierres_prenda.setText("Cierres (S/)");

        label_broches_prenda.setForeground(new java.awt.Color(163, 163, 163));
        label_broches_prenda.setText("Broches (S/)");

        text_lavado_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_lavado_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_lavado_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_lavado_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_lavado_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_lavado_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_forro_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_forro_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_forro_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_forro_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_forro_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_forro_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_cierres_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_cierres_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_cierres_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_cierres_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_cierres_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_cierres_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        text_broches_prenda.setBackground(new java.awt.Color(26, 26, 26));
        text_broches_prenda.setForeground(new java.awt.Color(255, 255, 255));
        text_broches_prenda.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        text_broches_prenda.setCaretColor(new java.awt.Color(255, 45, 149));
        text_broches_prenda.setSelectedTextColor(new java.awt.Color(11, 11, 11));
        text_broches_prenda.setSelectionColor(new java.awt.Color(255, 45, 149));

        jLabel62.setForeground(new java.awt.Color(163, 163, 163));
        jLabel62.setText("Estado");

        grupo_estado_prenda.add(opti_activo);
        opti_activo.setBackground(new java.awt.Color(26, 26, 26));
        opti_activo.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_activo.setForeground(new java.awt.Color(255, 45, 149));
        opti_activo.setSelected(true);
        opti_activo.setText("<html><b><font color='#00E676'>Activo</font></b></html>");
        opti_activo.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_activo.setBorderPainted(true);
        opti_activo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_activo.setFocusPainted(false);
        opti_activo.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                estadoPrendaItemStateChanged(evt);
            }
        });

        grupo_estado_prenda.add(opti_descontinuado);
        opti_descontinuado.setBackground(new java.awt.Color(26, 26, 26));
        opti_descontinuado.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        opti_descontinuado.setForeground(new java.awt.Color(255, 45, 149));
        opti_descontinuado.setText("<html><b><font color='#BDBDBD'>Descontinuado</font></b></html>");
        opti_descontinuado.setBorder(javax.swing.BorderFactory.createCompoundBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(46, 46, 46)), javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        opti_descontinuado.setBorderPainted(true);
        opti_descontinuado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        opti_descontinuado.setFocusPainted(false);
        opti_descontinuado.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                estadoPrendaItemStateChanged(evt);
            }
        });

        jPanel24.setBackground(new java.awt.Color(16, 16, 16));
        jPanel24.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(42, 42, 42)));
        jPanel24.setPreferredSize(new java.awt.Dimension(396, 80));

        jLabel63.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        jLabel63.setForeground(new java.awt.Color(163, 163, 163));
        jLabel63.setText("Costo de producción por talla");

        jPanel23.setPreferredSize(new java.awt.Dimension(160, 26));
        jPanel23.setLayout(new java.awt.GridLayout(1, 4));

        btn_talla_s.setBackground(new java.awt.Color(26, 26, 26));
        btn_talla_s.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btn_talla_s.setForeground(new java.awt.Color(189, 189, 189));
        btn_talla_s.setText("S");
        btn_talla_s.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_talla_s.setFocusPainted(false);
        btn_talla_s.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_talla_sActionPerformed(evt);
            }
        });
        jPanel23.add(btn_talla_s);

        btn_talla_m.setBackground(new java.awt.Color(255, 45, 149));
        btn_talla_m.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btn_talla_m.setForeground(new java.awt.Color(11, 11, 11));
        btn_talla_m.setText("M");
        btn_talla_m.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_talla_m.setFocusPainted(false);
        btn_talla_m.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_talla_mActionPerformed(evt);
            }
        });
        jPanel23.add(btn_talla_m);

        btn_talla_l.setBackground(new java.awt.Color(26, 26, 26));
        btn_talla_l.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btn_talla_l.setForeground(new java.awt.Color(189, 189, 189));
        btn_talla_l.setText("L");
        btn_talla_l.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_talla_l.setFocusPainted(false);
        btn_talla_l.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_talla_lActionPerformed(evt);
            }
        });
        jPanel23.add(btn_talla_l);

        btn_talla_xl.setBackground(new java.awt.Color(26, 26, 26));
        btn_talla_xl.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        btn_talla_xl.setForeground(new java.awt.Color(189, 189, 189));
        btn_talla_xl.setText("XL");
        btn_talla_xl.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_talla_xl.setFocusPainted(false);
        btn_talla_xl.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_talla_xlActionPerformed(evt);
            }
        });
        jPanel23.add(btn_talla_xl);


        costo_prenda_display.setFont(new java.awt.Font("Segoe UI Semibold", 0, 20)); // NOI18N
        costo_prenda_display.setForeground(new java.awt.Color(255, 255, 255));
        costo_prenda_display.setText("S/ 0.00");

        detalle_costo_display.setFont(new java.awt.Font("Segoe UI", 0, 12)); // NOI18N
        detalle_costo_display.setForeground(new java.awt.Color(138, 138, 138));
        detalle_costo_display.setText("Polo: tela + costura");

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jPanel23, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addComponent(costo_prenda_display, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(detalle_costo_display, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel23, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(costo_prenda_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(detalle_costo_display, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btn_registrar_prenda.setBackground(new java.awt.Color(255, 45, 149));
        btn_registrar_prenda.setFont(new java.awt.Font("Arial Black", 0, 12)); // NOI18N
        btn_registrar_prenda.setForeground(new java.awt.Color(11, 11, 11));
        btn_registrar_prenda.setText("REGISTRAR");
        btn_registrar_prenda.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_registrar_prenda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_registrar_prenda.setFocusPainted(false);
        btn_registrar_prenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_registrar_prendaActionPerformed(evt);
            }
        });

        btn_modificar_prenda.setBackground(new java.awt.Color(31, 31, 31));
        btn_modificar_prenda.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_modificar_prenda.setForeground(new java.awt.Color(255, 255, 255));
        btn_modificar_prenda.setText("Modificar");
        btn_modificar_prenda.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(58, 58, 58)));
        btn_modificar_prenda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_modificar_prenda.setFocusPainted(false);
        btn_modificar_prenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_modificar_prendaActionPerformed(evt);
            }
        });

        btn_eliminar_prenda.setBackground(new java.awt.Color(20, 20, 20));
        btn_eliminar_prenda.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N
        btn_eliminar_prenda.setForeground(new java.awt.Color(255, 45, 149));
        btn_eliminar_prenda.setText("Eliminar");
        btn_eliminar_prenda.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 45, 149)));
        btn_eliminar_prenda.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn_eliminar_prenda.setFocusPainted(false);
        btn_eliminar_prenda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_eliminar_prendaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(text_nombre_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(combo_tela_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(text_consumo_s, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_consumo_m, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_consumo_l, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_consumo_xl, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(jLabel59, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel60, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(text_minutos_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_precio_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_costura_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(label_lavado_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(label_forro_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(label_cierres_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(label_broches_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(text_lavado_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(text_forro_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(12, 12, 12)
                        .addComponent(text_cierres_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(text_broches_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(opti_activo, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(opti_descontinuado, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, 396, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addComponent(btn_registrar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_modificar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(8, 8, 8)
                        .addComponent(btn_eliminar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabel51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel52, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_nombre_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_tela_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel56, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel57, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel58, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_consumo_s, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_consumo_m, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_consumo_l, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_consumo_xl, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel59, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel60, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_minutos_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_precio_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_costura_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(label_lavado_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label_forro_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label_cierres_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label_broches_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(text_lavado_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_forro_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_cierres_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(text_broches_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addComponent(jLabel62, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(opti_activo, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(opti_descontinuado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_registrar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_modificar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_eliminar_prenda, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout modelo_prendas_tabLayout = new javax.swing.GroupLayout(modelo_prendas_tab);
        modelo_prendas_tab.setLayout(modelo_prendas_tabLayout);
        modelo_prendas_tabLayout.setHorizontalGroup(
            modelo_prendas_tabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(modelo_prendas_tabLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(modelo_prendas_tabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(modelo_prendas_tabLayout.createSequentialGroup()
                        .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, 528, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        modelo_prendas_tabLayout.setVerticalGroup(
            modelo_prendas_tabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(modelo_prendas_tabLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jLabel47, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(modelo_prendas_tabLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, 610, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.add(modelo_prendas_tab, "prendas");

        jPanel2.add(jPanel4, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel2, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void mostrar(String tarjeta) {
        ((java.awt.CardLayout) jPanel4.getLayout()).show(jPanel4, tarjeta);
    }

    public void iniciarSesion(Empleado empleado) {
        this.empleado = empleado;
        String nombre = empleado.getNombres().trim();
        String apellido = empleado.getApellidos().trim();
        inicialesText.setText(("" + nombre.charAt(0) + apellido.charAt(0)).toUpperCase());
        usernameDisplay.setText(nombre + " " + apellido);
        limpiarFormularioPedido();
        aplicarPermisos();
    }

    private void tableroClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tableroClickMousePressed
        mostrar("tablero");
        updateTableroTab();
    }//GEN-LAST:event_tableroClickMousePressed

    private void prendasClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prendasClickMousePressed
        // TODO add your handling code here:
        mostrar("prendas");
    }//GEN-LAST:event_prendasClickMousePressed

    private void personalClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_personalClickMousePressed
        // TODO add your handling code here:
        mostrar("personal");
    }//GEN-LAST:event_personalClickMousePressed

    private void clientesClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_clientesClickMousePressed
        // TODO add your handling code here:
        mostrar("clientes");
    }//GEN-LAST:event_clientesClickMousePressed

    private void MPClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MPClickMousePressed
        // TODO add your handling code here:
        mostrar("materia");
    }//GEN-LAST:event_MPClickMousePressed

    private void pedidosClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pedidosClickMousePressed
        // TODO add your handling code here:
        mostrar("pedidos");
    }//GEN-LAST:event_pedidosClickMousePressed

    private void btn_cerrar_sesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cerrar_sesionActionPerformed
        setVisible(false);
        new AuthPanel(empleadoManager, this).setVisible(true);
    }//GEN-LAST:event_btn_cerrar_sesionActionPerformed

    private void reportesClickMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportesClickMousePressed
        // TODO add your handling code here:
        mostrar("reportes");
        updateReportesTab();
    }//GEN-LAST:event_reportesClickMousePressed

    private void btn_dniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_dniActionPerformed
        // TODO add your handling code here:
        elegirDocumento(true);
    }//GEN-LAST:event_btn_dniActionPerformed

    private void btn_rucActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_rucActionPerformed
        // TODO add your handling code here:
        elegirDocumento(false);
    }//GEN-LAST:event_btn_rucActionPerformed

    private void tipoClienteItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_tipoClienteItemStateChanged
        javax.swing.JRadioButton[] opciones = {opti_minorista, opti_mayorista, opti_insti};
        for (javax.swing.JRadioButton opcion : opciones) {
            java.awt.Color colorBorde;
            if (opcion.isSelected()) {
                colorBorde = new java.awt.Color(255, 45, 149);
            } else {
                colorBorde = new java.awt.Color(46, 46, 46);
            }
            opcion.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(colorBorde),
                    javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        }
    }//GEN-LAST:event_tipoClienteItemStateChanged

    private void text_ruc_dniKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_text_ruc_dniKeyTyped
        char tecla = evt.getKeyChar();
        boolean lleno = text_ruc_dni.getText().length() >= limiteDocumento
                && text_ruc_dni.getSelectedText() == null;
        if (!Character.isDigit(tecla) || lleno) {
            evt.consume();
        }
    }//GEN-LAST:event_text_ruc_dniKeyTyped

    private void btn_registrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrarActionPerformed
        if (!tienePermiso(empleado.puedeGestionarClientes())) {
            return;
        }
        if (!formularioValido()) {
            return;
        }
        String DNI_RUC = text_ruc_dni.getText().trim();
        if (clienteManager.obtenerClientePorDNI_RUC(DNI_RUC) != null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ya existe un cliente con este " + tipoDocumento() + ".\nSi quieres cambiar sus datos, usa Modificar.",
                    "Cliente repetido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente cliente = crearClienteDesdeFormulario();
        if (clienteManager.agregarCliente(cliente) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de clientes esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateClientesTab(clienteManager);
        limpiarFormulario();
    }//GEN-LAST:event_btn_registrarActionPerformed

    private void btn_modificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificarActionPerformed
        if (!tienePermiso(empleado.puedeGestionarClientes())) {
            return;
        }
        if (!formularioValido()) {
            return;
        }
        String DNI_RUC = text_ruc_dni.getText().trim();
        if (clienteManager.obtenerClientePorDNI_RUC(DNI_RUC) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No hay ningun cliente con este " + tipoDocumento() + ".\nPara agregarlo, usa Registrar.",
                    "Cliente no encontrado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente clienteModificado = crearClienteDesdeFormulario();
        clienteManager.modificarClientePorDNI(DNI_RUC, clienteModificado);
        updateClientesTab(clienteManager);
        limpiarFormulario();
    }//GEN-LAST:event_btn_modificarActionPerformed

    private void btn_eliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminarActionPerformed
        if (!tienePermiso(empleado.puedeGestionarClientes())) {
            return;
        }
        String DNI_RUC = text_ruc_dni.getText().trim();
        if (DNI_RUC.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un cliente de la tabla o escribe su " + tipoDocumento() + ".",
                    "Falta el documento", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Cliente cliente = clienteManager.obtenerClientePorDNI_RUC(DNI_RUC);
        if (cliente == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No hay ningun cliente con este " + tipoDocumento() + ".",
                    "Cliente no encontrado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar a " + cliente.getNombre() + " (" + DNI_RUC + ")?",
                "Eliminar cliente", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            clienteManager.removerClientePorDNI_RUC(DNI_RUC);
            updateClientesTab(clienteManager);
            limpiarFormulario();
        }
    }//GEN-LAST:event_btn_eliminarActionPerformed

    private void table_clientsMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_clientsMouseReleased
        int fila = table_clients.getSelectedRow();
        if (fila == -1) {
            return;
        }
        String DNI_RUC = table_clients.getValueAt(fila, 0).toString();
        Cliente cliente = clienteManager.obtenerClientePorDNI_RUC(DNI_RUC);
        if (cliente == null) {
            return;
        }

        elegirDocumento(DNI_RUC.length() == 8); 
        text_ruc_dni.setText(cliente.getDNI_RUC());
        text_name.setText(cliente.getNombre());
        text_phone.setText(cliente.getNumero());
        text_correo.setText(cliente.getCorreo());
        text_direccion.setText(cliente.getDireccion());

        if (cliente.getTipo().equals("Mayorista")) {
            opti_mayorista.setSelected(true);
        } else if (cliente.getTipo().equals("Institucional")) {
            opti_insti.setSelected(true);
        } else {
            opti_minorista.setSelected(true);
        }
        revisarDocumentoRepetido();
    }//GEN-LAST:event_table_clientsMouseReleased

    private void text_ruc_dniKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_text_ruc_dniKeyReleased
        revisarDocumentoRepetido();
    }//GEN-LAST:event_text_ruc_dniKeyReleased

    private void btn_telasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_telasActionPerformed
        mostrarMateria("telas");
    }//GEN-LAST:event_btn_telasActionPerformed

    private void btn_insumosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_insumosActionPerformed
        mostrarMateria("insumos");
    }//GEN-LAST:event_btn_insumosActionPerformed

    private void btn_serviciosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_serviciosActionPerformed
        mostrarMateria("servicios");
    }//GEN-LAST:event_btn_serviciosActionPerformed

    private void btn_paquetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_paquetesActionPerformed
        mostrarMateria("paquetes");
    }//GEN-LAST:event_btn_paquetesActionPerformed

    private void btn_registrar_telaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_telaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        if (!formularioTelaValido()) {
            return;
        }

        Tela tela = crearTelaDesdeFormulario();
        if (telaManager.agregarTela(tela) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de telas esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateTelasTab(telaManager);
        limpiarFormularioTela();
    }//GEN-LAST:event_btn_registrar_telaActionPerformed

    private void btn_modificar_telaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_telaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_telas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige una tela de la tabla para modificarla.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!formularioTelaValido()) {
            return;
        }

        Tela tela = telaManager.getTelas()[fila];
        telaManager.modificarTelaPorCodigo(tela.getCodigo(), crearTelaDesdeFormulario());
        updateTelasTab(telaManager);
        limpiarFormularioTela();
    }//GEN-LAST:event_btn_modificar_telaActionPerformed

    private void btn_eliminar_telaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_telaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_telas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige una tela de la tabla para eliminarla.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Tela tela = telaManager.getTelas()[fila];

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar la tela " + tela.getTipo() + " " + tela.getColor() + "?",
                "Eliminar tela", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            telaManager.removerTelaPorCodigo(tela.getCodigo());
            updateTelasTab(telaManager);
            limpiarFormularioTela();
        }
    }//GEN-LAST:event_btn_eliminar_telaActionPerformed

    private void table_telasMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_telasMouseReleased
        int fila = table_telas.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Tela tela = telaManager.getTelas()[fila];

        text_tipo_tela.setText(tela.getTipo());
        text_color_tela.setText(tela.getColor());
        text_metros_tela.setText(String.valueOf(tela.getMetrosStock()));
        text_minimo_tela.setText(String.valueOf(tela.getMetrosMinimo()));
        text_costo_tela.setText(String.valueOf(tela.getCostoPorMetro()));
    }//GEN-LAST:event_table_telasMouseReleased

    private void btn_registrar_insumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_insumoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        if (!formularioInsumoValido()) {
            return;
        }

        Insumo insumo = crearInsumoDesdeFormulario();
        if (insumoManager.agregarInsumo(insumo) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de insumos esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateInsumosTab(insumoManager);
        limpiarFormularioInsumo();
    }//GEN-LAST:event_btn_registrar_insumoActionPerformed

    private void btn_modificar_insumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_insumoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_insumos.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un insumo de la tabla para modificarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!formularioInsumoValido()) {
            return;
        }

        Insumo insumo = insumoManager.getInsumos()[fila];
        insumoManager.modificarInsumoPorCodigo(insumo.getCodigo(), crearInsumoDesdeFormulario());
        updateInsumosTab(insumoManager);
        limpiarFormularioInsumo();
    }//GEN-LAST:event_btn_modificar_insumoActionPerformed

    private void btn_eliminar_insumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_insumoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_insumos.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un insumo de la tabla para eliminarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Insumo insumo = insumoManager.getInsumos()[fila];

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar el insumo " + insumo.getNombre() + "?",
                "Eliminar insumo", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            insumoManager.removerInsumoPorCodigo(insumo.getCodigo());
            updateInsumosTab(insumoManager);
            limpiarFormularioInsumo();
        }
    }//GEN-LAST:event_btn_eliminar_insumoActionPerformed

    private void table_insumosMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_insumosMouseReleased
        int fila = table_insumos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Insumo insumo = insumoManager.getInsumos()[fila];

        combo_tipo_insumo.setSelectedItem(insumo.getTipo());
        text_nombre_insumo.setText(insumo.getNombre());
        text_stock_insumo.setText(String.valueOf(insumo.getStock()));
        text_minimo_insumo.setText(String.valueOf(insumo.getStockMinimo()));
    }//GEN-LAST:event_table_insumosMouseReleased

    private void btn_registrar_servicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_servicioActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        if (!formularioServicioValido()) {
            return;
        }

        Servicio servicio = crearServicioDesdeFormulario();
        if (servicioManager.agregarServicio(servicio) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de servicios esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateServiciosTab(servicioManager);
        limpiarFormularioServicio();
    }//GEN-LAST:event_btn_registrar_servicioActionPerformed

    private void btn_modificar_servicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_servicioActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_servicios.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un servicio de la tabla para modificarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!formularioServicioValido()) {
            return;
        }

        Servicio servicio = servicioManager.getServicios()[fila];
        servicioManager.modificarServicioPorCodigo(servicio.getCodigo(), crearServicioDesdeFormulario());
        updateServiciosTab(servicioManager);
        limpiarFormularioServicio();
    }//GEN-LAST:event_btn_modificar_servicioActionPerformed

    private void btn_eliminar_servicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_servicioActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_servicios.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un servicio de la tabla para eliminarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Servicio servicio = servicioManager.getServicios()[fila];

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar el servicio " + servicio.getNombre() + "?",
                "Eliminar servicio", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            servicioManager.removerServicioPorCodigo(servicio.getCodigo());
            updateServiciosTab(servicioManager);
            limpiarFormularioServicio();
        }
    }//GEN-LAST:event_btn_eliminar_servicioActionPerformed

    private void table_serviciosMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_serviciosMouseReleased
        int fila = table_servicios.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Servicio servicio = servicioManager.getServicios()[fila];

        text_precio_servicio.setText(String.valueOf(servicio.getPrecioPorPrenda()));
        text_costo_servicio.setText(String.valueOf(servicio.getCostoPorPrenda()));
        text_nombre_servicio.setText(servicio.getNombre());
        text_descripcion_servicio.setText(servicio.getDescripcion());
    }//GEN-LAST:event_table_serviciosMouseReleased

    private void btn_registrar_paqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_paqueteActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        if (!formularioPaqueteValido()) {
            return;
        }

        Paquete paquete = crearPaqueteDesdeFormulario();
        if (paqueteManager.agregarPaquete(paquete) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de paquetes esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updatePaquetesTab(paqueteManager);
        limpiarFormularioPaquete();
    }//GEN-LAST:event_btn_registrar_paqueteActionPerformed

    private void btn_modificar_paqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_paqueteActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_paquetes.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un paquete de la tabla para modificarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!formularioPaqueteValido()) {
            return;
        }

        Paquete paquete = paqueteManager.getPaquetes()[fila];
        paqueteManager.modificarPaquetePorCodigo(paquete.getCodigo(), crearPaqueteDesdeFormulario());
        updatePaquetesTab(paqueteManager);
        limpiarFormularioPaquete();
    }//GEN-LAST:event_btn_modificar_paqueteActionPerformed

    private void btn_eliminar_paqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_paqueteActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_paquetes.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un paquete de la tabla para eliminarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Paquete paquete = paqueteManager.getPaquetes()[fila];

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar el paquete " + paquete.getNombre() + "?",
                "Eliminar paquete", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            paqueteManager.removerPaquetePorCodigo(paquete.getCodigo());
            updatePaquetesTab(paqueteManager);
            limpiarFormularioPaquete();
        }
    }//GEN-LAST:event_btn_eliminar_paqueteActionPerformed

    private void table_paquetesMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_paquetesMouseReleased
        int fila = table_paquetes.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Paquete paquete = paqueteManager.getPaquetes()[fila];

        text_nombre_paquete.setText(paquete.getNombre());
        text_precio_promo.setText(String.valueOf(paquete.getPrecioPromocional()));
        paqueteActual = new Paquete(paquete.getNombre(), paquete.getPrecioPromocional());
        for (int i = 0; i < paquete.getContadorItems(); i++) {
            paqueteActual.agregarItem(paquete.getItems()[i]);
        }
        updateItemsPaquete(paqueteActual);
    }//GEN-LAST:event_table_paquetesMouseReleased

    private void btn_agregar_paqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_paqueteActionPerformed
        int indice = combo_agregar_paquete.getSelectedIndex();
        if (indice <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige una prenda o servicio de la lista.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esEnteroValido(text_cantidad_paquete.getText()) || Integer.parseInt(text_cantidad_paquete.getText().trim()) == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La cantidad debe ser un numero entero mayor a 0.",
                    "Cantidad no valida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        int cantidad = Integer.parseInt(text_cantidad_paquete.getText().trim());
        ItemPaquete item = buscarItemDelCombo(indice, cantidad);
        if (paqueteActual.agregarItem(item) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El paquete ya no tiene espacio para mas items.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateItemsPaquete(paqueteActual);
        combo_agregar_paquete.setSelectedIndex(0);
        text_cantidad_paquete.setText("1");
    }//GEN-LAST:event_btn_agregar_paqueteActionPerformed

    private void table_items_paqueteMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_items_paqueteMouseReleased
        if (evt.getClickCount() != 2) {
            return;
        }
        int fila = table_items_paquete.getSelectedRow();
        if (fila == -1) {
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Quitar " + table_items_paquete.getValueAt(fila, 1) + " del paquete?",
                "Quitar item", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            paqueteActual.removerItemPorIndice(fila);
            updateItemsPaquete(paqueteActual);
        }
    }//GEN-LAST:event_table_items_paqueteMouseReleased

    private void btn_poloActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_poloActionPerformed
        elegirTipoPrenda("Polo");
    }//GEN-LAST:event_btn_poloActionPerformed

    private void btn_jeanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_jeanActionPerformed
        elegirTipoPrenda("Jean");
    }//GEN-LAST:event_btn_jeanActionPerformed

    private void btn_casacaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_casacaActionPerformed
        elegirTipoPrenda("Casaca");
    }//GEN-LAST:event_btn_casacaActionPerformed

    private void btn_talla_sActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_talla_sActionPerformed
        elegirTalla("S");
    }//GEN-LAST:event_btn_talla_sActionPerformed

    private void btn_talla_mActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_talla_mActionPerformed
        elegirTalla("M");
    }//GEN-LAST:event_btn_talla_mActionPerformed

    private void btn_talla_lActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_talla_lActionPerformed
        elegirTalla("L");
    }//GEN-LAST:event_btn_talla_lActionPerformed

    private void btn_talla_xlActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_talla_xlActionPerformed
        elegirTalla("XL");
    }//GEN-LAST:event_btn_talla_xlActionPerformed

    private void btn_registrar_prendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_prendaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        if (!formularioPrendaValido()) {
            return;
        }

        Prenda prenda = crearPrendaDesdeFormulario();
        if (prendaManager.agregarPrenda(prenda) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de modelos esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updatePrendasTab(prendaManager);
        limpiarFormularioPrenda();
    }//GEN-LAST:event_btn_registrar_prendaActionPerformed

    private void btn_modificar_prendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_prendaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_prendas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un modelo de la tabla para modificarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!formularioPrendaValido()) {
            return;
        }
        Prenda prenda = prendaManager.getPrendas()[fila];
        if (!prenda.getTipo().equals(tipoPrenda)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se puede cambiar el tipo de un modelo ya registrado.\nElimina el modelo y registralo de nuevo.",
                    "Tipo no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        prendaManager.modificarPrendaPorCodigo(prenda.getCodigo(), crearPrendaDesdeFormulario());
        updatePrendasTab(prendaManager);
        limpiarFormularioPrenda();
    }//GEN-LAST:event_btn_modificar_prendaActionPerformed

    private void btn_eliminar_prendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_prendaActionPerformed
        if (!tienePermiso(empleado.puedeGestionarCatalogo())) {
            return;
        }
        int fila = table_prendas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un modelo de la tabla para eliminarlo.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Prenda prenda = prendaManager.getPrendas()[fila];

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar el modelo " + prenda.getNombre() + "?",
                "Eliminar modelo", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            prendaManager.removerPrendaPorCodigo(prenda.getCodigo());
            updatePrendasTab(prendaManager);
            limpiarFormularioPrenda();
        }
    }//GEN-LAST:event_btn_eliminar_prendaActionPerformed

    private void table_prendasMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_prendasMouseReleased
        int fila = table_prendas.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Prenda prenda = prendaManager.getPrendas()[fila];

        elegirTipoPrenda(prenda.getTipo());
        text_nombre_prenda.setText(prenda.getNombre());
        combo_tela_prenda.setSelectedIndex(0);
        for (int i = 0; i < telaManager.getContadorTelas(); i++) {
            if (telaManager.getTelas()[i] == prenda.getTela()) {
                combo_tela_prenda.setSelectedIndex(i + 1);
            }
        }
        text_consumo_s.setText(String.valueOf(prenda.getConsumoS()));
        text_consumo_m.setText(String.valueOf(prenda.getConsumoM()));
        text_consumo_l.setText(String.valueOf(prenda.getConsumoL()));
        text_consumo_xl.setText(String.valueOf(prenda.getConsumoXL()));
        text_minutos_prenda.setText(String.valueOf(prenda.getMinutosConfeccion()));
        text_precio_prenda.setText(String.valueOf(prenda.getPrecioVenta()));
        text_costura_prenda.setText(String.valueOf(prenda.getCostoCostura()));
        if (prenda instanceof Jean) {
            text_lavado_prenda.setText(String.valueOf(((Jean) prenda).getCostoLavado()));
        }
        if (prenda instanceof Casaca) {
            text_forro_prenda.setText(String.valueOf(((Casaca) prenda).getCostoForro()));
            text_cierres_prenda.setText(String.valueOf(((Casaca) prenda).getCostoCierres()));
            text_broches_prenda.setText(String.valueOf(((Casaca) prenda).getCostoBroches()));
        }
        if (prenda.isActivo()) {
            opti_activo.setSelected(true);
        } else {
            opti_descontinuado.setSelected(true);
        }
        mostrarCostoPrenda();
    }//GEN-LAST:event_table_prendasMouseReleased

    private void estadoPrendaItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_estadoPrendaItemStateChanged
        javax.swing.JRadioButton[] opciones = {opti_activo, opti_descontinuado};
        for (javax.swing.JRadioButton opcion : opciones) {
            java.awt.Color colorBorde;
            if (opcion.isSelected()) {
                colorBorde = new java.awt.Color(255, 45, 149);
            } else {
                colorBorde = new java.awt.Color(46, 46, 46);
            }
            opcion.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(colorBorde),
                    javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        }
    }//GEN-LAST:event_estadoPrendaItemStateChanged

    private Prenda crearPrendaDesdeFormulario() {
        String nombre = text_nombre_prenda.getText().trim();
        Tela tela = telaManager.getTelas()[combo_tela_prenda.getSelectedIndex() - 1];
        double consumoS = Double.parseDouble(text_consumo_s.getText().trim());
        double consumoM = Double.parseDouble(text_consumo_m.getText().trim());
        double consumoL = Double.parseDouble(text_consumo_l.getText().trim());
        double consumoXL = Double.parseDouble(text_consumo_xl.getText().trim());
        int minutosConfeccion = Integer.parseInt(text_minutos_prenda.getText().trim());
        double precioVenta = Double.parseDouble(text_precio_prenda.getText().trim());
        double costoCostura = Double.parseDouble(text_costura_prenda.getText().trim());

        Prenda prenda;
        if (tipoPrenda.equals("Jean")) {
            double costoLavado = Double.parseDouble(text_lavado_prenda.getText().trim());
            prenda = new Jean(nombre, tela, "Jean", consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura, costoLavado);
        } else if (tipoPrenda.equals("Casaca")) {
            double costoForro = Double.parseDouble(text_forro_prenda.getText().trim());
            double costoCierres = Double.parseDouble(text_cierres_prenda.getText().trim());
            double costoBroches = Double.parseDouble(text_broches_prenda.getText().trim());
            prenda = new Casaca(nombre, tela, "Casaca", consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura, costoForro, costoCierres, costoBroches);
        } else {
            prenda = new Polo(nombre, tela, "Polo", consumoS, consumoM, consumoL, consumoXL, minutosConfeccion, precioVenta, costoCostura);
        }
        prenda.setActivo(opti_activo.isSelected());
        return prenda;
    }

    private boolean numerosPrendaValidos() {
        if (!esNumeroValido(text_consumo_s.getText()) || !esNumeroValido(text_consumo_m.getText())
                || !esNumeroValido(text_consumo_l.getText()) || !esNumeroValido(text_consumo_xl.getText())) {
            return false;
        }
        if (!esEnteroValido(text_minutos_prenda.getText()) || !esNumeroValido(text_precio_prenda.getText())
                || !esNumeroValido(text_costura_prenda.getText())) {
            return false;
        }
        if (tipoPrenda.equals("Jean") && !esNumeroValido(text_lavado_prenda.getText())) {
            return false;
        }
        if (tipoPrenda.equals("Casaca") && (!esNumeroValido(text_forro_prenda.getText())
                || !esNumeroValido(text_cierres_prenda.getText()) || !esNumeroValido(text_broches_prenda.getText()))) {
            return false;
        }
        return true;
    }

    private boolean formularioPrendaValido() {
        if (text_nombre_prenda.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el nombre del modelo.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (combo_tela_prenda.getSelectedIndex() <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige la tela principal. Si no aparece, registrala en Materia Prima.",
                    "Falta la tela", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!numerosPrendaValidos()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Revisa los numeros: consumo por talla, tiempo (minutos enteros), precio y costos (ej. 1.20).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private void mostrarCostoPrenda() {
        if (combo_tela_prenda.getSelectedIndex() <= 0 || !numerosPrendaValidos()) {
            costo_prenda_display.setText("S/ -");
            detalle_costo_display.setText(tipoPrenda + ": completa los datos");
            return;
        }
        Prenda prenda = crearPrendaDesdeFormulario();
        costo_prenda_display.setText("S/ " + String.format("%.2f", prenda.calcularCostoProduccion(tallaCosto)));
        detalle_costo_display.setText(prenda.describirCosto());
    }

    private void elegirTipoPrenda(String tipo) {
        java.awt.Color rosa = new java.awt.Color(255, 45, 149);
        java.awt.Color oscuro = new java.awt.Color(26, 26, 26);
        java.awt.Color negro = new java.awt.Color(11, 11, 11);
        java.awt.Color gris = new java.awt.Color(189, 189, 189);

        btn_polo.setBackground(tipo.equals("Polo") ? rosa : oscuro);
        btn_polo.setForeground(tipo.equals("Polo") ? negro : gris);
        btn_jean.setBackground(tipo.equals("Jean") ? rosa : oscuro);
        btn_jean.setForeground(tipo.equals("Jean") ? negro : gris);
        btn_casaca.setBackground(tipo.equals("Casaca") ? rosa : oscuro);
        btn_casaca.setForeground(tipo.equals("Casaca") ? negro : gris);

        label_lavado_prenda.setVisible(tipo.equals("Jean"));
        text_lavado_prenda.setVisible(tipo.equals("Jean"));
        label_forro_prenda.setVisible(tipo.equals("Casaca"));
        text_forro_prenda.setVisible(tipo.equals("Casaca"));
        label_cierres_prenda.setVisible(tipo.equals("Casaca"));
        text_cierres_prenda.setVisible(tipo.equals("Casaca"));
        label_broches_prenda.setVisible(tipo.equals("Casaca"));
        text_broches_prenda.setVisible(tipo.equals("Casaca"));
        if (!tipo.equals("Jean")) {
            text_lavado_prenda.setText("");
        }
        if (!tipo.equals("Casaca")) {
            text_forro_prenda.setText("");
            text_cierres_prenda.setText("");
            text_broches_prenda.setText("");
        }
        tipoPrenda = tipo;
        mostrarCostoPrenda();
    }

    private void elegirTalla(String talla) {
        java.awt.Color rosa = new java.awt.Color(255, 45, 149);
        java.awt.Color oscuro = new java.awt.Color(26, 26, 26);
        java.awt.Color negro = new java.awt.Color(11, 11, 11);
        java.awt.Color gris = new java.awt.Color(189, 189, 189);

        btn_talla_s.setBackground(talla.equals("S") ? rosa : oscuro);
        btn_talla_s.setForeground(talla.equals("S") ? negro : gris);
        btn_talla_m.setBackground(talla.equals("M") ? rosa : oscuro);
        btn_talla_m.setForeground(talla.equals("M") ? negro : gris);
        btn_talla_l.setBackground(talla.equals("L") ? rosa : oscuro);
        btn_talla_l.setForeground(talla.equals("L") ? negro : gris);
        btn_talla_xl.setBackground(talla.equals("XL") ? rosa : oscuro);
        btn_talla_xl.setForeground(talla.equals("XL") ? negro : gris);

        tallaCosto = talla;
        mostrarCostoPrenda();
    }

    private void limpiarFormularioPrenda() {
        text_nombre_prenda.setText("");
        combo_tela_prenda.setSelectedIndex(0);
        text_consumo_s.setText("");
        text_consumo_m.setText("");
        text_consumo_l.setText("");
        text_consumo_xl.setText("");
        text_minutos_prenda.setText("");
        text_precio_prenda.setText("");
        text_costura_prenda.setText("");
        opti_activo.setSelected(true);
        elegirTipoPrenda("Polo");
        table_prendas.clearSelection();
    }

    private ItemPaquete buscarItemDelCombo(int indice, int cantidad) {
        int posicion = 0;
        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda != null && prenda.puedeIncluirseEnPedido()) {
                posicion++;
                if (posicion == indice) {
                    return new ItemPaquete("Prenda", prenda.getCodigo(), prenda.getNombre(), cantidad, prenda.getPrecioVenta());
                }
            }
        }
        for (Servicio servicio : servicioManager.getServicios()) {
            if (servicio != null) {
                posicion++;
                if (posicion == indice) {
                    return new ItemPaquete("Servicio", servicio.getCodigo(), servicio.getNombre(), cantidad, servicio.getPrecioPorPrenda());
                }
            }
        }
        return null;
    }

    private void combo_modelo_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_modelo_pedidoActionPerformed
        updateComboColores();
    }//GEN-LAST:event_combo_modelo_pedidoActionPerformed

    private void btn_agregar_detalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_detalleActionPerformed
        int indiceModelo = combo_modelo_pedido.getSelectedIndex();
        int indiceColor = combo_color_pedido.getSelectedIndex();
        if (indiceModelo <= 0 || indiceColor <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige el modelo y el color.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esEnteroValido(text_cantidad_pedido.getText()) || Integer.parseInt(text_cantidad_pedido.getText().trim()) == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La cantidad debe ser un numero entero mayor a 0.",
                    "Cantidad no valida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Prenda prenda = buscarModeloDelCombo(indiceModelo);
        Tela tela = buscarColorDelCombo(prenda, indiceColor);
        String talla = combo_talla_pedido.getSelectedItem().toString();
        int cantidad = Integer.parseInt(text_cantidad_pedido.getText().trim());
        if (pedidoActual.agregarDetalle(new DetallePedido(prenda, tela, talla, cantidad)) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El pedido ya no tiene espacio para mas prendas.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateItemsPedido(pedidoActual);
        text_cantidad_pedido.setText("");
    }//GEN-LAST:event_btn_agregar_detalleActionPerformed

    private void btn_agregar_extraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_agregar_extraActionPerformed
        int indice = combo_extra_pedido.getSelectedIndex();
        if (indice <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un servicio o paquete de la lista.",
                    "Falta elegir", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esEnteroValido(text_cantidad_extra.getText()) || Integer.parseInt(text_cantidad_extra.getText().trim()) == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La cantidad debe ser un numero entero mayor a 0.",
                    "Cantidad no valida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        ExtraPedido extra = buscarExtraDelCombo(indice, Integer.parseInt(text_cantidad_extra.getText().trim()));
        if (pedidoActual.agregarExtra(extra) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El pedido ya no tiene espacio para mas servicios o paquetes.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updateItemsPedido(pedidoActual);
        combo_extra_pedido.setSelectedIndex(0);
        text_cantidad_extra.setText("");
    }//GEN-LAST:event_btn_agregar_extraActionPerformed

    private void table_detalle_pedidoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_detalle_pedidoMouseReleased
        if (evt.getClickCount() != 2) {
            return;
        }
        int fila = table_detalle_pedido.getSelectedRow();
        if (fila == -1) {
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Quitar " + table_detalle_pedido.getValueAt(fila, 0) + " del pedido?",
                "Quitar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            pedidoActual.removerDetallePorIndice(fila);
            updateItemsPedido(pedidoActual);
        }
    }//GEN-LAST:event_table_detalle_pedidoMouseReleased

    private void table_extras_pedidoMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_extras_pedidoMouseReleased
        if (evt.getClickCount() != 2) {
            return;
        }
        int fila = table_extras_pedido.getSelectedRow();
        if (fila == -1) {
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Quitar " + table_extras_pedido.getValueAt(fila, 1) + " del pedido?",
                "Quitar", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            pedidoActual.removerExtraPorIndice(fila);
            updateItemsPedido(pedidoActual);
        }
    }//GEN-LAST:event_table_extras_pedidoMouseReleased

    private void btn_registrar_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_pedidoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarPedidos())) {
            return;
        }
        int indiceCliente = combo_cliente_pedido.getSelectedIndex();
        if (indiceCliente <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige el cliente del pedido.",
                    "Falta el cliente", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        LocalDate fechaEntrega;
        try {
            fechaEntrega = LocalDate.parse(text_entrega_pedido.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        } catch (DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe la fecha de entrega como dd/mm/aaaa (ej. 05/12/2026).",
                    "Fecha no valida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        pedidoActual.setCliente(clienteManager.getClientes()[indiceCliente - 1]);
        pedidoActual.setFechaEntrega(fechaEntrega);

        String errores = pedidoManager.validarPedido(pedidoActual, telaManager, insumoManager, prendaManager, paqueteManager);
        if (!errores.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se puede registrar el pedido:\n" + errores,
                    "Pedido rechazado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        pedidoActual.setEjecutivo(empleado);
        if (pedidoManager.agregarPedido(pedidoActual, nombreUsuario()) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de pedidos esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        updatePedidosTab(pedidoManager);
        javax.swing.JOptionPane.showMessageDialog(this,
                "Pedido N° " + String.format("%04d", pedidoActual.getNumero()) + " registrado para " + pedidoActual.getCliente().getNombre() + ".",
                "Pedido registrado", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        limpiarFormularioPedido();
    }//GEN-LAST:event_btn_registrar_pedidoActionPerformed

    private void btn_limpiar_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_limpiar_pedidoActionPerformed
        limpiarFormularioPedido();
    }//GEN-LAST:event_btn_limpiar_pedidoActionPerformed

    private void combo_cliente_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combo_cliente_pedidoActionPerformed
        if (pedidoActual == null) {
            return;
        }
        int indice = combo_cliente_pedido.getSelectedIndex();
        if (indice > 0) {
            pedidoActual.setCliente(clienteManager.getClientes()[indice - 1]);
        } else {
            pedidoActual.setCliente(null);
        }
        updateItemsPedido(pedidoActual);
    }//GEN-LAST:event_combo_cliente_pedidoActionPerformed

    private void table_pedidosMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_pedidosMouseReleased
        int fila = table_pedidos.getSelectedRow();
        if (fila == -1) {
            return;
        }
        mostrarSeguimiento(pedidoManager.getPedidos()[fila]);
    }//GEN-LAST:event_table_pedidosMouseReleased

    private void btn_avanzar_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_avanzar_pedidoActionPerformed
        if (pedidoSeleccionado == null) {
            return;
        }
        String estado = pedidoSeleccionado.getEstado();
        String error;
        if (estado.equals("Registrado")) {
            if (!esEjecutivoVentas()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Solo el Ejecutivo de Ventas puede registrar el adelanto.",
                        "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Registrar el pago del adelanto de S/ " + String.format("%.2f", pedidoSeleccionado.calcularTotal() * 0.5) + " (50%)?",
                    "Adelanto", javax.swing.JOptionPane.YES_NO_OPTION);
            if (respuesta != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
            error = pedidoSeleccionado.registrarAdelanto(nombreUsuario());
        } else if (estado.equals("Confirmado")) {
            if (!esJefeProduccion()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Solo el Jefe de Produccion puede registrar el corte.",
                        "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Al iniciar el corte se descuentan la tela y los insumos del inventario. Continuar?",
                    "Iniciar corte", javax.swing.JOptionPane.YES_NO_OPTION);
            if (respuesta != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }
            error = pedidoManager.iniciarCorte(pedidoSeleccionado, nombreUsuario(), telaManager, insumoManager, prendaManager, paqueteManager);
            if (error.isEmpty()) {
                pedidoSeleccionado.setJefeProduccion(empleado);
                updateTelasTab(telaManager);
                updateInsumosTab(insumoManager);
            }
        } else if (estado.equals("En Corte")) {
            if (!esJefeProduccion()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Solo el Jefe de Produccion puede registrar el avance.",
                        "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            error = pedidoSeleccionado.pasarAConfeccion(nombreUsuario());
        } else if (estado.equals("En Confeccion") && pedidoSeleccionado.requiereAcabado()) {
            if (!esJefeProduccion()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Solo el Jefe de Produccion puede registrar el avance.",
                        "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
            error = pedidoSeleccionado.pasarAAcabado(nombreUsuario());
        } else if (estado.equals("Listo para Despacho")) {
            if (!esEjecutivoVentas()) {
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Solo el Ejecutivo de Ventas puede registrar la entrega.",
                        "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
                return;
            }
                        Comprobante c = pedirComprobante(pedidoSeleccionado);
            if (c == null) {
                return;
            }
            error = pedidoSeleccionado.registrarEntrega(nombreUsuario());
            if (error.isEmpty()) {
                compManager.agregar(c);
                mostrarComprobante(c);
            }
        } else {
            return;
        }

        if (!error.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    error,
                    "No se pudo avanzar", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        updatePedidosTab(pedidoManager);
        mostrarSeguimiento(pedidoSeleccionado);
    }//GEN-LAST:event_btn_avanzar_pedidoActionPerformed

    private void btn_registrar_calidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_calidadActionPerformed
        if (pedidoSeleccionado == null) {
            return;
        }
        if (!esJefeProduccion()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Solo el Jefe de Produccion puede registrar el control de calidad.",
                    "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!esEnteroValido(text_defecto_s.getText()) || !esEnteroValido(text_defecto_m.getText())
                || !esEnteroValido(text_defecto_l.getText()) || !esEnteroValido(text_defecto_xl.getText())) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe cuantas prendas defectuosas hay por talla (0 si no hay).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        String error = pedidoSeleccionado.registrarControlCalidad(Integer.parseInt(text_defecto_s.getText().trim()),
                Integer.parseInt(text_defecto_m.getText().trim()), Integer.parseInt(text_defecto_l.getText().trim()),
                Integer.parseInt(text_defecto_xl.getText().trim()), nombreUsuario());
        if (!error.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    error,
                    "Control de calidad", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        updatePedidosTab(pedidoManager);
        mostrarSeguimiento(pedidoSeleccionado);
    }//GEN-LAST:event_btn_registrar_calidadActionPerformed

    private void btn_cancelar_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_cancelar_pedidoActionPerformed
        if (pedidoSeleccionado == null) {
            return;
        }
        if (!esEjecutivoVentas()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Solo el Ejecutivo de Ventas puede cancelar un pedido.",
                    "Sin permiso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        String aviso = "";
        if (pedidoSeleccionado.getEstadoAdelanto().equals("Pagado")) {
            if (pedidoSeleccionado.getEstado().equals("Confirmado")) {
                aviso = "\nSe devolvera el adelanto de S/ " + String.format("%.2f", pedidoSeleccionado.getAdelanto()) + ".";
            } else {
                aviso = "\nYa se hizo el corte: el adelanto de S/ " + String.format("%.2f", pedidoSeleccionado.getAdelanto()) + " queda retenido.";
            }
        }
        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Cancelar el pedido N° " + String.format("%04d", pedidoSeleccionado.getNumero()) + "?" + aviso,
                "Cancelar pedido", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        String error = pedidoSeleccionado.cancelar(nombreUsuario());
        if (!error.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    error,
                    "No se pudo cancelar", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        updatePedidosTab(pedidoManager);
        mostrarSeguimiento(pedidoSeleccionado);
    }//GEN-LAST:event_btn_cancelar_pedidoActionPerformed

    private void btn_nuevo_pedidoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_nuevo_pedidoActionPerformed
        pedidoSeleccionado = null;
        table_pedidos.clearSelection();
        mostrarPanelPedido("nuevo");
    }//GEN-LAST:event_btn_nuevo_pedidoActionPerformed

    private void updateComboColores() {
        combo_color_pedido.removeAllItems();
        combo_color_pedido.addItem("Color...");
        int indice = combo_modelo_pedido.getSelectedIndex();
        if (indice <= 0) {
            return;
        }
        Prenda prenda = buscarModeloDelCombo(indice);
        for (Tela tela : telaManager.getTelas()) {
            if (tela != null && tela.getTipo().equalsIgnoreCase(prenda.getTela().getTipo())) {
                combo_color_pedido.addItem(tela.getColor());
            }
        }
    }

    private Prenda buscarModeloDelCombo(int indice) {
        int posicion = 0;
        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda != null && prenda.puedeIncluirseEnPedido()) {
                posicion++;
                if (posicion == indice) {
                    return prenda;
                }
            }
        }
        return null;
    }

    private Tela buscarColorDelCombo(Prenda prenda, int indice) {
        int posicion = 0;
        for (Tela tela : telaManager.getTelas()) {
            if (tela != null && tela.getTipo().equalsIgnoreCase(prenda.getTela().getTipo())) {
                posicion++;
                if (posicion == indice) {
                    return tela;
                }
            }
        }
        return null;
    }

    private ExtraPedido buscarExtraDelCombo(int indice, int cantidad) {
        int posicion = 0;
        for (Servicio servicio : servicioManager.getServicios()) {
            if (servicio != null) {
                posicion++;
                if (posicion == indice) {
                    return new ExtraPedido("Servicio", servicio.getCodigo(), servicio.getNombre(), cantidad, servicio.getPrecioPorPrenda(), 0, true);
                }
            }
        }
        for (Paquete paquete : paqueteManager.getPaquetes()) {
            if (paquete != null) {
                posicion++;
                if (posicion == indice) {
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
            }
        }
        return null;
    }

    private void mostrarSeguimiento(Pedido pedido) {
        pedidoSeleccionado = pedido;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        seguimiento_titulo_display.setText("Pedido N° " + String.format("%04d", pedido.getNumero()));
        estado_pedido_display.setText(pedido.getEstado());
        estado_pedido_display.setForeground(colorEstado(pedido.getEstado()));
        cliente_seg_display.setText(pedido.getCliente().getNombre());
        entrega_seg_display.setText(pedido.getFechaEntrega().format(formato));
        prendas_seg_display.setText(String.valueOf(pedido.calcularTotalPrendas()));
        total_seg_display.setText("S/ " + String.format("%.2f", pedido.calcularTotal()));
        if (pedido.getEstadoAdelanto().equals("Pendiente")) {
            adelanto_display.setText("S/ " + String.format("%.2f", pedido.calcularTotal() * 0.5) + " - Pendiente");
        } else {
            adelanto_display.setText("S/ " + String.format("%.2f", pedido.getAdelanto()) + " - " + pedido.getEstadoAdelanto());
        }

        String estado = pedido.getEstado();
        boolean controlCalidad = estado.equals("En Acabado") || (estado.equals("En Confeccion") && !pedido.requiereAcabado());
        boolean puedeAvanzar = true;
        boolean leToca = esJefeProduccion();
        if (estado.equals("Registrado")) {
            btn_avanzar_pedido.setText("REGISTRAR ADELANTO 50%");
            leToca = esEjecutivoVentas();
        } else if (estado.equals("Confirmado")) {
            btn_avanzar_pedido.setText("INICIAR CORTE");
        } else if (estado.equals("En Corte")) {
            btn_avanzar_pedido.setText("PASAR A CONFECCION");
        } else if (estado.equals("En Confeccion") && pedido.requiereAcabado()) {
            btn_avanzar_pedido.setText("PASAR A ACABADO");
        } else if (estado.equals("Listo para Despacho")) {
            btn_avanzar_pedido.setText("REGISTRAR ENTREGA");
            leToca = esEjecutivoVentas();
        } else if (controlCalidad) {
            btn_avanzar_pedido.setText("REGISTRA EL CONTROL DE CALIDAD");
            puedeAvanzar = false;
        } else {
            btn_avanzar_pedido.setText("PEDIDO CERRADO");
            puedeAvanzar = false;
            leToca = true;
        }
        btn_avanzar_pedido.setVisible(leToca);
        btn_avanzar_pedido.setEnabled(puedeAvanzar);
        if (puedeAvanzar) {
            btn_avanzar_pedido.setBackground(new java.awt.Color(255, 45, 149));
        } else {
            btn_avanzar_pedido.setBackground(new java.awt.Color(31, 31, 31));
        }

        text_defecto_s.setText("0");
        text_defecto_m.setText("0");
        text_defecto_l.setText("0");
        text_defecto_xl.setText("0");
        text_defecto_s.setEnabled(controlCalidad);
        text_defecto_m.setEnabled(controlCalidad);
        text_defecto_l.setEnabled(controlCalidad);
        text_defecto_xl.setEnabled(controlCalidad);
        btn_registrar_calidad.setEnabled(controlCalidad);
        btn_cancelar_pedido.setEnabled(pedido.puedeModificarse());
        jPanel29.setVisible(esJefeProduccion());
        btn_cancelar_pedido.setVisible(esEjecutivoVentas());

        table_historial_pedido.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_historial_pedido.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_historial_pedido.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_historial_pedido.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_historial_pedido.getTableHeader().setPreferredSize(new java.awt.Dimension(table_historial_pedido.getColumnModel().getTotalColumnWidth(), 28));
        DefaultTableModel model = (DefaultTableModel) table_historial_pedido.getModel();
        model.setRowCount(0);
        for (int i = 0; i < pedido.getContadorHistorial(); i++) {
            HistorialEstado cambio = pedido.getHistorial()[i];
            model.addRow(new Object[]{cambio.getFechaHora().format(DateTimeFormatter.ofPattern("dd/MM HH:mm")), cambio.getEstado(), cambio.getDetalle(), cambio.getUsuario()});
        }

        mostrarPanelPedido("seguimiento");
    }

    private java.awt.Color colorEstado(String estado) {
        if (estado.equals("Confirmado")) {
            return new java.awt.Color(0, 194, 255);
        } else if (estado.equals("En Corte") || estado.equals("En Confeccion") || estado.equals("En Acabado")) {
            return new java.awt.Color(255, 230, 0);
        } else if (estado.equals("Listo para Despacho") || estado.equals("Entregado")) {
            return new java.awt.Color(0, 230, 118);
        } else if (estado.equals("Cancelado")) {
            return new java.awt.Color(255, 92, 173);
        }
        return new java.awt.Color(189, 189, 189);
    }

    private void mostrarPanelPedido(String tarjeta) {
        ((java.awt.CardLayout) jPanel31.getLayout()).show(jPanel31, tarjeta);
    }

        private Comprobante pedirComprobante(Pedido pedido) {
        String[] opciones = {"Boleta", "Factura"};
        int opcion = javax.swing.JOptionPane.showOptionDialog(this,
                "Que comprobante pide el cliente?", "Comprobante",
                javax.swing.JOptionPane.DEFAULT_OPTION, javax.swing.JOptionPane.QUESTION_MESSAGE,
                null, opciones, opciones[0]);
        if (opcion == -1) {
            return null;
        }

        Comprobante c;
        if (opcion == 0) {
            c = new Boleta(pedido);
        } else {
            String razon = javax.swing.JOptionPane.showInputDialog(this, "Razon social:", pedido.getCliente().getNombre());
            String ruc = javax.swing.JOptionPane.showInputDialog(this, "RUC:", pedido.getCliente().getDNI_RUC());
            c = new Factura(pedido, ruc, razon);
        }

        String error = c.validar();
        if (!error.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, error, "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return c;
    }

    private void mostrarComprobante(Comprobante c) {
        javax.swing.JTextArea area = new javax.swing.JTextArea(c.detalle());
        area.setFont(new java.awt.Font("Monospaced", java.awt.Font.PLAIN, 13));
        area.setEditable(false);
        javax.swing.JOptionPane.showMessageDialog(this, new javax.swing.JScrollPane(area),
                c.tipo() + " emitida", javax.swing.JOptionPane.INFORMATION_MESSAGE);
    }
    
    private boolean esJefeProduccion() {
        return empleado.puedeRegistrarProduccion();
    }

    private boolean esEjecutivoVentas() {
        return empleado.puedeGestionarPedidos();
    }

    private boolean tienePermiso(boolean permiso) {
        if (!permiso) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Tu rol no tiene permiso para esta accion.",
                    "Accion no permitida", javax.swing.JOptionPane.WARNING_MESSAGE);
        }
        return permiso;
    }

    public void updateTableroTab() {
        llenarEtapa("Registrado", list_registrado, registrado_num_display);
        llenarEtapa("Confirmado", list_confirmado, confirmado_num_display);
        llenarEtapa("En Corte", list_corte, corte_num_display);
        llenarEtapa("En Confeccion", list_confeccion, confeccion_num_display);
        llenarEtapa("En Acabado", list_acabado, acabado_num_display);
        llenarEtapa("Listo para Despacho", list_listo, listo_num_display);
    }

    private void llenarEtapa(String etapa, javax.swing.JList<String> lista, javax.swing.JLabel contador) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        javax.swing.DefaultListModel<String> modelo = new javax.swing.DefaultListModel<>();

        for (Pedido pedido : pedidoManager.getPedidos()) {
            if (pedido != null && pedido.getEstado().equals(etapa)) {
                String cliente = pedido.getCliente().getNombre();
                if (cliente.length() > 20) {
                    cliente = cliente.substring(0, 18) + "...";
                }
                modelo.addElement("<html><b>N° " + String.format("%04d", pedido.getNumero()) + "</b><br>" + cliente
                        + "<br><font color='#8A8A8A'>Entrega " + pedido.getFechaEntrega().format(formato) + "</font></html>");
            }
        }
        lista.setModel(modelo);
        if (modelo.getSize() == 1) {
            contador.setText("1 pedido");
        } else {
            contador.setText(modelo.getSize() + " pedidos");
        }
    }

    private void aplicarPermisos() {
        hub_tab1.setVisible(empleado.puedeGestionarCatalogo());
        hub_tab2.setVisible(empleado.puedeGestionarPersonal());
        hub_tab3.setVisible(empleado.puedeGestionarClientes());
        hub_tab4.setVisible(empleado.puedeGestionarCatalogo());
        hub_tab6.setVisible(empleado.puedeVerReportes());
        btn_nuevo_pedido.setVisible(empleado.puedeGestionarPedidos());

        mostrar("tablero");
        updateTableroTab();
        if (esEjecutivoVentas()) {
            mostrarPanelPedido("nuevo");
        } else {
            limpiarSeguimiento();
        }
    }

    private void limpiarSeguimiento() {
        pedidoSeleccionado = null;
        table_pedidos.clearSelection();
        seguimiento_titulo_display.setText("Elige un pedido de la tabla");
        estado_pedido_display.setText("");
        cliente_seg_display.setText("-");
        entrega_seg_display.setText("-");
        prendas_seg_display.setText("-");
        total_seg_display.setText("-");
        adelanto_display.setText("-");
        btn_avanzar_pedido.setVisible(false);
        jPanel29.setVisible(false);
        btn_cancelar_pedido.setVisible(false);

        table_historial_pedido.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_historial_pedido.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_historial_pedido.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_historial_pedido.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_historial_pedido.getTableHeader().setPreferredSize(new java.awt.Dimension(table_historial_pedido.getColumnModel().getTotalColumnWidth(), 28));
        DefaultTableModel model = (DefaultTableModel) table_historial_pedido.getModel();
        model.setRowCount(0);
        mostrarPanelPedido("seguimiento");
    }

    private String nombreUsuario() {
        return empleado.getNombres() + " " + empleado.getApellidos();
    }

    private void limpiarFormularioPedido() {
        pedidoActual = new Pedido(0, null, LocalDate.now(), null);
        pedido_num_display.setText("N° " + String.format("%04d", pedidoManager.getSiguienteNumero()) + "  -  " + LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        combo_cliente_pedido.setSelectedIndex(0);
        text_entrega_pedido.setText("");
        combo_modelo_pedido.setSelectedIndex(0);
        combo_talla_pedido.setSelectedIndex(1);
        text_cantidad_pedido.setText("");
        combo_extra_pedido.setSelectedIndex(0);
        text_cantidad_extra.setText("");
        updateItemsPedido(pedidoActual);
    }

    private void btn_reporte_produccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_reporte_produccionActionPerformed
        mostrarReporte("produccion");
    }//GEN-LAST:event_btn_reporte_produccionActionPerformed

    private void btn_reporte_consumoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_reporte_consumoActionPerformed
        mostrarReporte("consumo");
    }//GEN-LAST:event_btn_reporte_consumoActionPerformed

    private void btn_reporte_personalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_reporte_personalActionPerformed
        mostrarReporte("personal");
    }//GEN-LAST:event_btn_reporte_personalActionPerformed

    private void btn_reporte_ingresosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_reporte_ingresosActionPerformed
        mostrarReporte("ingresos");
    }//GEN-LAST:event_btn_reporte_ingresosActionPerformed

    private void btn_generar_reporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_generar_reporteActionPerformed
        LocalDate desde = null;
        LocalDate hasta = null;
        try {
            if (!text_desde_reporte.getText().trim().isEmpty()) {
                desde = LocalDate.parse(text_desde_reporte.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }
            if (!text_hasta_reporte.getText().trim().isEmpty()) {
                hasta = LocalDate.parse(text_hasta_reporte.getText().trim(), DateTimeFormatter.ofPattern("dd/MM/yyyy"));
            }
        } catch (DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe las fechas como dd/mm/aaaa (ej. 01/12/2026), o dejalas vacias para ver todos los pedidos.",
                    "Fecha no valida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (desde != null && hasta != null && hasta.isBefore(desde)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "La fecha Hasta no puede ser anterior a la fecha Desde.",
                    "Rango no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        reporteManager.setDesde(desde);
        reporteManager.setHasta(hasta);
        updateReportesTab();
    }//GEN-LAST:event_btn_generar_reporteActionPerformed

    public void updateReportesTab() {
        updateReporteProduccion();
        updateReporteConsumo();
        updateReportePersonal();
        updateReporteIngresos();
    }

    public void updateReporteProduccion() {
        table_reporte_produccion.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_produccion.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_reporte_produccion.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_reporte_produccion.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_reporte_produccion.getTableHeader().setPreferredSize(new java.awt.Dimension(table_reporte_produccion.getColumnModel().getTotalColumnWidth(), 34));

        DefaultTableModel model = (DefaultTableModel) table_reporte_produccion.getModel();
        model.setRowCount(0);
        String[] tallas = {"S", "M", "L", "XL"};
        int[] totalesTalla = new int[4];
        int totalPrendas = 0;

        for (Prenda prenda : prendaManager.getPrendas()) {
            if (prenda == null) {
                continue;
            }
            for (int i = 0; i < telaManager.getContadorTelas(); i++) {
                String color = telaManager.getTelas()[i].getColor();
                if (colorRepetido(color, i)) {
                    continue;
                }
                int[] cantidades = new int[4];
                int total = 0;
                for (int j = 0; j < tallas.length; j++) {
                    cantidades[j] = reporteManager.contarPrendasProducidas(prenda, color, tallas[j]);
                    totalesTalla[j] = totalesTalla[j] + cantidades[j];
                    total = total + cantidades[j];
                }
                if (total > 0) {
                    model.addRow(new Object[]{prenda.getNombre(), color, cantidades[0], cantidades[1], cantidades[2], cantidades[3], total});
                    totalPrendas = totalPrendas + total;
                }
            }
        }
        model.addRow(new Object[]{"TOTAL", "", totalesTalla[0], totalesTalla[1], totalesTalla[2], totalesTalla[3], totalPrendas});
    }

    private boolean colorRepetido(String color, int hasta) {
        for (int i = 0; i < hasta; i++) {
            if (telaManager.getTelas()[i].getColor().equalsIgnoreCase(color)) {
                return true;
            }
        }
        return false;
    }

    public void updateReporteConsumo() {
        table_reporte_consumo.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_consumo.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_reporte_consumo.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_reporte_consumo.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_reporte_consumo.getTableHeader().setPreferredSize(new java.awt.Dimension(table_reporte_consumo.getColumnModel().getTotalColumnWidth(), 34));
        table_stock_bajo.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_stock_bajo.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_stock_bajo.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_stock_bajo.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_stock_bajo.getTableHeader().setPreferredSize(new java.awt.Dimension(table_stock_bajo.getColumnModel().getTotalColumnWidth(), 34));

        DefaultTableModel model = (DefaultTableModel) table_reporte_consumo.getModel();
        model.setRowCount(0);
        double totalTela = 0;
        double totalMerma = 0;
        int totalDefectuosas = 0;

        for (Pedido pedido : pedidoManager.getPedidos()) {
            if (pedido != null && pedido.pasoPorCorte() && reporteManager.estaEnRango(pedido)) {
                model.addRow(new Object[]{String.format("%04d", pedido.getNumero()), String.format("%.2f", pedido.getMetrosTela()),
                    String.format("%.2f", pedido.calcularMerma()), pedido.getPrendasDefectuosas()});
                totalTela = totalTela + pedido.getMetrosTela();
                totalMerma = totalMerma + pedido.calcularMerma();
                totalDefectuosas = totalDefectuosas + pedido.getPrendasDefectuosas();
            }
        }
        model.addRow(new Object[]{"TOTAL", String.format("%.2f", totalTela), String.format("%.2f", totalMerma), totalDefectuosas});

        DefaultTableModel modelStock = (DefaultTableModel) table_stock_bajo.getModel();
        modelStock.setRowCount(0);
        for (Tela tela : telaManager.getTelas()) {
            agregarStockBajo(modelStock, "Tela", tela);
        }
        for (Insumo insumo : insumoManager.getInsumos()) {
            agregarStockBajo(modelStock, "Insumo", insumo);
        }
        stock_bajo_num_display.setText(modelStock.getRowCount() + " por reponer");
    }

    private void agregarStockBajo(DefaultTableModel model, String material, Inventariable item) {
        if (item != null && item.estaBajoStockMinimo()) {
            model.addRow(new Object[]{material, item.getDescripcion(), item.describirStock(), item.describirMinimo()});
        }
    }

    public void updateReportePersonal() {
        table_ventas_ejecutivo.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_ventas_ejecutivo.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_ventas_ejecutivo.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_ventas_ejecutivo.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_ventas_ejecutivo.getTableHeader().setPreferredSize(new java.awt.Dimension(table_ventas_ejecutivo.getColumnModel().getTotalColumnWidth(), 34));
        table_entregas_jefe.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_entregas_jefe.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_entregas_jefe.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_entregas_jefe.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_entregas_jefe.getTableHeader().setPreferredSize(new java.awt.Dimension(table_entregas_jefe.getColumnModel().getTotalColumnWidth(), 34));

        DefaultTableModel model = (DefaultTableModel) table_ventas_ejecutivo.getModel();
        model.setRowCount(0);
        int totalVendidos = 0;

        for (Empleado ejecutivo : empleadoManager.getEmpleados()) {
            if (ejecutivo == null) {
                continue;
            }
            int vendidos = reporteManager.contarPedidosVendidos(ejecutivo);
            if (ejecutivo instanceof EjecutivoVentas || vendidos > 0) {
                model.addRow(new Object[]{ejecutivo.getNombres() + " " + ejecutivo.getApellidos(), vendidos});
                totalVendidos = totalVendidos + vendidos;
            }
        }
        model.addRow(new Object[]{"TOTAL", totalVendidos});

        DefaultTableModel modelJefes = (DefaultTableModel) table_entregas_jefe.getModel();
        modelJefes.setRowCount(0);
        int totalATiempo = 0;

        for (Empleado jefe : empleadoManager.getEmpleados()) {
            if (jefe == null) {
                continue;
            }
            int aTiempo = reporteManager.contarEntregadosATiempo(jefe);
            if (jefe instanceof JefeProduccion || aTiempo > 0) {
                modelJefes.addRow(new Object[]{jefe.getNombres() + " " + jefe.getApellidos(), aTiempo});
                totalATiempo = totalATiempo + aTiempo;
            }
        }
        modelJefes.addRow(new Object[]{"TOTAL", totalATiempo});
    }

    public void updateReporteIngresos() {
        table_reporte_ingresos.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_reporte_ingresos.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_reporte_ingresos.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_reporte_ingresos.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_reporte_ingresos.getTableHeader().setPreferredSize(new java.awt.Dimension(table_reporte_ingresos.getColumnModel().getTotalColumnWidth(), 34));

        DefaultTableModel model = (DefaultTableModel) table_reporte_ingresos.getModel();
        model.setRowCount(0);
        String[] conceptos = {"Polo", "Jean", "Casaca", "Servicio", "Paquete"};
        String[] nombres = {"Polos", "Jeans", "Casacas", "Servicios de acabado", "Paquetes"};
        double totalIngresos = 0;
        double totalCosto = 0;

        for (int i = 0; i < conceptos.length; i++) {
            double ingresos = reporteManager.calcularIngresos(conceptos[i]);
            double costo = reporteManager.calcularCosto(conceptos[i]);
            model.addRow(new Object[]{nombres[i], String.format("%.2f", ingresos), String.format("%.2f", costo), String.format("%.2f", ingresos - costo)});
            totalIngresos = totalIngresos + ingresos;
            totalCosto = totalCosto + costo;
        }
        model.addRow(new Object[]{"TOTAL", String.format("%.2f", totalIngresos), String.format("%.2f", totalCosto), String.format("%.2f", totalIngresos - totalCosto)});
    }

    private void mostrarReporte(String tarjeta) {
        ((java.awt.CardLayout) jPanel43.getLayout()).show(jPanel43, tarjeta);

        java.awt.Color rosa = new java.awt.Color(255, 45, 149);
        java.awt.Color oscuro = new java.awt.Color(26, 26, 26);
        java.awt.Color negro = new java.awt.Color(11, 11, 11);
        java.awt.Color gris = new java.awt.Color(189, 189, 189);

        btn_reporte_produccion.setBackground(tarjeta.equals("produccion") ? rosa : oscuro);
        btn_reporte_produccion.setForeground(tarjeta.equals("produccion") ? negro : gris);
        btn_reporte_consumo.setBackground(tarjeta.equals("consumo") ? rosa : oscuro);
        btn_reporte_consumo.setForeground(tarjeta.equals("consumo") ? negro : gris);
        btn_reporte_personal.setBackground(tarjeta.equals("personal") ? rosa : oscuro);
        btn_reporte_personal.setForeground(tarjeta.equals("personal") ? negro : gris);
        btn_reporte_ingresos.setBackground(tarjeta.equals("ingresos") ? rosa : oscuro);
        btn_reporte_ingresos.setForeground(tarjeta.equals("ingresos") ? negro : gris);
    }

    private void btn_registrar_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_registrar_empleadoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarPersonal())) {
            return;
        }
        if (!formularioEmpleadoValido()) {
            return;
        }
        if (empleadoManager.obtenerEmpleadoPorDNI(text_dni_empleado.getText().trim()) != null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ya existe un empleado con este DNI.\nSi quieres cambiar sus datos, usa Modificar.",
                    "Empleado repetido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (empleadoManager.obtenerEmpleadoPorUsuario(text_usuario_empleado.getText().trim()) != null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ya existe un empleado con este usuario. Elige otro.",
                    "Usuario repetido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (empleadoManager.agregarEmpleado(crearEmpleadoDesdeFormulario()) == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No se pudo registrar: la lista de empleados esta llena.",
                    "Sin espacio", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        updatePersonalTab(empleadoManager);
        limpiarFormularioEmpleado();
    }//GEN-LAST:event_btn_registrar_empleadoActionPerformed

    private void btn_modificar_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_modificar_empleadoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarPersonal())) {
            return;
        }
        if (!formularioEmpleadoValido()) {
            return;
        }
        String DNI = text_dni_empleado.getText().trim();
        Empleado empleadoPorDNI = empleadoManager.obtenerEmpleadoPorDNI(DNI);
        if (empleadoPorDNI == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No hay ningun empleado con este DNI.\nPara agregarlo, usa Registrar.",
                    "Empleado no encontrado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Empleado empleadoPorUsuario = empleadoManager.obtenerEmpleadoPorUsuario(text_usuario_empleado.getText().trim());
        if (empleadoPorUsuario != null && empleadoPorUsuario != empleadoPorDNI) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Ya existe otro empleado con este usuario. Elige otro.",
                    "Usuario repetido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        Empleado empleadoModificado = crearEmpleadoDesdeFormulario();
        if (empleadoPorDNI == empleado && empleadoPorDNI.getClass() != empleadoModificado.getClass()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No puedes cambiar tu propio rol mientras tienes la sesion abierta.",
                    "Rol no permitido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        empleadoManager.modificarEmpleadoPorDNI(DNI, empleadoModificado);
        if (empleadoPorDNI == empleado) {
            inicialesText.setText(("" + empleado.getNombres().trim().charAt(0) + empleado.getApellidos().trim().charAt(0)).toUpperCase());
            usernameDisplay.setText(empleado.getNombres().trim() + " " + empleado.getApellidos().trim());
        }
        updatePersonalTab(empleadoManager);
        limpiarFormularioEmpleado();
    }//GEN-LAST:event_btn_modificar_empleadoActionPerformed

    private void btn_eliminar_empleadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_eliminar_empleadoActionPerformed
        if (!tienePermiso(empleado.puedeGestionarPersonal())) {
            return;
        }
        String DNI = text_dni_empleado.getText().trim();
        if (DNI.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Elige un empleado de la tabla o escribe su DNI.",
                    "Falta el DNI", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        Empleado empleadoPorDNI = empleadoManager.obtenerEmpleadoPorDNI(DNI);
        if (empleadoPorDNI == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No hay ningun empleado con este DNI.",
                    "Empleado no encontrado", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (empleadoPorDNI == empleado) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "No puedes eliminar tu propia cuenta mientras tienes la sesion abierta.",
                    "Eliminacion no permitida", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                "Eliminar a " + empleadoPorDNI.getNombres() + " " + empleadoPorDNI.getApellidos() + " (" + DNI + ")?",
                "Eliminar empleado", javax.swing.JOptionPane.YES_NO_OPTION);
        if (respuesta == javax.swing.JOptionPane.YES_OPTION) {
            empleadoManager.removerEmpleadoPorDNI(DNI);
            updatePersonalTab(empleadoManager);
            limpiarFormularioEmpleado();
        }
    }//GEN-LAST:event_btn_eliminar_empleadoActionPerformed

    private void table_empleadosMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_table_empleadosMouseReleased
        int fila = table_empleados.getSelectedRow();
        if (fila == -1) {
            return;
        }
        Empleado empleadoElegido = empleadoManager.obtenerEmpleadoPorDNI(table_empleados.getValueAt(fila, 0).toString());
        if (empleadoElegido == null) {
            return;
        }

        text_dni_empleado.setText(empleadoElegido.getDNI());
        text_nombres_empleado.setText(empleadoElegido.getNombres());
        text_apellidos_empleado.setText(empleadoElegido.getApellidos());
        text_usuario_empleado.setText(empleadoElegido.getUsuario());
        text_contrasenia_empleado.setText(empleadoElegido.getContrasenia());
        if (empleadoElegido instanceof EjecutivoVentas) {
            opti_ejecutivo.setSelected(true);
        } else if (empleadoElegido instanceof JefeProduccion) {
            opti_jefe.setSelected(true);
        } else {
            opti_administrador.setSelected(true);
        }
    }//GEN-LAST:event_table_empleadosMouseReleased

    private void text_dni_empleadoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_text_dni_empleadoKeyTyped
        char tecla = evt.getKeyChar();
        boolean lleno = text_dni_empleado.getText().length() >= 8
                && text_dni_empleado.getSelectedText() == null;
        if (!Character.isDigit(tecla) || lleno) {
            evt.consume();
        }
    }//GEN-LAST:event_text_dni_empleadoKeyTyped

    private void rolEmpleadoItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_rolEmpleadoItemStateChanged
        javax.swing.JRadioButton[] opciones = {opti_administrador, opti_ejecutivo, opti_jefe};
        for (javax.swing.JRadioButton opcion : opciones) {
            java.awt.Color colorBorde;
            if (opcion.isSelected()) {
                colorBorde = new java.awt.Color(255, 45, 149);
            } else {
                colorBorde = new java.awt.Color(46, 46, 46);
            }
            opcion.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                    javax.swing.BorderFactory.createLineBorder(colorBorde),
                    javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
        }
    }//GEN-LAST:event_rolEmpleadoItemStateChanged

    public void updatePersonalTab(EmpleadoManager empleadoManager) {
        table_empleados.getTableHeader().setBackground(new java.awt.Color(20, 20, 20));
        table_empleados.getTableHeader().setForeground(new java.awt.Color(138, 138, 138));
        table_empleados.getTableHeader().setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 12));
        table_empleados.getTableHeader().setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(36, 36, 36)));
        table_empleados.getTableHeader().setPreferredSize(new java.awt.Dimension(table_empleados.getColumnModel().getTotalColumnWidth(), 34));
        table_empleados.getColumnModel().getColumn(4).setPreferredWidth(140);

        DefaultTableModel model = (DefaultTableModel) table_empleados.getModel();
        model.setRowCount(0);

        for (Empleado empleadoRegistrado : empleadoManager.getEmpleados()) {
            if (empleadoRegistrado != null) {
                model.addRow(new Object[]{empleadoRegistrado.getDNI(), empleadoRegistrado.getNombres(), empleadoRegistrado.getApellidos(),
                    empleadoRegistrado.getUsuario(), empleadoRegistrado.getRol()});
            }
        }
        empleados_num_display.setText(empleadoManager.getContadorEmpleados() + " Empleados");
    }

    private boolean formularioEmpleadoValido() {
        if (text_dni_empleado.getText().trim().length() != 8) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El DNI debe tener 8 digitos.",
                    "DNI incompleto", javax.swing.JOptionPane.WARNING_MESSAGE);
            text_dni_empleado.requestFocus();
            return false;
        }
        if (text_nombres_empleado.getText().trim().isEmpty() || text_apellidos_empleado.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe los nombres y los apellidos.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (text_usuario_empleado.getText().trim().isEmpty() || text_contrasenia_empleado.getPassword().length == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el usuario y la contraseña.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private Empleado crearEmpleadoDesdeFormulario() {
        String DNI = text_dni_empleado.getText().trim();
        String nombres = text_nombres_empleado.getText().trim();
        String apellidos = text_apellidos_empleado.getText().trim();
        String usuario = text_usuario_empleado.getText().trim();
        String contrasenia = new String(text_contrasenia_empleado.getPassword());

        if (opti_ejecutivo.isSelected()) {
            return new EjecutivoVentas(DNI, nombres, apellidos, usuario, contrasenia, "Ejecutivo de Ventas");
        }
        if (opti_jefe.isSelected()) {
            return new JefeProduccion(DNI, nombres, apellidos, usuario, contrasenia, "Jefe de Produccion");
        }
        return new Administrador(DNI, nombres, apellidos, usuario, contrasenia, "Administrador");
    }

    private void limpiarFormularioEmpleado() {
        text_dni_empleado.setText("");
        text_nombres_empleado.setText("");
        text_apellidos_empleado.setText("");
        text_usuario_empleado.setText("");
        text_contrasenia_empleado.setText("");
        opti_administrador.setSelected(true);
        table_empleados.clearSelection();
    }

    private Tela crearTelaDesdeFormulario() {
        String tipo = text_tipo_tela.getText().trim();
        String color = text_color_tela.getText().trim();
        double metrosStock = Double.parseDouble(text_metros_tela.getText().trim());
        double metrosMinimo = Double.parseDouble(text_minimo_tela.getText().trim());
        double costoPorMetro = Double.parseDouble(text_costo_tela.getText().trim());

        return new Tela(tipo, color, metrosStock, metrosMinimo, costoPorMetro);
    }

    private Insumo crearInsumoDesdeFormulario() {
        String tipo = combo_tipo_insumo.getSelectedItem().toString();
        String nombre = text_nombre_insumo.getText().trim();
        int stock = Integer.parseInt(text_stock_insumo.getText().trim());
        int stockMinimo = Integer.parseInt(text_minimo_insumo.getText().trim());

        return new Insumo(tipo, nombre, stock, stockMinimo);
    }

    private Servicio crearServicioDesdeFormulario() {
        String nombre = text_nombre_servicio.getText().trim();
        String descripcion = text_descripcion_servicio.getText().trim();
        double precioPorPrenda = Double.parseDouble(text_precio_servicio.getText().trim());
        double costoPorPrenda = Double.parseDouble(text_costo_servicio.getText().trim());

        return new Servicio(nombre, descripcion, precioPorPrenda, costoPorPrenda);
    }

    private Paquete crearPaqueteDesdeFormulario() {
        String nombre = text_nombre_paquete.getText().trim();
        double precioPromocional = Double.parseDouble(text_precio_promo.getText().trim());

        Paquete paquete = new Paquete(nombre, precioPromocional);
        for (int i = 0; i < paqueteActual.getContadorItems(); i++) {
            paquete.agregarItem(paqueteActual.getItems()[i]);
        }
        return paquete;
    }

    private boolean formularioTelaValido() {
        if (text_tipo_tela.getText().trim().isEmpty() || text_color_tela.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Completa el tipo y el color de la tela.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!esNumeroValido(text_metros_tela.getText()) || !esNumeroValido(text_minimo_tela.getText()) || !esNumeroValido(text_costo_tela.getText())) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Los metros en stock, el stock minimo y el costo por metro deben ser numeros (ej. 95.5).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean formularioInsumoValido() {
        if (text_nombre_insumo.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el nombre o la descripcion del insumo.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!esEnteroValido(text_stock_insumo.getText()) || !esEnteroValido(text_minimo_insumo.getText())) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El stock y el stock minimo deben ser numeros enteros (ej. 200).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean formularioServicioValido() {
        if (text_nombre_servicio.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el nombre del servicio.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!esNumeroValido(text_precio_servicio.getText()) || !esNumeroValido(text_costo_servicio.getText())) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El precio y el costo por prenda deben ser numeros (ej. 2.50).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean formularioPaqueteValido() {
        if (text_nombre_paquete.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el nombre del paquete.",
                    "Faltan datos", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (paqueteActual.getContadorItems() == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Agrega al menos una prenda o servicio al paquete.",
                    "Paquete vacio", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        if (!esNumeroValido(text_precio_promo.getText()) || Double.parseDouble(text_precio_promo.getText().trim()) == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El precio promocional debe ser un numero mayor a 0 (ej. 199.00).",
                    "Numero no valido", javax.swing.JOptionPane.WARNING_MESSAGE);
            return false;
        }
        return true;
    }

    private boolean esNumeroValido(String texto) {
        try {
            return Double.parseDouble(texto.trim()) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean esEnteroValido(String texto) {
        try {
            return Integer.parseInt(texto.trim()) >= 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void limpiarFormularioTela() {
        text_tipo_tela.setText("");
        text_color_tela.setText("");
        text_metros_tela.setText("");
        text_minimo_tela.setText("");
        text_costo_tela.setText("");
        table_telas.clearSelection();
    }

    private void limpiarFormularioInsumo() {
        combo_tipo_insumo.setSelectedIndex(0);
        text_nombre_insumo.setText("");
        text_stock_insumo.setText("");
        text_minimo_insumo.setText("");
        table_insumos.clearSelection();
    }

    private void limpiarFormularioServicio() {
        text_precio_servicio.setText("");
        text_costo_servicio.setText("");
        text_nombre_servicio.setText("");
        text_descripcion_servicio.setText("");
        table_servicios.clearSelection();
    }

    private void limpiarFormularioPaquete() {
        text_nombre_paquete.setText("");
        text_precio_promo.setText("");
        text_cantidad_paquete.setText("1");
        combo_agregar_paquete.setSelectedIndex(0);
        paqueteActual = new Paquete("", 0);
        updateItemsPaquete(paqueteActual);
        table_paquetes.clearSelection();
    }

    private void mostrarMateria(String tarjeta) {
        ((java.awt.CardLayout) jPanel20.getLayout()).show(jPanel20, tarjeta);

        java.awt.Color rosa = new java.awt.Color(255, 45, 149);
        java.awt.Color oscuro = new java.awt.Color(26, 26, 26);
        java.awt.Color negro = new java.awt.Color(11, 11, 11);
        java.awt.Color gris = new java.awt.Color(189, 189, 189);

        btn_telas.setBackground(tarjeta.equals("telas") ? rosa : oscuro);
        btn_telas.setForeground(tarjeta.equals("telas") ? negro : gris);
        btn_insumos.setBackground(tarjeta.equals("insumos") ? rosa : oscuro);
        btn_insumos.setForeground(tarjeta.equals("insumos") ? negro : gris);
        btn_servicios.setBackground(tarjeta.equals("servicios") ? rosa : oscuro);
        btn_servicios.setForeground(tarjeta.equals("servicios") ? negro : gris);
        btn_paquetes.setBackground(tarjeta.equals("paquetes") ? rosa : oscuro);
        btn_paquetes.setForeground(tarjeta.equals("paquetes") ? negro : gris);
    }


    private Cliente crearClienteDesdeFormulario() {
        String DNI_RUC = text_ruc_dni.getText().trim();
        String nombre = text_name.getText().trim();
        String telefono = text_phone.getText().trim();
        String correo = text_correo.getText().trim();
        String direccion = text_direccion.getText().trim();

        if (opti_mayorista.isSelected()) {
            return new Mayorista(DNI_RUC, nombre, telefono, correo, direccion, "Mayorista");
        } else if (opti_insti.isSelected()) {
            return new Institucional(DNI_RUC, nombre, telefono, correo, direccion, "Institucional");
        } else {
            return new Minorista(DNI_RUC, nombre, telefono, correo, direccion, "Minorista");
        }
    }

    private boolean formularioValido() {
        String DNI_RUC = text_ruc_dni.getText().trim();
        if (DNI_RUC.length() != limiteDocumento) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "El " + tipoDocumento() + " debe tener " + limiteDocumento + " digitos.",
                    "Documento incompleto", javax.swing.JOptionPane.WARNING_MESSAGE);
            text_ruc_dni.requestFocus();
            return false;
        }
        if (text_name.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Escribe el nombre o la razon social.",
                    "Falta el nombre", javax.swing.JOptionPane.WARNING_MESSAGE);
            text_name.requestFocus();
            return false;
        }
        return true;
    }

    private void revisarDocumentoRepetido() {
        String DNI_RUC = text_ruc_dni.getText().trim();
        boolean existe = !DNI_RUC.isEmpty() && clienteManager.obtenerClientePorDNI_RUC(DNI_RUC) != null;

        aviso_documento.setText("<html>Ya existe un cliente con este " + tipoDocumento() + ".<br>"
                + "En su lugar se modificar\u00e1 su informaci\u00f3n<br>si le das a Modificar.</html>");
        aviso_documento.setVisible(existe);

        java.awt.Color colorBorde;
        if (existe) {
            colorBorde = new java.awt.Color(255, 45, 149);
        } else {
            colorBorde = new java.awt.Color(46, 46, 46);
        }
        text_ruc_dni.setBorder(javax.swing.BorderFactory.createCompoundBorder(
                javax.swing.BorderFactory.createLineBorder(colorBorde),
                javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10)));
    }

    private String tipoDocumento() {
        if (limiteDocumento == 8) {
            return "DNI";
        }
        return "RUC";
    }

    private void limpiarFormulario() {
        elegirDocumento(true);
        text_ruc_dni.setText("");
        text_name.setText("");
        text_phone.setText("");
        text_correo.setText("");
        text_direccion.setText("");
        opti_minorista.setSelected(true);
        table_clients.clearSelection();
        revisarDocumentoRepetido();
    }

    private void elegirDocumento(boolean esDni) {
        java.awt.Color rosa = new java.awt.Color(255, 45, 149);
        java.awt.Color oscuro = new java.awt.Color(26, 26, 26);
        java.awt.Color negro = new java.awt.Color(11, 11, 11);
        java.awt.Color gris = new java.awt.Color(189, 189, 189);

        btn_dni.setBackground(esDni ? rosa : oscuro);
        btn_dni.setForeground(esDni ? negro : gris);
        btn_ruc.setBackground(esDni ? oscuro : rosa);
        btn_ruc.setForeground(esDni ? gris : negro);

        int nuevoLimite;
        if (esDni) {
            number_set_display1.setText("Número de DNI");
            nuevoLimite = 8;
        } else {
            number_set_display1.setText("Número de RUC");
            nuevoLimite = 11;
        }

        if (nuevoLimite != limiteDocumento) {
            text_ruc_dni.setText("");
        }
        limiteDocumento = nuevoLimite;
        revisarDocumentoRepetido();

    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        javax.swing.UIManager.put("swing.boldMetal", Boolean.FALSE);
        javax.swing.UIManager.put("TableHeader.cellBorder", javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Metal".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel MPClick;
    private javax.swing.JLabel aviso_documento;
    private javax.swing.JButton btn_dni;
    private javax.swing.JButton btn_eliminar;
    private javax.swing.JButton btn_modificar;
    private javax.swing.JButton btn_registrar;
    private javax.swing.JButton btn_ruc;
    private javax.swing.JLabel clientesClick;
    private javax.swing.JLabel clients_num_display;
    private javax.swing.ButtonGroup grupo_tipo_cliente;
    private javax.swing.JPanel hub_tab1;
    private javax.swing.JPanel hub_tab2;
    private javax.swing.JPanel hub_tab3;
    private javax.swing.JPanel hub_tab4;
    private javax.swing.JPanel hub_tab5;
    private javax.swing.JPanel hub_tab6;
    private javax.swing.JLabel inicialesText;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JPanel modelo_prendas_tab;
    private javax.swing.JLabel nota_descuento;
    private javax.swing.JLabel number_set_display;
    private javax.swing.JLabel number_set_display1;
    private javax.swing.JLabel number_set_display2;
    private javax.swing.JLabel number_set_display3;
    private javax.swing.JLabel number_set_display4;
    private javax.swing.JLabel number_set_display5;
    private javax.swing.JRadioButton opti_insti;
    private javax.swing.JRadioButton opti_mayorista;
    private javax.swing.JRadioButton opti_minorista;
    private javax.swing.JLabel pedidosClick;
    private javax.swing.JLabel personalClick;
    private javax.swing.JLabel prendasClick;
    private javax.swing.JLabel reportesClick;
    private javax.swing.JPanel tab_clientes;
    private javax.swing.JPanel tab_materia;
    private javax.swing.JPanel tab_pedidos;
    private javax.swing.JPanel tab_personal;
    private javax.swing.JPanel tab_reportes;
    private javax.swing.JTable table_clients;
    private javax.swing.JTextField text_correo;
    private javax.swing.JTextField text_direccion;
    private javax.swing.JTextField text_name;
    private javax.swing.JTextField text_phone;
    private javax.swing.JTextField text_ruc_dni;
    private javax.swing.JLabel usernameDisplay;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JButton btn_telas;
    private javax.swing.JButton btn_insumos;
    private javax.swing.JButton btn_servicios;
    private javax.swing.JButton btn_paquetes;
    private javax.swing.JSeparator jSeparator2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel tab_telas;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel telas_num_display;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable table_telas;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JTextField text_tipo_tela;
    private javax.swing.JTextField text_color_tela;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JTextField text_metros_tela;
    private javax.swing.JTextField text_costo_tela;
    private javax.swing.JButton btn_registrar_tela;
    private javax.swing.JButton btn_modificar_tela;
    private javax.swing.JButton btn_eliminar_tela;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JList<String> list_stock_bajo;
    private javax.swing.JPanel tab_insumos;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel insumos_num_display;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable table_insumos;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JTextField text_nombre_insumo;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JComboBox<String> combo_tipo_insumo;
    private javax.swing.JTextField text_stock_insumo;
    private javax.swing.JTextField text_minimo_insumo;
    private javax.swing.JButton btn_registrar_insumo;
    private javax.swing.JButton btn_modificar_insumo;
    private javax.swing.JButton btn_eliminar_insumo;
    private javax.swing.JPanel tab_servicios;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel servicios_num_display;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable table_servicios;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JTextField text_nombre_servicio;
    private javax.swing.JTextField text_precio_servicio;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JTextField text_descripcion_servicio;
    private javax.swing.JButton btn_registrar_servicio;
    private javax.swing.JButton btn_modificar_servicio;
    private javax.swing.JButton btn_eliminar_servicio;
    private javax.swing.JPanel tab_paquetes;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel paquetes_num_display;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTable table_paquetes;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JTextField text_nombre_paquete;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JTable table_items_paquete;
    private javax.swing.JComboBox<String> combo_agregar_paquete;
    private javax.swing.JTextField text_cantidad_paquete;
    private javax.swing.JButton btn_agregar_paquete;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel suma_normal_display;
    private javax.swing.JTextField text_precio_promo;
    private javax.swing.JButton btn_registrar_paquete;
    private javax.swing.JButton btn_modificar_paquete;
    private javax.swing.JButton btn_eliminar_paquete;
    private javax.swing.ButtonGroup grupo_estado_prenda;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel prendas_num_display;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTable table_prendas;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JButton btn_polo;
    private javax.swing.JButton btn_jean;
    private javax.swing.JButton btn_casaca;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JTextField text_nombre_prenda;
    private javax.swing.JComboBox<String> combo_tela_prenda;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JTextField text_consumo_s;
    private javax.swing.JTextField text_consumo_m;
    private javax.swing.JTextField text_consumo_l;
    private javax.swing.JTextField text_consumo_xl;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JTextField text_minutos_prenda;
    private javax.swing.JTextField text_precio_prenda;
    private javax.swing.JTextField text_costura_prenda;
    private javax.swing.JLabel label_lavado_prenda;
    private javax.swing.JLabel label_forro_prenda;
    private javax.swing.JLabel label_cierres_prenda;
    private javax.swing.JLabel label_broches_prenda;
    private javax.swing.JTextField text_lavado_prenda;
    private javax.swing.JTextField text_forro_prenda;
    private javax.swing.JTextField text_cierres_prenda;
    private javax.swing.JTextField text_broches_prenda;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JRadioButton opti_activo;
    private javax.swing.JRadioButton opti_descontinuado;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JButton btn_talla_s;
    private javax.swing.JButton btn_talla_m;
    private javax.swing.JButton btn_talla_l;
    private javax.swing.JButton btn_talla_xl;
    private javax.swing.JLabel costo_prenda_display;
    private javax.swing.JLabel detalle_costo_display;
    private javax.swing.JButton btn_registrar_prenda;
    private javax.swing.JButton btn_modificar_prenda;
    private javax.swing.JButton btn_eliminar_prenda;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel pedidos_num_display;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTable table_pedidos;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JPanel jPanel31;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel pedido_num_display;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JComboBox<String> combo_cliente_pedido;
    private javax.swing.JTextField text_entrega_pedido;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JComboBox<String> combo_modelo_pedido;
    private javax.swing.JComboBox<String> combo_color_pedido;
    private javax.swing.JComboBox<String> combo_talla_pedido;
    private javax.swing.JTextField text_cantidad_pedido;
    private javax.swing.JButton btn_agregar_detalle;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTable table_detalle_pedido;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JComboBox<String> combo_extra_pedido;
    private javax.swing.JTextField text_cantidad_extra;
    private javax.swing.JButton btn_agregar_extra;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JTable table_extras_pedido;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel descuento_display;
    private javax.swing.JLabel total_prendas_display;
    private javax.swing.JLabel total_pedido_display;
    private javax.swing.JButton btn_registrar_pedido;
    private javax.swing.JButton btn_limpiar_pedido;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JLabel seguimiento_titulo_display;
    private javax.swing.JLabel estado_pedido_display;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel cliente_seg_display;
    private javax.swing.JLabel entrega_seg_display;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel prendas_seg_display;
    private javax.swing.JLabel total_seg_display;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel adelanto_display;
    private javax.swing.JButton btn_avanzar_pedido;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel85;
    private javax.swing.JLabel jLabel86;
    private javax.swing.JLabel jLabel87;
    private javax.swing.JLabel jLabel88;
    private javax.swing.JTextField text_defecto_s;
    private javax.swing.JTextField text_defecto_m;
    private javax.swing.JTextField text_defecto_l;
    private javax.swing.JTextField text_defecto_xl;
    private javax.swing.JButton btn_registrar_calidad;
    private javax.swing.JLabel jLabel89;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JTable table_historial_pedido;
    private javax.swing.JButton btn_cancelar_pedido;
    private javax.swing.JButton btn_nuevo_pedido;
    private javax.swing.JLabel jLabel90;
    private javax.swing.JTextField text_minimo_tela;
    private javax.swing.JLabel jLabel91;
    private javax.swing.JTextField text_costo_servicio;
    private javax.swing.JLabel jLabel92;
    private javax.swing.JLabel jLabel93;
    private javax.swing.JPanel jPanel32;
    private javax.swing.JButton btn_reporte_produccion;
    private javax.swing.JButton btn_reporte_consumo;
    private javax.swing.JButton btn_reporte_personal;
    private javax.swing.JButton btn_reporte_ingresos;
    private javax.swing.JLabel jLabel94;
    private javax.swing.JTextField text_desde_reporte;
    private javax.swing.JLabel jLabel95;
    private javax.swing.JTextField text_hasta_reporte;
    private javax.swing.JButton btn_generar_reporte;
    private javax.swing.JSeparator jSeparator3;
    private javax.swing.JPanel jPanel43;
    private javax.swing.JPanel jPanel34;
    private javax.swing.JPanel jPanel33;
    private javax.swing.JLabel jLabel96;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JTable table_reporte_produccion;
    private javax.swing.JPanel jPanel37;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JLabel jLabel97;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JTable table_reporte_consumo;
    private javax.swing.JPanel jPanel36;
    private javax.swing.JLabel jLabel98;
    private javax.swing.JLabel stock_bajo_num_display;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JTable table_stock_bajo;
    private javax.swing.JPanel jPanel40;
    private javax.swing.JPanel jPanel38;
    private javax.swing.JLabel jLabel99;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JTable table_ventas_ejecutivo;
    private javax.swing.JPanel jPanel39;
    private javax.swing.JLabel jLabel100;
    private javax.swing.JScrollPane jScrollPane16;
    private javax.swing.JTable table_entregas_jefe;
    private javax.swing.JPanel jPanel42;
    private javax.swing.JPanel jPanel41;
    private javax.swing.JLabel jLabel101;
    private javax.swing.JScrollPane jScrollPane17;
    private javax.swing.JTable table_reporte_ingresos;
    private javax.swing.JButton btn_cerrar_sesion;
    private javax.swing.ButtonGroup grupo_rol_empleado;
    private javax.swing.JLabel jLabel102;
    private javax.swing.JLabel jLabel103;
    private javax.swing.JPanel jPanel44;
    private javax.swing.JLabel jLabel104;
    private javax.swing.JLabel empleados_num_display;
    private javax.swing.JScrollPane jScrollPane18;
    private javax.swing.JTable table_empleados;
    private javax.swing.JPanel jPanel45;
    private javax.swing.JLabel jLabel105;
    private javax.swing.JLabel jLabel106;
    private javax.swing.JTextField text_dni_empleado;
    private javax.swing.JLabel jLabel107;
    private javax.swing.JLabel jLabel108;
    private javax.swing.JTextField text_nombres_empleado;
    private javax.swing.JTextField text_apellidos_empleado;
    private javax.swing.JLabel jLabel109;
    private javax.swing.JLabel jLabel110;
    private javax.swing.JTextField text_usuario_empleado;
    private javax.swing.JPasswordField text_contrasenia_empleado;
    private javax.swing.JLabel jLabel111;
    private javax.swing.JRadioButton opti_administrador;
    private javax.swing.JRadioButton opti_ejecutivo;
    private javax.swing.JRadioButton opti_jefe;
    private javax.swing.JButton btn_registrar_empleado;
    private javax.swing.JButton btn_modificar_empleado;
    private javax.swing.JButton btn_eliminar_empleado;
    private javax.swing.JPanel tab_tablero;
    private javax.swing.JLabel jLabel112;
    private javax.swing.JLabel jLabel113;
    private javax.swing.JPanel jPanel46;
    private javax.swing.JLabel jLabel115;
    private javax.swing.JLabel jLabel114;
    private javax.swing.JLabel registrado_num_display;
    private javax.swing.JScrollPane jScrollPane19;
    private javax.swing.JList<String> list_registrado;
    private javax.swing.JPanel jPanel47;
    private javax.swing.JLabel jLabel117;
    private javax.swing.JLabel jLabel116;
    private javax.swing.JLabel confirmado_num_display;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JList<String> list_confirmado;
    private javax.swing.JPanel jPanel48;
    private javax.swing.JLabel jLabel119;
    private javax.swing.JLabel jLabel118;
    private javax.swing.JLabel corte_num_display;
    private javax.swing.JScrollPane jScrollPane21;
    private javax.swing.JList<String> list_corte;
    private javax.swing.JPanel jPanel49;
    private javax.swing.JLabel jLabel121;
    private javax.swing.JLabel jLabel120;
    private javax.swing.JLabel confeccion_num_display;
    private javax.swing.JScrollPane jScrollPane22;
    private javax.swing.JList<String> list_confeccion;
    private javax.swing.JPanel jPanel50;
    private javax.swing.JLabel jLabel123;
    private javax.swing.JLabel jLabel122;
    private javax.swing.JLabel acabado_num_display;
    private javax.swing.JScrollPane jScrollPane23;
    private javax.swing.JList<String> list_acabado;
    private javax.swing.JPanel jPanel51;
    private javax.swing.JLabel jLabel125;
    private javax.swing.JLabel jLabel124;
    private javax.swing.JLabel listo_num_display;
    private javax.swing.JScrollPane jScrollPane24;
    private javax.swing.JList<String> list_listo;
    private javax.swing.JPanel hub_tab7;
    private javax.swing.JLabel tableroClick;
    // End of variables declaration//GEN-END:variables
}
