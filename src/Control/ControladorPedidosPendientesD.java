package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.PedidoDAO;
import vista.frmPedidosPendientesDmcl;

public class ControladorPedidosPendientesD implements ActionListener {
    private frmPedidosPendientesDmcl frmPedidosPD;
    private PedidoDAO objPedidoDAO;
    private int idDomiciliario;

    public ControladorPedidosPendientesD(frmPedidosPendientesDmcl frmPedidosPD, int idDomiciliario) {
        this.frmPedidosPD = frmPedidosPD;
        this.objPedidoDAO = new PedidoDAO();
        this.idDomiciliario = idDomiciliario;
    }

    public void iniciar() {
        frmPedidosPD.setTitle("Pedidos disponibles");
        frmPedidosPD.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        System.out.println(" Iniciando frmPedidosPendientesDmcl...");
        frmPedidosPD.getBtnAsignar().addActionListener(this);
        cargarPedidosDisponibles();
        frmPedidosPD.setVisible(true);
    }

    private void cargarPedidosDisponibles() {
        System.out.println("Cargando pedidos disponibles en tabla...");
        DefaultTableModel modelo = objPedidoDAO.listarPedidosDisponibles();

        int filas = modelo.getRowCount();
        System.out.println("Filas en modelo: " + filas);

        frmPedidosPD.getTblPedidoP().setModel(modelo);
        frmPedidosPD.repaint();
        frmPedidosPD.revalidate();
    }

    private boolean asignarPedidoYCrearVenta(String idFactura, int idDomiciliario) {
        boolean ventaCreada = objPedidoDAO.crearVentaParaPedido(idFactura, idDomiciliario);
        if (!ventaCreada) {
            return false; 
        }

        boolean asignado = objPedidoDAO.asignarPedidoADomiciliario(idFactura, idDomiciliario);

        if (asignado) {
            // Actualiza el estado de la factura a "en_camino"
            boolean estadoActualizado = objPedidoDAO.actualizarEstadoFactura(idFactura, "en_camino");
            if (!estadoActualizado) {
                System.out.println("No se pudo actualizar el estado de la factura a en_camino");
                return false;
            }
        }

        return asignado;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmPedidosPD.getBtnAsignar()) {
            int fila = frmPedidosPD.getTblPedidoP().getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(frmPedidosPD, "Seleccione un pedido para asignar.");
                return;
            }

            String idFactura = frmPedidosPD.getTblPedidoP().getValueAt(fila, 0).toString();

            boolean exito = asignarPedidoYCrearVenta(idFactura, idDomiciliario);

            if (exito) {
                JOptionPane.showMessageDialog(frmPedidosPD, " Pedido asignado correctamente.");
                cargarPedidosDisponibles();  // Refresca la tabla para quitar el pedido asignado
            } else {
                JOptionPane.showMessageDialog(frmPedidosPD, " Error al asignar el pedido.");
            }
        }
    }
}
