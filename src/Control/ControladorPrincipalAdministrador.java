
package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
import modelo.*;
import vista.*;

public class ControladorPrincipalAdministrador implements ActionListener, Runnable{
    private frmAdministrador frmAdmin;
    private frmAceptarPedidos frmAceptarP;
    private frmGestionarCliente frmGestionarC;
    private frmNuevaVenta frmNuevaVenta; 
    private frmGestionarDomiciliario frmGestionarD;
    
    private Hora objH;
    private Thread hilo;
    private Fecha objFecha;

    public ControladorPrincipalAdministrador(frmAdministrador frmAdmin) {
        this.frmAdmin = frmAdmin;
        this.objH = new Hora();
        this.frmNuevaVenta = new frmNuevaVenta();
        this.frmAceptarP = new frmAceptarPedidos();
        this.frmGestionarC = new frmGestionarCliente();
        this.frmGestionarD = new frmGestionarDomiciliario();
        this.objFecha = new Fecha();
        this.hilo = new Thread(this);
        
    }
    
    public ControladorPrincipalAdministrador() {
        this.frmAdmin = new frmAdministrador();
        this.objH = new Hora();
        this.objFecha = new Fecha();
        this.hilo = new Thread(this);
    }
    
    public void iniciar (){
        frmAdmin.setTitle("Bienvenido administrador");
        frmAdmin.setLocationRelativeTo(null);
        hilo.start();
        iniciarListeners(frmAdmin, frmAdmin.getMenuBarr());
        frmAdmin.getBtnPedidosPendientes().addActionListener(this);
        
        frmAdmin.setVisible(true);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmAdmin.getBtnNuevaVenta().equals(e.getSource())||
                frmAdmin.getHbtnNuevoP().equals(e.getSource())) {
            iniciarVentana(frmNuevaVenta);

        } else if (frmAdmin.getBtnPedidosPendientes().equals(e.getSource()) ||
                frmAdmin.getHbtnPedidosP().equals(e.getSource())) {
            iniciarVentana(frmAceptarP);
        } else if (frmAdmin.getBtnGestionarCliente().equals(e.getSource())||
                frmAdmin.getHbtnGestionarC().equals(e.getSource())) {
            iniciarVentana(frmGestionarC);
        } else if (frmAdmin.getBtnGestionarDomiciliario().equals(e.getSource())||
                frmAdmin.getHbtnGestionarD().equals(e.getSource())) {
            iniciarVentana(frmGestionarD);
            
        } else if (frmAdmin.getBtnGestionarVentas().equals(e.getSource())) {

        } else if (frmAdmin.getBtnGestionarInventario().equals(e.getSource())||
                frmAdmin.getHbtnGestionarInv().equals(e.getSource())) {

        } else if (frmAdmin.getHbtnHoraFecha().equals(e.getSource())) {
        } else if (frmAdmin.getBtnConsolidadoSemanal().equals(e.getSource())||
                frmAdmin.getHbtnConsolidadoS().equals(e.getSource())) {
            
            frmConsolidadoSemanal frmSemana = new frmConsolidadoSemanal();
            iniciarVentana(frmSemana);
            
            
            

        } else if (frmAdmin.getBtnSalir().equals(e.getSource())||
                frmAdmin.getHbtnSalir().equals(e.getSource())) {

                    frmAdmin.dispose();
                    ControladorLogin controlLogin = new ControladorLogin();
                    controlLogin.iniciar();
        }
    }
    
    public void asignarControlador(JInternalFrame frm) {
        if (frm instanceof frmAceptarPedidos) {
            ControladorAceptarPedidosA controlRg = new ControladorAceptarPedidosA(
                frmAceptarP);
            controlRg.iniciar();
        } else if (frm instanceof frmPedidosAceptados) {
            
        } else if (frm instanceof frmGestionarCliente) {
            ControladorGestionCliente controlRg = new ControladorGestionCliente
        (frmGestionarC, new Cliente());
            controlRg.iniciar();
        
        } else if (frm instanceof frmGestionarDomiciliario) {
            ControladorGestionDomiciliario controlRg = new ControladorGestionDomiciliario
        (frmGestionarD, new Domiciliario());
            controlRg.iniciar();
        
        } else if (frm instanceof frmNuevaVenta) {
            ControladorNuevaFactura controlRg = new ControladorNuevaFactura(frmNuevaVenta);
            controlRg.iniciar();
        
        } else if (frm instanceof frmPedidosAceptados) {
        
        } else if (frm instanceof frmPedidosAceptados) {
        
        } else if (frm instanceof frmPedidosAceptados) {
        
        } else if (frm instanceof frmPedidosAceptados) {
        
        }
        else if (frm instanceof frmConsolidadoSemanal) {
            ControladorConsolidadoSemanal control = new ControladorConsolidadoSemanal((frmConsolidadoSemanal) frm);
            control.iniciar();
        }

    } 
    
    public void iniciarVentana(JInternalFrame frm) {
        if (frm.isVisible()) {
            frm.toFront();
            frm.getFocusOwner();
            try {
                frm.setSelected(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(frm, "Error: no se puede activar la ventana");
            }
        } else {
            if (!frmAdmin.getContenedor().isAncestorOf(frm)) {
                frmAdmin.getContenedor().add(frm);
                frm.setVisible(true);
                asignarControlador(frm);
            } else {
                frmAdmin.getContenedor().setSelectedFrame(frm);
                asignarControlador(frm);
            }
        }
    }
    
    public void iniciarListeners(Container contenedor, JMenuBar menuBar) {
        for (Component objc : contenedor.getComponents()) {
            if (objc instanceof JButton) {
                ((JButton) objc).addActionListener(this);
            } else if (objc instanceof Container) {
                iniciarListeners((Container) objc, null);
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
        while (!Thread.currentThread().isInterrupted()) {
            SwingUtilities.invokeLater(() -> {
                objH.incSS();
                frmAdmin.getLblHora().setText(objH.toString());
                frmAdmin.getLblFecha().setText(objFecha.toString());
            });

            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
