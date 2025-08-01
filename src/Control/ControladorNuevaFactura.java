package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import modelo.*;
import vista.*;

/**
 * La clase ControladorNuevaFactura permite gestionar las acciones relacionadas con
 * el formulario de nueva venta (frmNuevaVenta).
 * Este controlador escucha eventos de botones como "Añadir Platillo" y "Asignar Pedido",
 * además de coordinar la interacción entre la interfaz gráfica, la base de datos y el modelo de factura.
 *
 * @author [Juan]
 */
public class ControladorNuevaFactura implements ActionListener {

    /**
     * El formulario frmNuevaVenta representa la interfaz gráfica donde se crea un nuevo pedido.
     */
    private frmNuevaVenta frmNuevaV;

    /**
     * El objeto PedidoDAO permite interactuar con la base de datos para operaciones relacionadas con pedidos.
     */
    private PedidoDAO daoPedido;

    /**
     * El objeto MenuDAO permite interactuar con la base de datos para operaciones relacionadas con menús.
     */
    private MenuDAO daoMenu;

    /**
     * El objeto PersonaDAO permite interactuar con la base de datos para obtener información del cliente.
     */
    private PersonaDAO daoPersona;

    /**
     * Objeto FacturaVenta que almacena los detalles del pedido actual.
     */
    private FacturaVenta factura;

    /**
     * Hora actual en la que se genera el pedido.
     */
    private Hora horaActual;

    /**
     * Fecha actual en la que se genera el pedido.
     */
    private Fecha fechaActual;

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente del formulario.
     *
     * @param frmNuevaV Instancia del formulario de nueva venta.
     */
    public ControladorNuevaFactura(frmNuevaVenta frmNuevaV) {
        this.frmNuevaV = frmNuevaV;
        this.daoPedido = new PedidoDAO();
        this.daoPersona = new PersonaDAO();
        this.daoMenu = new MenuDAO();
        this.factura = new FacturaVenta();
        this.horaActual = new Hora();
        this.fechaActual = new Fecha();
    }

    /**
     * Inicializa la ventana del formulario de nueva venta, configura su título,
     * botones, carga datos iniciales y hace visible la ventana.
     */
    public void iniciar() {
        frmNuevaV.setTitle("Crear un pedido");

        // Listeners
        frmNuevaV.getBtnAnadirPlatillo().addActionListener(this);
        frmNuevaV.getBtnAsignarPedido().addActionListener(this);
        frmNuevaV.getCmTipoMenu().addActionListener(this);

        // Inicializar interfaz
        frmNuevaV.getLblTotal().setText("0");

        cargarClientes();
        cargarTiposMenu();
        cargarPlatillos();  // Inicial en base al primer tipo

        frmNuevaV.setVisible(true);
    }

    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Añadir platillo a la tabla de pedidos
     * - Confirmar el pedido
     * - Cambiar el tipo de menú para recargar platillos
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource().equals(frmNuevaV.getBtnAnadirPlatillo())) {
            agregarPlatilloATabla();
        } else if (e.getSource().equals(frmNuevaV.getBtnAsignarPedido())) {
            confirmarPedido();
        } else if (e.getSource().equals(frmNuevaV.getCmTipoMenu())) {
            cargarPlatillos();
        }
    }

    // --- Cargar datos ---

    /**
     * Carga los nombres de los clientes desde la base de datos y los agrega al JComboBox.
     */
    public void cargarClientes() {
        List<String> clientes = daoPersona.obtenerNombresClientes(); // Ej: "1234 - Juan Pérez"
        JComboBox<String> cmb = frmNuevaV.getCmbCliente();
        cmb.removeAllItems();
        for (String cliente : clientes) {
            cmb.addItem(cliente);
        }
    }

    /**
     * Carga los tipos de menú disponibles desde la base de datos y los agrega al JComboBox.
     */
    public void cargarTiposMenu() {
        List<String> tipos = daoMenu.obtenerTiposDeMenu();
        JComboBox<String> cmb = frmNuevaV.getCmTipoMenu();
        cmb.removeAllItems();
        for (String tipo : tipos) {
            cmb.addItem(tipo);
        }
    }

    /**
     * Carga los platillos disponibles según el tipo de menú seleccionado.
     */
    public void cargarPlatillos() {
        JComboBox<String> cmb = frmNuevaV.getCmMenu();
        cmb.removeAllItems();
        String tipoSeleccionado = (String) frmNuevaV.getCmTipoMenu().getSelectedItem();
        if (tipoSeleccionado != null) {
            List<String> platillos = daoMenu.obtenerPlatillosPorTipoMenu(tipoSeleccionado);
            for (String platillo : platillos) {
                cmb.addItem(platillo);
            }
        }
    }

    // --- Lógica del pedido ---

    /**
     * Agrega el platillo seleccionado a la tabla de pedidos junto con cantidad y precio.
     */
    public void agregarPlatilloATabla() {
        String nombrePlatillo = (String) frmNuevaV.getCmMenu().getSelectedItem();
        if (nombrePlatillo == null || nombrePlatillo.isEmpty()) return;

        int cantidad = (int) frmNuevaV.getSpinnerCantidad().getValue();
        if (cantidad <= 0) {
            mensaje("Cantidad no válida.");
            return;
        }

        int idMenu = daoMenu.obtenerIdPorNombre(nombrePlatillo);
        double precioUnitario = daoMenu.obtenerPrecioPorNombre(nombrePlatillo);
        Menu menu = daoMenu.obtenerMenuPorId(idMenu);

        factura.agregarDetalle(menu, cantidad, precioUnitario);

        // Mostrar en tabla
        DefaultTableModel modelo = (DefaultTableModel) frmNuevaV.getTblPedidos().getModel();
        modelo.addRow(new Object[]{
            menu.getNombreTipoMenu(),
            menu.getNombre(),
            cantidad,
            "$" + precioUnitario,
            "$" + (precioUnitario * cantidad)
        });

        // Actualizar total
        double total = factura.calcularPrecioTotal();
        frmNuevaV.getLblTotal().setText(String.valueOf(total));
    }

    /**
     * Confirma el pedido, registra los datos en la base de datos y limpia la interfaz.
     */
    public void confirmarPedido() {
        String clienteSel = (String) frmNuevaV.getCmbCliente().getSelectedItem();
        if (clienteSel == null || clienteSel.isEmpty()) {
            mensaje("Seleccione un cliente válido.");
            return;
        }

        int idCliente = Integer.parseInt(clienteSel.split(" - ")[0]);
        Cliente cliente = (Cliente) daoPersona.obtenerClientePorId(idCliente);

        factura.setObjCliente(cliente);
        factura.setMetodoPago((String) frmNuevaV.getCmMedioPago().getSelectedItem());
        factura.setFecha(fechaActual.toString());
        factura.setIdFactura(generarIdFactura(factura));

        daoPedido.cargarPedidoPendiente(factura, horaActual.toString());

        mensaje("Pedido registrado correctamente.");
        limpiarTablaYTotal();
    }

    /**
     * Limpia la tabla de pedidos y reinicia el total a cero.
     */
    public void limpiarTablaYTotal() {
        DefaultTableModel modelo = (DefaultTableModel) frmNuevaV.getTblPedidos().getModel();
        modelo.setRowCount(0);
        frmNuevaV.getLblTotal().setText("0");
    }

    // --- Utilidades ---

    /**
     * Genera un ID único para la factura basado en la fecha, cliente y número aleatorio.
     *
     * @param factura Objeto FacturaVenta del cual se extrae la información necesaria.
     * @return Cadena de texto con el ID generado.
     */
    public String generarIdFactura(FacturaVenta factura) {
        String fechaFormateada = factura.getFecha().replaceAll("[-/]", "");
        String cedula = String.valueOf(factura.getObjCliente().getNumeroId());
        String cedulaRecortada = cedula.length() >= 3 ? cedula.substring(0, 3) : String.format("%03d", Integer.parseInt(cedula));
        int aleatorio = (int) (Math.random() * 9000) + 1000;
        return fechaFormateada + cedulaRecortada + aleatorio;
    }

    /**
     * Muestra un mensaje emergente al usuario.
     *
     * @param msj Mensaje a mostrar.
     */
    public void mensaje(String msj) {
        JOptionPane.showMessageDialog(null, msj);
    }

    /**
     * Limpia todos los campos de texto y JComboBox dentro de un contenedor.
     *
     * @param contenedor El contenedor que contiene los campos a limpiar.
     */
    public void limpiarCampos(Container contenedor) {
        for (Component c : contenedor.getComponents()) {
            if (c instanceof JTextField) {
                ((JTextField) c).setText("");
            } else if (c instanceof JComboBox) {
                ((JComboBox<?>) c).setSelectedIndex(0);
            } else if (c instanceof Container) {
                limpiarCampos((Container) c);
            }
        }
    }
}