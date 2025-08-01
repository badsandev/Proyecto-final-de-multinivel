package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.table.DefaultTableModel;
import modelo.PedidoDAO;
import vista.frmPedidoPendienteC;

/**
 * La clase ControladorPedidosPendientesC permite gestionar las acciones relacionadas con
 * el formulario de pedidos pendientes del cliente (frmPedidoPendienteC).
 * Este controlador escucha eventos de botones como "Actualizar" y coordina la carga
 * de datos desde la base de datos hacia la tabla del formulario.
 *
 * @author [TuNombre]
 */
public class ControladorPedidosPendientesC implements ActionListener {

    /**
     * El formulario frmPedidoPendienteC representa la interfaz gráfica donde se muestran
     * los pedidos pendientes del cliente.
     */
    private frmPedidoPendienteC frmPedidosPendC;

    /**
     * El objeto PedidoDAO permite interactuar con la base de datos para obtener
     * los pedidos pendientes asociados al cliente.
     */
    private PedidoDAO daoPedido;

    /**
     * ID del cliente cuyos pedidos pendientes se van a mostrar.
     */
    private int idCliente;

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente
     * del formulario y el ID del cliente.
     *
     * @param frmPedidosPendC Instancia del formulario de pedidos pendientes.
     * @param idCliente         ID del cliente cuyos pedidos se mostrarán.
     */
    public ControladorPedidosPendientesC(frmPedidoPendienteC frmPedidosPendC, int idCliente) {
        this.frmPedidosPendC = frmPedidosPendC;
        this.daoPedido = new PedidoDAO();
        this.idCliente = idCliente;
    }

    /**
     * Inicializa la ventana de pedidos pendientes, configura su título,
     * asigna los listeners a los botones y hace visible la ventana.
     */
    public void iniciar() {
        frmPedidosPendC.setTitle("¡Tus pedidos!");
        frmPedidosPendC.getBtnActualizarPP().addActionListener(this);
        frmPedidosPendC.setVisible(true);
    }

    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Actualizar la lista de pedidos pendientes del cliente
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmPedidosPendC.getBtnActualizarPP().equals(e.getSource())) {
            DefaultTableModel modelo = daoPedido.obtenerPedidosPendientesCliente(idCliente);
            frmPedidosPendC.getTblPedidoPendiente().setModel(modelo);
        }
    }
}