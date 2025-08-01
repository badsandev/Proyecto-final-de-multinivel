package Control;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import modelo.*;
import vista.*;

/**
 * La clase ControladorGestionDomiciliario permite gestionar las acciones relacionadas con
 * el formulario de gestión de domiciliarios (frmGestionarDomiciliario).
 * Este controlador escucha eventos de botones como Editar, Guardar Cambios y Borrar,
 * además de coordinar la interacción entre la interfaz gráfica y el modelo de datos.
 *
 * @author [Juan]
 */
public class ControladorGestionDomiciliario implements ActionListener {

    /**
     * El formulario frmGestionarDomiciliario representa la interfaz gráfica donde se muestran
     * y gestionan los datos de los domiciliarios.
     */
    private frmGestionarDomiciliario VistaDomi;

    /**
     * El objeto Domiciliario representa al domiciliario que se está manipulando (editar o eliminar).
     */
    private Domiciliario domi;

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente
     * del formulario y del domiciliario.
     *
     * @param VistaDomi Instancia del formulario de gestión de domiciliario.
     * @param domi      Instancia del domiciliario a manipular.
     */
    public ControladorGestionDomiciliario(frmGestionarDomiciliario VistaDomi, Domiciliario domi) {
        this.VistaDomi = VistaDomi;
        this.domi = domi;
    }

    /**
     * Constructor por defecto que crea nuevas instancias del formulario y del domiciliario.
     */
    public ControladorGestionDomiciliario() {
        this.VistaDomi = new frmGestionarDomiciliario();
        this.domi = new Domiciliario();
    }

    /**
     * Método recursivo que asigna un ActionListener a todos los JButton dentro de un contenedor.
     * También soporta contenedores anidados.
     *
     * @param contenedor El contenedor que contiene los componentes a los que se les agregará el listener.
     */
    public void iniciarListener(Container contenedor) {
        for (Component control : contenedor.getComponents()) {
            if (control instanceof JButton) {
                ((JButton) control).addActionListener(this);
            } else if (control instanceof Container) {
                iniciarListener((Container) control);
            }
        }
    }

    /**
     * Limpia todos los campos de texto y JComboBox dentro de un contenedor.
     *
     * @param contenedor El contenedor que contiene los campos a limpiar.
     */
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

    /**
     * Obtiene los datos del domiciliario seleccionado en la tabla y los asigna al objeto DomiciliarioDAO.
     *
     * @param dao   Objeto DomiciliarioDAO utilizado para interactuar con la base de datos.
     * @param tabla Tabla que muestra los domiciliarios registrados.
     */
    public void obtenerDomiciliarioTabla(DomiciliarioDAO dao, JTable tabla) {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Por favor selecciona un domiciliario.");
            return;
        }

        Domiciliario d = new Domiciliario();
        d.setNumeroId(Integer.parseInt(tabla.getValueAt(fila, 0).toString()));
        d.setNombre(tabla.getValueAt(fila, 1).toString());
        d.setApellido(tabla.getValueAt(fila, 2).toString());
        d.setCorreo(tabla.getValueAt(fila, 3).toString());
        d.setTelefono(tabla.getValueAt(fila, 4).toString());
        d.setDireccion(tabla.getValueAt(fila, 5).toString());
        d.setPlaca(tabla.getValueAt(fila, 6).toString());
        d.setTipoVehiculo(tabla.getValueAt(fila, 7).toString());

        dao.setObjDomi(d);
    }

    /**
     * Inicializa la ventana del formulario de gestión de domiciliario, configura su título,
     * visibilidad, botones y carga la lista de domiciliarios desde la base de datos.
     */
    public void iniciar() {
        VistaDomi.setTitle("Gestionar Domiciliarios");
        VistaDomi.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        VistaDomi.getPnlEditarDomiciliario().setVisible(false);

        iniciarListener(VistaDomi);

        DomiciliarioDAO dao = new DomiciliarioDAO();
        VistaDomi.getTblDomiciliario().setModel(dao.listarDomiciliarios());

        VistaDomi.setVisible(true);
    }

    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Eliminar domiciliario
     * - Cargar datos del domiciliario para edición
     * - Guardar cambios realizados en el domiciliario
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        // Acción: Botón Editar
        if (e.getSource().equals(VistaDomi.getBtnEditar())) {
            int fila = VistaDomi.getTblDomiciliario().getSelectedRow();
            if (fila > -1) {
                try {
                    JTable tabla = VistaDomi.getTblDomiciliario();

                    Object id = tabla.getValueAt(fila, 0);
                    Object nombre = tabla.getValueAt(fila, 1);
                    Object apellido = tabla.getValueAt(fila, 2);
                    Object correo = tabla.getValueAt(fila, 3);
                    Object telefono = tabla.getValueAt(fila, 4);
                    Object direccion = tabla.getValueAt(fila, 5);
                    Object placa = tabla.getValueAt(fila, 6);
                    Object tipoVehiculo = tabla.getValueAt(fila, 7);

                    VistaDomi.getTxtID().setText(id != null ? id.toString() : "");
                    VistaDomi.getTxtNombre().setText(nombre != null ? nombre.toString() : "");
                    VistaDomi.getTxtApellido().setText(apellido != null ? apellido.toString() : "");
                    VistaDomi.getTxtCorreo().setText(correo != null ? correo.toString() : "");
                    VistaDomi.getTxtTelefono().setText(telefono != null ? telefono.toString() : "");
                    VistaDomi.getTxtDireccion().setText(direccion != null ? direccion.toString() : "");
                    VistaDomi.getTxtPlaca().setText(placa != null ? placa.toString() : "");
                    VistaDomi.getTxtTipoVehiculo().setText(tipoVehiculo != null ? tipoVehiculo.toString() : "");

                    VistaDomi.getPnlEditarDomiciliario().setVisible(true);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VistaDomi, "Error al cargar domiciliario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(VistaDomi, "¡Seleccione un domiciliario a editar!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Acción: Botón Guardar Cambio
        if (e.getSource().equals(VistaDomi.getBtnGuardarCambio())) {
            int fila = VistaDomi.getTblDomiciliario().getSelectedRow();
            if (fila > -1) {
                try {
                    String idText = VistaDomi.getTxtID().getText().trim();
                    String nombreText = VistaDomi.getTxtNombre().getText().trim();
                    String apellidoText = VistaDomi.getTxtApellido().getText().trim();
                    String correoText = VistaDomi.getTxtCorreo().getText().trim();
                    String telefonoText = VistaDomi.getTxtTelefono().getText().trim();
                    String direccionText = VistaDomi.getTxtDireccion().getText().trim();
                    String placaText = VistaDomi.getTxtPlaca().getText().trim();
                    String tipoVehiculoText = VistaDomi.getTxtTipoVehiculo().getText().trim();

                    if (idText.isEmpty() || nombreText.isEmpty() || apellidoText.isEmpty()) {
                        JOptionPane.showMessageDialog(VistaDomi, "Los campos ID, Nombre y Apellido son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    Domiciliario d = new Domiciliario();
                    d.setNumeroId(Integer.parseInt(idText));
                    d.setNombre(nombreText);
                    d.setApellido(apellidoText);
                    d.setCorreo(correoText);
                    d.setTelefono(telefonoText);
                    d.setDireccion(direccionText);
                    d.setPlaca(placaText);
                    d.setTipoVehiculo(tipoVehiculoText);

                    DomiciliarioDAO dao = new DomiciliarioDAO();
                    dao.setObjDomi(d);
                    String mensaje = dao.actualizarDomiciliario();

                    JOptionPane.showMessageDialog(VistaDomi, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
                    VistaDomi.getTblDomiciliario().setModel(dao.listarDomiciliarios());

                    limpiarCampos(VistaDomi.getPnlEditarDomiciliario());
                    VistaDomi.getPnlEditarDomiciliario().setVisible(false);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(VistaDomi, "El ID debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VistaDomi, "Error al guardar cambios: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(VistaDomi, "Seleccione un domiciliario antes de guardar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Acción: Botón Borrar
        if (e.getSource().equals(VistaDomi.getBtnBorrar())) {
            int fila = VistaDomi.getTblDomiciliario().getSelectedRow();
            if (fila > -1) {
                int confirmar = JOptionPane.showConfirmDialog(VistaDomi,
                    "¿Está seguro de que desea eliminar este domiciliario?",
                    "Confirmar eliminación",
                    JOptionPane.YES_NO_OPTION);

                if (confirmar == JOptionPane.YES_OPTION) {
                    DomiciliarioDAO dao = new DomiciliarioDAO();
                    obtenerDomiciliarioTabla(dao, VistaDomi.getTblDomiciliario());
                    String mensaje = dao.eliminarDomiciliario();
                    JOptionPane.showMessageDialog(VistaDomi, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
                    VistaDomi.getTblDomiciliario().setModel(dao.listarDomiciliarios());
                }
            } else {
                JOptionPane.showMessageDialog(VistaDomi, "Seleccione un domiciliario para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}