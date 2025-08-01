package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.PedidoDAO;
import vista.frmPedidosAceptados;

public class ControladorPedidosAceptadosD implements ActionListener {
    private frmPedidosAceptados frmPedidosPD;
    private PedidoDAO objPedidoDAO;
    private int idDomiciliario;

    public ControladorPedidosAceptadosD(frmPedidosAceptados frmPedidosPD, int idDomiciliario) {
        this.frmPedidosPD = frmPedidosPD;
        this.idDomiciliario = idDomiciliario;
        this.objPedidoDAO = new PedidoDAO();
    }

    public ControladorPedidosAceptadosD() {
        this.frmPedidosPD = new frmPedidosAceptados();
        this.idDomiciliario = 0;
        this.objPedidoDAO = new PedidoDAO();
    }

    public void iniciar() {
        frmPedidosPD.setTitle("Pedidos en camino");
        System.out.println(" Iniciando frmPedidosAceptados...");
        frmPedidosPD.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        cargarPedidosEnCamino();
        frmPedidosPD.getBtnEntregado().addActionListener(this);
        frmPedidosPD.setVisible(true);
    }

    private void cargarPedidosEnCamino() {
        System.out.println("Cargando pedidos en camino...");
        DefaultTableModel modelo = objPedidoDAO.listarPedidosEnCamino();
        frmPedidosPD.getTblPedidoP().setModel(modelo);
        frmPedidosPD.repaint();
        frmPedidosPD.revalidate();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmPedidosPD.getBtnEntregado()) {
            int fila = frmPedidosPD.getTblPedidoP().getSelectedRow();
            if (fila == -1) {
                JOptionPane.showMessageDialog(frmPedidosPD, "Seleccione un pedido para marcar como entregado.");
                return;
            }

            String idFactura = frmPedidosPD.getTblPedidoP().getValueAt(fila, 0).toString();

            boolean exito = objPedidoDAO.marcarPedidoComoEntregado(idFactura);

            if (exito) {
                JOptionPane.showMessageDialog(frmPedidosPD, " Pedido entregado correctamente.");
                cargarPedidosEnCamino();
            } else {
                JOptionPane.showMessageDialog(frmPedidosPD, "Error al marcar como entregado.");
            }
        }
    }
}
