/**
 * Controlador para la gestión de aceptación/rechazo de pedidos.
 * Maneja las interacciones entre la vista frmAceptarPedidos y el modelo PedidoDAO.
 */
package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.PedidoDAO;
import vista.frmAceptarPedidos;

public class ControladorAceptarPedidosA implements ActionListener {
    private frmAceptarPedidos frmAceptarP;
    private PedidoDAO pedidoDAO;

    /**
     * Constructor principal que recibe la vista como parámetro.
     * @param frmAceptarP Vista de aceptación de pedidos
     */
    public ControladorAceptarPedidosA(frmAceptarPedidos frmAceptarP) {
        this.frmAceptarP = frmAceptarP;
        this.pedidoDAO = new PedidoDAO();
    }
    
    /**
     * Constructor alternativo que crea una nueva instancia de la vista.
     */
    public ControladorAceptarPedidosA() {
        this.frmAceptarP = new frmAceptarPedidos();
        this.pedidoDAO = new PedidoDAO();
    }
    
    /**
     * Inicializa el controlador configurando la vista y los listeners.
     */
    public void iniciar() {
        frmAceptarP.setTitle("Ventana para aceptar pedido");
        frmAceptarP.getBtnAceptarPedido().addActionListener(this);
        frmAceptarP.getBtnDescartar().addActionListener(this);
        
        pedidoDAO.cargarPedidosPendientesEnTabla(frmAceptarP.getTblPedidos());
        frmAceptarP.setVisible(true);
    }

    /**
     * Maneja los eventos de acción de los botones.
     * @param e Evento de acción
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmAceptarP.getBtnAceptarPedido().equals(e.getSource())) {
            aceptarPedidoSeleccionado();
        } else if (frmAceptarP.getBtnDescartar().equals(e.getSource())) {
            descartarPedidoSeleccionado();
        }
    }
    
    /**
     * Procesa la aceptación del pedido seleccionado.
     */
    public void aceptarPedidoSeleccionado() {
        int fila = frmAceptarP.getTblPedidos().getSelectedRow();
        if (fila >= 0) {
            String referencia = (String) frmAceptarP.getTblPedidos().getValueAt(fila, 0);
            if (pedidoDAO.aceptarPedido(referencia)) {
                JOptionPane.showMessageDialog(frmAceptarP, "Pedido aceptado");
                // Refrescar tabla
                pedidoDAO.cargarPedidosPendientesEnTabla(frmAceptarP.getTblPedidos());
            }
        } else {
            JOptionPane.showMessageDialog(frmAceptarP, "Seleccione un pedido");
        }
    }
    
    /**
     * Procesa el rechazo del pedido seleccionado.
     */
    public void descartarPedidoSeleccionado() {
        int fila = frmAceptarP.getTblPedidos().getSelectedRow();
        if (fila >= 0) {
            String referencia = (String) frmAceptarP.getTblPedidos().getValueAt(fila, 0);
            if (pedidoDAO.rechazarPedido(referencia)) {
                JOptionPane.showMessageDialog(frmAceptarP, "Pedido rechazado");
                // Refrescar tabla
                pedidoDAO.cargarPedidosPendientesEnTabla(frmAceptarP.getTblPedidos());
            }
        } else {
            JOptionPane.showMessageDialog(frmAceptarP, "Seleccione un pedido");
        }
    }
}