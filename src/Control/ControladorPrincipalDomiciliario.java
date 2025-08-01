package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import modelo.*;
import vista.*;

public class ControladorPrincipalDomiciliario implements ActionListener, Runnable {

    private final frmDomiciliario frmDomiciliario;
    private final int idDomiciliario;
    private final ControladorPedidosPendientesD controladorPendientes;
    private final ControladorPedidosAceptadosD controladorAceptados;

    private final Hora objH;
    private final Fecha objFecha;
    private final Thread hilo;

    public ControladorPrincipalDomiciliario(frmDomiciliario frmDomiciliario, int idDomiciliario) {
        this.frmDomiciliario = frmDomiciliario;
        this.idDomiciliario = idDomiciliario;
        this.objH = new Hora();
        this.objFecha = new Fecha();
        this.hilo = new Thread(this);

        // Ventana de pedidos pendientes
        frmPedidosPendientesDmcl frmPendientes = new frmPedidosPendientesDmcl();
        this.controladorPendientes = new ControladorPedidosPendientesD(frmPendientes, idDomiciliario);
        this.frmDomiciliario.getContenedor().add(frmPendientes);

        // Ventana de pedidos aceptados/en camino
        frmPedidosAceptados frmAceptados = new frmPedidosAceptados();
        this.controladorAceptados = new ControladorPedidosAceptadosD(frmAceptados, idDomiciliario);
        this.frmDomiciliario.getContenedor().add(frmAceptados);
    }

    public void iniciar() {
        frmDomiciliario.setTitle("Bienvenido domiciliario - ID: " + idDomiciliario);
        frmDomiciliario.setLocationRelativeTo(null);

        iniciarListeners(frmDomiciliario.getContenedor(), frmDomiciliario.getJMenuBar());

        hilo.start();
        frmDomiciliario.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == frmDomiciliario.getBtnPedidosPendientes()) {
            frmPedidosPendientesDmcl frmPendientes = new frmPedidosPendientesDmcl();
            ControladorPedidosPendientesD controlador = new ControladorPedidosPendientesD(frmPendientes, idDomiciliario);
            frmDomiciliario.getContenedor().add(frmPendientes);
            controlador.iniciar();
        } else if (e.getSource() == frmDomiciliario.getBtnPedidosAceptados()) {
            frmPedidosAceptados frmAceptados = new frmPedidosAceptados();
            ControladorPedidosAceptadosD controlador = new ControladorPedidosAceptadosD(frmAceptados, idDomiciliario);
            frmDomiciliario.getContenedor().add(frmAceptados);
            controlador.iniciar();
        } else if (frmDomiciliario.getBtnSalir().equals(e.getSource()) || 
                frmDomiciliario.getHbtnSalir().equals(e.getSource())){
            frmDomiciliario.dispose();
            ControladorLogin controlLogin = new ControladorLogin();
            controlLogin.iniciar();
        }
    }

    private void iniciarListeners(Container contenedor, JMenuBar menuBar) {
        for (Component comp : contenedor.getComponents()) {
            if (comp instanceof JButton) {
                ((JButton) comp).addActionListener(this);
            } else if (comp instanceof Container) {
                iniciarListeners((Container) comp, null);
            }
        }
        if (menuBar != null) {
            for (int i = 0; i < menuBar.getMenuCount(); i++) {
                JMenu menu = menuBar.getMenu(i);
                for (int j = 0; j < menu.getItemCount(); j++) {
                    JMenuItem item = menu.getItem(j);
                    if (item != null) {
                        item.addActionListener(this);
                    }
                }
            }
        }
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                SwingUtilities.invokeLater(() -> {
                    objH.incSS();
                    frmDomiciliario.getLblHora().setText(objH.toString());
                    frmDomiciliario.getLblFecha().setText(objFecha.toString());
                });
                Thread.sleep(1000);
            }
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
