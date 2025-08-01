// ControladorLogin.java
package Control;

import java.awt.event.*;
import javax.swing.*;
import modelo.*;
import vista.*;

public class ControladorLogin implements ActionListener {
    private frmLogin frmL;
    private PersonaDAO daoPersona;
    private frmCliente frmC;
    private frmAdministrador frmA;
    private ControladorNuevoUsuario controlNuevoU;

    public ControladorLogin() {
        this.frmL = new frmLogin();
        this.daoPersona = new PersonaDAO();
        this.frmA = new frmAdministrador();
        this.frmC = new frmCliente();
    }

    public void iniciar() {
        frmL.setTitle("¡Bienvenido!");
        frmL.setLocationRelativeTo(null);

        frmL.getBtnRegistroNuevo().addActionListener(this);
        frmL.getBtnIniciarSesion().addActionListener(this);

        frmL.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmL.getBtnIniciarSesion().equals(e.getSource())) {
            String correo = frmL.getTxtCorreo().getText().trim();
            String contrasena = new String(frmL.getContrasena().getPassword());

            String rol = daoPersona.validarCredenciales(correo, contrasena);

            if (rol != null) {
                switch (rol) {
                    case "Cliente":
                        Cliente cliente = daoPersona.obtenerClientePorCorreo(correo);
                        if (cliente != null) {
                            ControladorPrincipalCliente controladorPrincipalC =
                                new ControladorPrincipalCliente(frmC, cliente.getNumeroId());
                            controladorPrincipalC.iniciar();
                            frmL.dispose();
                        } else {
                            JOptionPane.showMessageDialog(frmL, "No se encontró información del cliente.");
                        }
                        break;

                    case "Domiciliario":
                        DomiciliarioDAO domiDAO = new DomiciliarioDAO();
                        Domiciliario domi = domiDAO.obtenerDomiciliarioPorCorreo(correo);
                        if (domi != null) {
                           
                            frmDomiciliario vistaDomi = new frmDomiciliario();
                           
                            ControladorPrincipalDomiciliario con =
                                new ControladorPrincipalDomiciliario(vistaDomi, domi.getNumeroId());
                            con.iniciar();
                            frmL.dispose();
                        } else {
                            JOptionPane.showMessageDialog(frmL, "No se encontró información del domiciliario.");
                        }
                        break;

                    case "Administrador":
                        ControladorPrincipalAdministrador controladorPrincipalA =
                            new ControladorPrincipalAdministrador(frmA);
                        controladorPrincipalA.iniciar();
                        frmL.dispose();
                        break;

                    default:
                        JOptionPane.showMessageDialog(frmL, "Rol desconocido.");
                        break;
                }
            } else {
                JOptionPane.showMessageDialog(frmL, "Credenciales inválidas.");
            }

        } else if (frmL.getBtnRegistroNuevo().equals(e.getSource())) {
            controlNuevoU = new ControladorNuevoUsuario();
            controlNuevoU.iniciar();
        }
    }
}
