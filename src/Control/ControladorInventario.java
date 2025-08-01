package Control;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.InventarioDAO;
import vista.frmActualizarInventario;

public class ControladorInventario implements ActionListener {
    
    private frmActualizarInventario frmActualizarI;
    private InventarioDAO daoInventario;

    public ControladorInventario(frmActualizarInventario frmActualizarI) {
        this.frmActualizarI = frmActualizarI;
        this.daoInventario = new InventarioDAO();
        iniciar();
    }

    public void iniciar() {
        frmActualizarI.setTitle("Actualice el inventario de ingredientes");
        frmActualizarI.getBtnEditar().addActionListener(this);
        frmActualizarI.getBtnGuardarCambio().addActionListener(this);
        frmActualizarI.getPnlEditar().setVisible(false);

        // Cargar datos al iniciar
        iniciarTabla();

        // Listener para cuando se seleccione una fila en la tabla
        frmActualizarI.getTblInventario().getSelectionModel().addListSelectionListener(e -> cargarDatosSeleccionados());

        frmActualizarI.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource().equals(frmActualizarI.getBtnEditar())) {
            int filaSeleccionada = frmActualizarI.getTblInventario().getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(frmActualizarI, "Por favor seleccione un ingrediente.");
                return;
            }
            frmActualizarI.getPnlEditar().setVisible(true);

        } else if (e.getSource().equals(frmActualizarI.getBtnGuardarCambio())) {
            int filaSeleccionada = frmActualizarI.getTblInventario().getSelectedRow();
            if (filaSeleccionada == -1) {
                JOptionPane.showMessageDialog(frmActualizarI, "Por favor seleccione un ingrediente.");
                return;
            }

            try {
                int idIngrediente = Integer.parseInt(
                    frmActualizarI.getTblInventario().getValueAt(filaSeleccionada, 0).toString()
                );
                double nuevaCantidad = Double.parseDouble(
                    frmActualizarI.getTxtCantidad().getText().trim()
                );

                if (nuevaCantidad < 0) {
                    JOptionPane.showMessageDialog(frmActualizarI, "La cantidad no puede ser negativa.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                boolean resultado = daoInventario.actualizarCantidadIngrediente(idIngrediente, nuevaCantidad);
                if (resultado) {
                    JOptionPane.showMessageDialog(frmActualizarI, "Cantidad actualizada correctamente.");
                    iniciarTabla(); 
                    limpiarCamposEdicion();
                    frmActualizarI.getPnlEditar().setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(frmActualizarI, "No se pudo actualizar la cantidad.", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frmActualizarI, "Ingrese una cantidad válida.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * Carga los ingredientes desde la base de datos hacia la tabla del formulario.
     */
    public void iniciarTabla() {
        DefaultTableModel modelo = daoInventario.listarIngredientes();
        frmActualizarI.getTblInventario().setModel(modelo);
    }

    /**
     * Carga los datos del ingrediente seleccionado en los campos correspondientes:
     * ID, Nombre y Cantidad.
     */
    private void cargarDatosSeleccionados() {
        int filaSeleccionada = frmActualizarI.getTblInventario().getSelectedRow();
        if (filaSeleccionada >= 0) {
            String idStr = frmActualizarI.getTblInventario().getValueAt(filaSeleccionada, 0).toString();
            String nombre = frmActualizarI.getTblInventario().getValueAt(filaSeleccionada, 1).toString();
            String cantidadStr = frmActualizarI.getTblInventario().getValueAt(filaSeleccionada, 2).toString();

            frmActualizarI.getTxtID().setText(idStr);
            frmActualizarI.getTxtNombre().setText(nombre);
            frmActualizarI.getTxtCantidad().setText(cantidadStr);
        }
    }

    /**
     * Limpia los campos del panel de edición.
     */
    private void limpiarCamposEdicion() {
        frmActualizarI.getTxtID().setText("");
        frmActualizarI.getTxtNombre().setText("");
        frmActualizarI.getTxtCantidad().setText("");
    }
}