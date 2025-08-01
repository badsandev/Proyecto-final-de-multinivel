package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.*;
import javax.swing.*;
import modelo.*;
import vista.*;

/**
 * La clase ControladorNuevoUsuario permite gestionar las acciones relacionadas con
 * el formulario de registro de nuevos usuarios (frmRegistroUsuario).
 * Este controlador escucha eventos de botones como "Registrar" y gestiona la visibilidad
 * de campos adicionales dependiendo del tipo de usuario seleccionado (Cliente o Domiciliario).
 *
 * @author [TuNombre]
 */
public class ControladorNuevoUsuario implements ActionListener {

    private frmRegistroUsuario frmNuevoU;
    private PersonaDAO daoPersona;

    public ControladorNuevoUsuario() {
        this.frmNuevoU = new frmRegistroUsuario();
        this.daoPersona = new PersonaDAO();
    }

    public void iniciar() {
        frmNuevoU.setTitle("Registro de Nuevo Usuario");
        frmNuevoU.setLocationRelativeTo(null);
        frmNuevoU.getBtnRegistrar().addActionListener(this);
        frmNuevoU.getPnlDomiciliario().setVisible(false);
        cambiarPanelRegistro();

        frmNuevoU.setLocationRelativeTo(null);
        frmNuevoU.getCmTipoUsuario().addActionListener(e -> cambiarPanelRegistro());
        frmNuevoU.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (frmNuevoU.getBtnRegistrar().equals(e.getSource())) {
            try {
                validarCampos(frmNuevoU); // Validación con Excepciones
                registrarNuevoUsuario();
                limpiarCampos(frmNuevoU);
            } catch (Excepciones ex) {
                JOptionPane.showMessageDialog(frmNuevoU, ex.toString(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public void registrarNuevoUsuario() throws Excepciones {
        String tipoUsuario = frmNuevoU.getCmTipoUsuario().getSelectedItem().toString();

        if (tipoUsuario.equalsIgnoreCase("Cliente")) {
            daoPersona.setObjP(new Cliente());
        } else if (tipoUsuario.equalsIgnoreCase("Domiciliario")) {
            daoPersona.setObjP(new Domiciliario());
        }

        try {
            daoPersona.getObjP().setNumeroId(Integer.parseInt(frmNuevoU.getTxtNumeroId().getText().trim()));
        } catch (NumberFormatException ex) {
            throw new Excepciones(103, "Número de ID");
        }

        daoPersona.getObjP().setNombre(frmNuevoU.getTxtNombre().getText().trim());
        daoPersona.getObjP().setApellido(frmNuevoU.getTxtApellido().getText().trim());
        daoPersona.getObjP().setCorreo(frmNuevoU.getTxtCorreo().getText().trim());
        daoPersona.getObjP().setTelefono(frmNuevoU.getTxtTelefono().getText().trim());
        daoPersona.getObjP().setDireccion(frmNuevoU.getTxtDireccion().getText().trim());

        if (daoPersona.getObjP() instanceof Domiciliario domiciliario) {
            domiciliario.setPlaca(frmNuevoU.getTxtPlaca().getText().trim());
            domiciliario.setTipoVehiculo(frmNuevoU.getCmTipoVehiculo().getSelectedItem().toString());
        }

        daoPersona.crearUsuario(daoPersona.getObjP(), frmNuevoU.getTxtContrasena().getText().trim());
    }

    public void limpiarCampos(Container contenedor) {
        for (Component c : contenedor.getComponents()) {
            if (c instanceof JTextField) {
                ((JTextField) c).setText("");
            } else if (c instanceof JComboBox) {
                ((JComboBox<?>) c).setSelectedIndex(0);
            } else if (c instanceof Container) {
                limpiarCampos((Container) c);
            }
        }
    }

    public void cambiarPanelRegistro() {
        String tipoUsuario = (String) frmNuevoU.getCmTipoUsuario().getSelectedItem();
        if ("Domiciliario".equalsIgnoreCase(tipoUsuario)) {
            frmNuevoU.getPnlDomiciliario().setVisible(true);
        } else if ("Cliente".equalsIgnoreCase(tipoUsuario)) {
            frmNuevoU.getPnlDomiciliario().setVisible(false);
        }
    }

    /**
     * Valida todos los campos del formulario antes de continuar.
     * Lanza Excepciones con códigos específicos si hay errores.
     */
    private void validarCampos(Container contenedor) throws Excepciones {
        for (Component componente : contenedor.getComponents()) {
            if (componente instanceof JTextField) {
                JTextField campo = (JTextField) componente;
                String nombreCampo = campo.getName() != null ? "'" + campo.getName() + "'" : "este";

                if (campo == frmNuevoU.getTxtNumeroId()) {
                    if (campo.getText().trim().isEmpty()) {
                        throw new Excepciones(101, nombreCampo);
                    }
                    try {
                        Integer.parseInt(campo.getText());
                    } catch (NumberFormatException ex) {
                        throw new Excepciones(103, nombreCampo);
                    }
                } else if (campo == frmNuevoU.getTxtTelefono()) {
                    if (!campo.getText().trim().matches("\\d+")) {
                        throw new Excepciones(103, nombreCampo);
                    }
                } else if (campo == frmNuevoU.getTxtNombre() || 
                           campo == frmNuevoU.getTxtApellido() ||
                           campo == frmNuevoU.getTxtCorreo()) {
                    if (campo.getText().trim().isEmpty()) {
                        throw new Excepciones(101, nombreCampo);
                    }
                    if (campo == frmNuevoU.getTxtNombre() || campo == frmNuevoU.getTxtApellido()) {
                        if (campo.getText().trim().matches(".*\\d.*")) {
                            throw new Excepciones(102, nombreCampo);
                        }
                    }
                } else {
                    if (campo.getText().trim().isEmpty()) {
                        throw new Excepciones(101, nombreCampo);
                    }
                }
            } else if (componente instanceof JComboBox) {
                JComboBox<?> combo = (JComboBox<?>) componente;
                if (combo.getSelectedIndex() == -1 || combo.getSelectedIndex() == 0) {
                    String nombreCombo = combo.getName() != null ? "'" + combo.getName() + "'" : "una opción";
                    throw new Excepciones(101, nombreCombo);
                }
            } else if (componente instanceof Container) {
                validarCampos((Container) componente);
            }
        }
    }
}