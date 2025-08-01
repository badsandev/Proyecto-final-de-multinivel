package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import vista.*;

/**
 * La clase ControladorPrincipalCliente permite gestionar las acciones relacionadas con
 * la ventana principal del cliente (frmCliente).
 * Este controlador escucha eventos de botones y menús, y coordina la apertura
 * de ventanas secundarias como realizar pedidos o ver pedidos pendientes.
 *
 * @author [Juan]
 */
public class ControladorPrincipalCliente implements ActionListener {

    /**
     * El formulario frmCliente representa la ventana principal del cliente,
     * desde donde puede realizar pedidos y revisar su estado.
     */
    private final frmCliente frmCliente;

    /**
     * ID del cliente autenticado en el sistema.
     */
    private final int idUsuarioCliente;

    
    private frmPedidoCliente frmPedido;
    
    frmPedidoPendienteC frmPendiente;

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente
     * del formulario principal del cliente y su ID.
     *
     * @param frmCliente Instancia del formulario principal del cliente.
     * @param idUsuarioCliente ID del cliente autenticado.
     */
    public ControladorPrincipalCliente(frmCliente frmCliente, int idUsuarioCliente) {
        this.frmCliente = frmCliente;
        this.idUsuarioCliente = idUsuarioCliente;
        
        this.frmPendiente = new frmPedidoPendienteC();

        frmPedido = new frmPedidoCliente();
    }

    /**
     * Inicializa la ventana principal del cliente, configura su título,
     * posición, visibilidad y asigna los listeners a los botones.
     */
    public void iniciar() {
        frmCliente.setTitle("Bienvenido cliente - ID: " + idUsuarioCliente);
        frmCliente.setLocationRelativeTo(null);

        frmCliente.getBtnRealizarPedid().addActionListener(this);
        frmCliente.getBtnPedidosPendientes().addActionListener(this);
        iniciarListener(frmCliente);
        iniciarMenuItems(frmCliente.getMenuBarra());

        frmCliente.setVisible(true);
    }

    /**
     * Método que responde a los eventos generados por los botones y menús del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Realizar un nuevo pedido
     * - Ver pedidos pendientes
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmCliente.getBtnRealizarPedid().equals(e.getSource()) || 
                frmCliente.getHbtnRealizarP().equals(e.getSource())) {
            iniciarVentana(frmPedido);
        } 

        else if (frmCliente.getBtnPedidosPendientes().equals(e.getSource()) ||
                frmCliente.getHbtnPedidosPend().equals(e.getSource())) {
            iniciarVentana(frmPendiente);
        }
        else if (frmCliente.getBtnSalir().equals(e.getSource()) ||
                frmCliente.getHbtnSalir().equals(e.getSource())) {
            frmCliente.dispose();
            ControladorLogin controlLogin = new ControladorLogin();
            controlLogin.iniciar();
        }
        
    }
    
    /**
     * Muestra una ventana interna. Si ya está visible, la trae al frente.
     *
     * @param frm Ventana interna a mostrar.
     */
    public void iniciarVentana(JInternalFrame frm) {
        if (frm.isVisible()) {
            frm.toFront();
            frm.getFocusOwner();
            try {
                frm.setSelected(true);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frm, "Error: no se puede activar la ventana");
            }
        } else {
            if (!frmCliente.getContenedor().isAncestorOf(frm)) {
                frmCliente.getContenedor().add(frm);
                asignarControlador(frm);
            } else {
                frmCliente.getContenedor().setSelectedFrame(frm);
                asignarControlador(frm);
            }
        }
        frm.setVisible(true);
    }
    
    /**
     * Asigna un controlador específico a cada tipo de ventana interna.
     *
     * @param frm Ventana interna a la que se le asignará el controlador.
     */
    public void asignarControlador(JInternalFrame frm) {
        if (frm instanceof frmPedidoPendienteC) {
            ControladorPedidosPendientesC controladorPend = new ControladorPedidosPendientesC(frmPendiente, idUsuarioCliente);
            controladorPend.iniciar();
        } else if (frm instanceof frmPedidoCliente) {
            ControladorNuevoPedidoCliente controladorNuevoP = new ControladorNuevoPedidoCliente(frmPedido);
            controladorNuevoP.setIdCliente(this.idUsuarioCliente);
            controladorNuevoP.iniciar();
        }
    }
    
    /**
     * Recorre un contenedor y asigna el ActionListener a todos los botones.
     * 
     * @param contenedor
     */
    public void iniciarListener(Container contenedor) {
        for (Component objc : contenedor.getComponents()) {
            if (objc instanceof JButton) {
                ((JButton) objc).addActionListener(this);
            } else if (objc instanceof Container) {
                iniciarListener((Container) objc);
            }
        }
    }

    /**
     * Recorre todos los ítems del menú y les asigna el ActionListener.
     * 
     * @param menuBar
     */
    public void iniciarMenuItems(JMenuBar menuBar) {
        for (int i = 0; i < menuBar.getMenuCount(); i++) {
            JMenu menu = menuBar.getMenu(i);
            for (int j = 0; j < menu.getItemCount(); j++) {
                menu.getItem(j).addActionListener(this);
            }
        }
    }
}