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
 * La clase ControladorNuevoPedidoCliente permite gestionar las acciones relacionadas con
 * el formulario de nuevo pedido para un cliente (frmPedidoCliente).
 * Este controlador escucha eventos de botones como "Nuevo Platillo" y "Confirmar Pedido",
 * además de coordinar la interacción entre la interfaz gráfica, la base de datos y el modelo de factura.
 *
 * @author [Juan]
 */
public class ControladorNuevoPedidoCliente implements ActionListener, Runnable {

    /**
     * Objeto Hora que representa la hora actual del sistema.
     */
    private Hora objH;

    /**
     * Hilo encargado de actualizar la hora en tiempo real en la interfaz.
     */
    private Thread hilo;

    /**
     * Objeto Fecha que representa la fecha actual del sistema.
     */
    private Fecha objFecha;

    /**
     * El formulario frmPedidoCliente es la interfaz donde el cliente realiza su pedido.
     */
    private frmPedidoCliente frmPedidoC;

    /**
     * DAO utilizado para operaciones con menús en la base de datos.
     */
    private MenuDAO menuDAO;

    /**
     * DAO utilizado para operaciones con personas/usuarios en la base de datos.
     */
    private PersonaDAO personaDAO;

    /**
     * DAO utilizado para operaciones con pedidos en la base de datos.
     */
    private PedidoDAO pedidoDAO;

    /**
     * Ventana emergente que muestra la confirmación del pedido antes de registrarlo.
     */
    private frmConfirmarPedido frmConfirmarP;

    /**
     * Objeto FacturaVenta que almacena los detalles del pedido actual.
     */
    private FacturaVenta factura;

    /**
     * ID del cliente que está realizando el pedido.
     */
    private int idCliente;

    /**
     * Devuelve el ID del cliente asociado al pedido.
     *
     * @return ID del cliente.
     */
    public int getIdCliente() {
        return idCliente;
    }

    /**
     * Establece el ID del cliente asociado al pedido.
     *
     * @param idCliente Nuevo ID del cliente.
     */
    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente del formulario.
     *
     * @param frmPedidoC Instancia del formulario de pedido para cliente.
     */
    public ControladorNuevoPedidoCliente(frmPedidoCliente frmPedidoC) {
        this.frmPedidoC = frmPedidoC;
        this.objH = new Hora();
        this.objFecha = new Fecha();
        this.hilo = new Thread(this);
        this.menuDAO = new MenuDAO();
        this.personaDAO = new PersonaDAO();
        this.pedidoDAO = new PedidoDAO();
        frmConfirmarP = new frmConfirmarPedido(frmPedidoC);
        this.factura = new FacturaVenta();
    }

    /**
     * Constructor por defecto que crea una nueva instancia del formulario de pedido.
     */
    public ControladorNuevoPedidoCliente() {
        this.frmPedidoC = new frmPedidoCliente();
    }

    /**
     * Inicializa la ventana del formulario de nuevo pedido, configura su título,
     * botones, inicia el hilo de la hora, carga tipos de menú y platillos disponibles,
     * y hace visible la ventana.
     */
    public void iniciar() {
        frmPedidoC.setTitle("Realizar pedido");
        frmPedidoC.getBtnConfirmarPedido().addActionListener(this);
        frmPedidoC.getBtnNuevoPlatillo().addActionListener(this);
        frmPedidoC.getBtnpdf().addActionListener(this);
        hilo.start();
        frmPedidoC.getLblFecha().setText("" + objFecha);
        frmPedidoC.getInHora().setText("" + objH);
        cargarTiposMenu();
        frmPedidoC.getPnlPDF().setVisible(false);
        cargarPlatillos();

        frmPedidoC.getCmTipoMenu().addActionListener(e -> {
            cargarPlatillos();
        });
        frmPedidoC.setVisible(true);
    }

    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Añadir platillo al pedido
     * - Confirmar el pedido
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmPedidoC.getBtnNuevoPlatillo().equals(e.getSource())) {
            System.out.println("A");
            String nombrePlatillo = frmPedidoC.getCmPlatillo().getSelectedItem().toString();
            int idMenu = menuDAO.obtenerIdPorNombre(nombrePlatillo);
            double precioUnitario = menuDAO.obtenerPrecioPorNombre(nombrePlatillo);
            int cantidad = Integer.parseInt(frmPedidoC.getSpinnerCantidad().getValue().toString());

            Menu objMenu = menuDAO.obtenerMenuPorId(idMenu);
            factura.agregarDetalle(objMenu, cantidad, precioUnitario);

            double total = factura.calcularPrecioTotal();
            frmPedidoC.getLblTotal().setText("Total: $" + total);

            actualizarTablaPedido();

        } else if (frmPedidoC.getBtnConfirmarPedido().equals(e.getSource())) {
            abrirVentanaConfirmacion();
            frmPedidoC.getPnlPDF().setVisible(true);
        }else if (frmPedidoC.getBtnpdf().equals(e.getSource())){
            ArchivoPdf objPDF = new ArchivoPdf();
           objPDF.generarFactura(factura);
        }
    }

    /**
     * Carga los tipos de menú desde la base de datos y los agrega al JComboBox.
     */
    public void cargarTiposMenu() {
        List<String> tipos = menuDAO.obtenerTiposDeMenu();
        frmPedidoC.getCmTipoMenu().removeAllItems();
        for (String tipo : tipos) {
            frmPedidoC.getCmTipoMenu().addItem(tipo);
        }
    }

    /**
     * Carga los platillos disponibles según el tipo de menú seleccionado.
     */
    public void cargarPlatillos() {
        frmPedidoC.getCmPlatillo().removeAllItems();
        String tipoSeleccionado = frmPedidoC.getCmTipoMenu().getSelectedItem().toString();
        List<String> platillos = menuDAO.obtenerPlatillosPorTipoMenu(tipoSeleccionado);
        for (String platillo : platillos) {
            frmPedidoC.getCmPlatillo().addItem(platillo);
        }
    }

    /**
     * Abre la ventana de confirmación del pedido, muestra los detalles y permite confirmar o cancelar.
     */
    public void abrirVentanaConfirmacion() {
        frmConfirmarP.setLocationRelativeTo(null);
        factura.setFecha(objFecha.toString());
        factura.setIdFactura(generarIdFactura(factura));
        Cliente cliente = (Cliente) personaDAO.obtenerClientePorId(idCliente);
        factura.setObjCliente(cliente);
        factura.setMetodoPago("efectivo");

        frmConfirmarP.getLblPagar().setText("Total: $" + factura.calcularPrecioTotal());
        frmConfirmarP.getLblCliente().setText(cliente.getNombre() + " " + cliente.getApellido());
        frmConfirmarP.getLblDireccion().setText(cliente.getDireccion());

        DefaultTableModel modelo = (DefaultTableModel) frmConfirmarP.getTblPedidos().getModel();
        modelo.setRowCount(0);

        for (DetalleFactura detalle : factura.getDetalles()) {
            modelo.addRow(new Object[]{
                detalle.getObjMenu().getNombreTipoMenu(),
                detalle.getObjMenu().getNombre(),
                detalle.getCantidad(),
                "$" + detalle.getPrecioUnitario()
            });
        }

        frmConfirmarP.getBtnCancelar().addActionListener(ev -> frmConfirmarP.dispose());

        frmConfirmarP.getBtnConfirmar().addActionListener(ev -> {
            String hora_actual = objH.toString();
            pedidoDAO.cargarPedidoPendiente(factura, hora_actual);
            mensaje("¡pedido cargado como pendiente, a la espera de aprobación!");
            limpiarCampos(frmPedidoC);
            frmConfirmarP.dispose();
        });

        frmConfirmarP.setVisible(true);
    }

    /**
     * Actualiza la tabla de pedidos con los nuevos platillos agregados.
     */
    public void actualizarTablaPedido() {
        DefaultTableModel modelo = (DefaultTableModel) frmPedidoC.getTblPedidos().getModel();

        String fecha = objFecha.toString();
        String tipoMenu = frmPedidoC.getCmTipoMenu().getSelectedItem().toString();
        String nombrePlatillo = frmPedidoC.getCmPlatillo().getSelectedItem().toString();
        int cantidad = Integer.parseInt(frmPedidoC.getSpinnerCantidad().getValue().toString());
        double precioUnitario = menuDAO.obtenerPrecioPorNombre(nombrePlatillo);
        double precioTotal = precioUnitario * cantidad;

        modelo.addRow(new Object[]{
            fecha, tipoMenu, nombrePlatillo, cantidad,
            "$" + precioUnitario, "$" + precioTotal
        });
    }

    /**
     * Mantiene la hora actualizada en la interfaz en tiempo real mediante un hilo.
     */
    @Override
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            SwingUtilities.invokeLater(() -> {
                objH.incSS();
                frmPedidoC.getInHora().setText(objH.toString());
                frmPedidoC.getLblFecha().setText(objFecha.toString());
            });

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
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

    /**
     * Genera un ID único para la factura basado en la fecha, cliente y número aleatorio.
     *
     * @param factura Objeto FacturaVenta del cual se extrae la información necesaria.
     * @return Cadena de texto con el ID generado.
     */
    public String generarIdFactura(FacturaVenta factura) {
        String fechaFormateada = factura.getFecha().replaceAll("[-/]", "");
        String cedula = String.valueOf(factura.getObjCliente().getNumeroId());
        String cedulaRecortada = cedula.length() >= 3 ? cedula.substring(0, 3) :
                String.format("%03d", Integer.parseInt(cedula));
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
}