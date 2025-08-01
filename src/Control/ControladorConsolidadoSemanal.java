package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Date;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.PedidoDAO;
import vista.frmConsolidadoSemanal;

public class ControladorConsolidadoSemanal implements ActionListener {
    private frmConsolidadoSemanal frmSemana;
    private PedidoDAO pedido;

    public ControladorConsolidadoSemanal(frmConsolidadoSemanal frmSemana) {
        this.frmSemana = frmSemana;
        this.pedido = new PedidoDAO();
    }

    public ControladorConsolidadoSemanal() {
        this.frmSemana = new frmConsolidadoSemanal();
        this.pedido = new PedidoDAO();
    }

    public void iniciarListener(Container contenedor) {
        for (Component control : contenedor.getComponents()) {
            if (control instanceof JButton) {
                ((JButton) control).addActionListener(this);
            } else if (control instanceof Container) {
                iniciarListener((Container) control);
            }
        }
    }

    public void iniciar() {
        frmSemana.setTitle("Consolidado Semanal");
        frmSemana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frmSemana.getjCalendar1().setDate(new Date());
        iniciarListener(frmSemana);
        frmSemana.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmSemana.getjButton1()) {
            generarConsolidadoCompleto();
        }
    }

    private void generarConsolidadoCompleto() {
        Date fechaSeleccionada = frmSemana.getjCalendar1().getDate();

        if (fechaSeleccionada == null) {
            JOptionPane.showMessageDialog(frmSemana,
                    "Por favor selecciona una fecha.",
                    "Fecha requerida",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (fechaSeleccionada.after(new Date())) {
            JOptionPane.showMessageDialog(frmSemana,
                    "No se puede generar consolidado para fechas futuras.",
                    "Fecha inválida",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        frmSemana.setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
        frmSemana.getjButton1().setEnabled(false);

        SwingWorker<Void, Void> worker = new SwingWorker<Void, Void>() {
            @Override
            protected Void doInBackground() throws Exception {
                try {
                    // Generar tabla
                    DefaultTableModel modelo = pedido.obtenerConsolidadoSemanal(fechaSeleccionada);
                    
                    // Actualizar tabla en EDT
                    SwingUtilities.invokeLater(() -> {
                        frmSemana.getTblGestionarVenta().setModel(modelo);
                    });

                    // Generar gráfico
                    JPanel grafico = pedido.generarGraficoIngresosPorMenu(fechaSeleccionada);
                    
                    // Actualizar gráfico en EDT
                    SwingUtilities.invokeLater(() -> {
                        JPanel contenedor = frmSemana.getGetjPanelGrafico();
                        contenedor.removeAll();
                        contenedor.setLayout(new BorderLayout());
                        contenedor.add(grafico, BorderLayout.CENTER);
                        contenedor.revalidate();
                        contenedor.repaint();
                        
                        // Forzar actualización del contenedor padre
                        Container parent = contenedor.getParent();
                        if (parent != null) {
                            parent.revalidate();
                            parent.repaint();
                        }
                    });

                    // Mostrar mensaje de éxito
                    SwingUtilities.invokeLater(() -> {
                        if (modelo.getRowCount() == 0) {
                            JOptionPane.showMessageDialog(frmSemana,
                                    "No se encontraron pedidos aceptados para la semana seleccionada.",
                                    "Sin datos",
                                    JOptionPane.INFORMATION_MESSAGE);
                        } else {
                            JOptionPane.showMessageDialog(frmSemana,
                                    "Consolidado generado exitosamente.\n" +
                                    "Registros encontrados: " + modelo.getRowCount(),
                                    "Éxito",
                                    JOptionPane.INFORMATION_MESSAGE);
                        }
                    });

                } catch (Exception ex) {
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(frmSemana,
                                "Error al generar el consolidado:\n" + ex.getMessage(),
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                        
                        // Limpiar panel del gráfico
                        JPanel contenedor = frmSemana.getGetjPanelGrafico();
                        contenedor.removeAll();
                        contenedor.revalidate();
                        contenedor.repaint();
                    });
                    ex.printStackTrace();
                } finally {
                    SwingUtilities.invokeLater(() -> {
                        frmSemana.setCursor(Cursor.getDefaultCursor());
                        frmSemana.getjButton1().setEnabled(true);
                    });
                }
                return null;
            }
        };
        
        worker.execute();
    }
}