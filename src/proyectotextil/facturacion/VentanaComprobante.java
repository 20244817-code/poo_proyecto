package proyectotextil.facturacion;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import proyectotextil.cliente.Cliente;

/**
 * Ventana (JDialog) para pedir los datos del comprobante al despachar un pedido
 * y para mostrar el comprobante ya emitido. Esta hecha a mano (sin .form).
 */
public class VentanaComprobante extends JDialog {

    private static final Color FONDO = new Color(11, 11, 11);
    private static final Color TARJETA = new Color(20, 20, 20);
    private static final Color ROSA = new Color(255, 45, 149);
    private static final Color TEXTO = new Color(229, 229, 229);
    private static final Color GRIS = new Color(138, 138, 138);

    private String[] resultado = null;

    private final Facturable pedido;
    private final ComprobanteManager manager;
    private final Cliente cliente;
    private JRadioButton opcionBoleta;
    private JRadioButton opcionFactura;
    private JTextField campoDocumento;
    private JTextField campoNombre;
    private JLabel etiquetaDocumento;
    private JLabel etiquetaNombre;
    private JLabel mensaje;

    private VentanaComprobante(Frame dueno, Facturable pedido, ComprobanteManager manager) {
        super(dueno, "Emitir comprobante", true);
        this.pedido = pedido;
        this.manager = manager;
        this.cliente = pedido.getCliente();
        armarFormulario();
    }

    private VentanaComprobante(Frame dueno, Comprobante comprobante) {
        super(dueno, comprobante.getTipo() + " " + comprobante.getNumero(), true);
        this.pedido = null;
        this.manager = null;
        this.cliente = null;
        armarVista(comprobante);
    }

    /**
     * Pide al usuario el tipo de comprobante y los datos del receptor.
     * Devuelve {tipo, documento, nombre} ya validados, o null si cancela.
     */
    public static String[] solicitarDatos(Frame dueno, Facturable pedido, ComprobanteManager manager) {
        VentanaComprobante ventana = new VentanaComprobante(dueno, pedido, manager);
        ventana.setVisible(true);
        return ventana.resultado;
    }

    /** Muestra un comprobante ya emitido. */
    public static void mostrar(Frame dueno, Comprobante comprobante) {
        new VentanaComprobante(dueno, comprobante).setVisible(true);
    }

    private void armarFormulario() {
        JPanel raiz = new JPanel(new BorderLayout(0, 14));
        raiz.setBackground(FONDO);
        raiz.setBorder(BorderFactory.createEmptyBorder(20, 24, 20, 24));

        JLabel titulo = new JLabel("Comprobante de pago - Pedido N° " + String.format("%04d", pedido.getNumero()));
        titulo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 17));
        titulo.setForeground(Color.WHITE);
        raiz.add(titulo, BorderLayout.NORTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setBackground(TARJETA);
        centro.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 4, 5, 4);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;

        opcionBoleta = crearOpcion("Boleta");
        opcionFactura = crearOpcion("Factura");
        ButtonGroup grupo = new ButtonGroup();
        grupo.add(opcionBoleta);
        grupo.add(opcionFactura);
        opcionBoleta.setSelected(true);
        JPanel opciones = new JPanel();
        opciones.setBackground(TARJETA);
        opciones.add(opcionBoleta);
        opciones.add(opcionFactura);
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        centro.add(opciones, c);

        c.gridwidth = 1;
        etiquetaDocumento = crearEtiqueta("DNI / RUC");
        c.gridx = 0;
        c.gridy = 1;
        c.weightx = 0;
        centro.add(etiquetaDocumento, c);
        campoDocumento = crearCampo();
        c.gridx = 1;
        c.weightx = 1;
        centro.add(campoDocumento, c);

        etiquetaNombre = crearEtiqueta("Nombre");
        c.gridx = 0;
        c.gridy = 2;
        c.weightx = 0;
        centro.add(etiquetaNombre, c);
        campoNombre = crearCampo();
        c.gridx = 1;
        c.weightx = 1;
        centro.add(campoNombre, c);

        double[] r = Comprobante.calcularResumen(pedido);
        JLabel resumen = new JLabel("<html>Subtotal S/ " + String.format("%.2f", r[0]) + "  |  Descuento S/ " + String.format("%.2f", r[1])
                + "<br>IGV (18%) S/ " + String.format("%.2f", r[3]) + "  |  <b>Total S/ " + String.format("%.2f", r[4]) + "</b>"
                + "<br>Adelanto pagado S/ " + String.format("%.2f", r[5]) + "  |  <b>Saldo a pagar S/ " + String.format("%.2f", r[6]) + "</b></html>");
        resumen.setForeground(TEXTO);
        resumen.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        c.gridx = 0;
        c.gridy = 3;
        c.gridwidth = 2;
        c.insets = new Insets(14, 4, 4, 4);
        centro.add(resumen, c);

        mensaje = new JLabel(" ");
        mensaje.setForeground(ROSA);
        mensaje.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        c.gridy = 4;
        c.insets = new Insets(4, 4, 4, 4);
        centro.add(mensaje, c);
        raiz.add(centro, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setBackground(FONDO);
        JButton cancelar = crearBoton("Cancelar", false);
        JButton emitir = crearBoton("Emitir y entregar", true);
        botones.add(cancelar);
        botones.add(emitir);
        raiz.add(botones, BorderLayout.SOUTH);

        opcionBoleta.addActionListener(e -> cargarDatosPorDefecto());
        opcionFactura.addActionListener(e -> cargarDatosPorDefecto());
        cancelar.addActionListener(e -> dispose());
        emitir.addActionListener(e -> confirmar());

        cargarDatosPorDefecto();
        setContentPane(raiz);
        setPreferredSize(new Dimension(520, 400));
        pack();
        setLocationRelativeTo(getOwner());
    }

    private void cargarDatosPorDefecto() {
        String documento = cliente.getDNI_RUC();
        mensaje.setText(" ");
        if (opcionFactura.isSelected()) {
            etiquetaDocumento.setText("RUC");
            etiquetaNombre.setText("Razon social");
            campoDocumento.setText(documento.length() == 11 ? documento : "");
            campoNombre.setText(cliente.getNombre());
        } else {
            etiquetaDocumento.setText("DNI / RUC");
            etiquetaNombre.setText("Nombre");
            campoDocumento.setText(documento);
            campoNombre.setText(cliente.getNombre());
        }
    }

    private void confirmar() {
        String tipo = opcionFactura.isSelected() ? ComprobanteManager.FACTURA : ComprobanteManager.BOLETA;
        String documento = campoDocumento.getText().trim();
        String nombre = campoNombre.getText().trim();
        String errores = manager.validarReceptor(tipo, documento, nombre);
        if (!errores.isEmpty()) {
            mensaje.setText("<html>" + errores.replace("\n", "<br>") + "</html>");
            return;
        }
        resultado = new String[]{tipo, documento, nombre};
        dispose();
    }

    private void armarVista(Comprobante comprobante) {
        JPanel raiz = new JPanel(new BorderLayout(0, 12));
        raiz.setBackground(FONDO);
        raiz.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JTextArea area = new JTextArea(comprobante.generarTexto());
        area.setEditable(false);
        area.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        area.setBackground(TARJETA);
        area.setForeground(TEXTO);
        area.setCaretPosition(0);
        area.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(46, 46, 46)));
        raiz.add(scroll, BorderLayout.CENTER);

        JPanel botones = new JPanel();
        botones.setBackground(FONDO);
        JButton cerrar = crearBoton("Cerrar", true);
        cerrar.addActionListener(e -> dispose());
        botones.add(cerrar);
        raiz.add(botones, BorderLayout.SOUTH);

        setContentPane(raiz);
        setPreferredSize(new Dimension(640, 620));
        pack();
        setLocationRelativeTo(getOwner());
    }

    private JRadioButton crearOpcion(String texto) {
        JRadioButton boton = new JRadioButton(texto);
        boton.setBackground(TARJETA);
        boton.setForeground(TEXTO);
        boton.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        boton.setFocusPainted(false);
        return boton;
    }

    private JLabel crearEtiqueta(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(GRIS);
        etiqueta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return etiqueta;
    }

    private JTextField crearCampo() {
        JTextField campo = new JTextField(22);
        campo.setBackground(new Color(26, 26, 26));
        campo.setForeground(Color.WHITE);
        campo.setCaretColor(ROSA);
        campo.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(46, 46, 46)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)));
        return campo;
    }

    private JButton crearBoton(String texto, boolean principal) {
        JButton boton = new JButton(texto);
        boton.setFocusPainted(false);
        boton.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 13));
        boton.setPreferredSize(new Dimension(150, 36));
        if (principal) {
            boton.setBackground(ROSA);
            boton.setForeground(Color.BLACK);
        } else {
            boton.setBackground(TARJETA);
            boton.setForeground(TEXTO);
        }
        boton.setBorder(BorderFactory.createLineBorder(ROSA));
        boton.setOpaque(true);
        return boton;
    }
}
