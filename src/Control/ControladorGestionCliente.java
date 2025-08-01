package Control;

import java.awt.Component;
import java.awt.Container;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import modelo.Cliente;
import modelo.PersonaDAO;
import vista.frmGestionarCliente;


/**
 * La clase ControladorGestionCliente permite gestionar las acciones relacionadas con
 * el formulario de gestión de clientes (frmGestionarCliente).
 * Este controlador escucha eventos de botones como Editar, Guardar Cambios y Borrar,
 * además de coordinar la interacción entre la interfaz gráfica y el modelo de datos.
 *
 * @author [Juan]
 */
public class ControladorGestionCliente implements ActionListener {
    
    /**
     * El formulario frmGestionarCliente representa la interfaz gráfica donde se muestran
     * y gestionan los datos de los clientes.
     */
    private frmGestionarCliente frmCliente;

    /**
     * El objeto Cliente representa al cliente que se está manipulando (editar o eliminar).
     */
    private Cliente objC;

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente
     * del formulario y del cliente.
     *
     * @param frmCliente Instancia del formulario de gestión de cliente.
     * @param objC       Instancia del cliente a manipular.
     */
    public ControladorGestionCliente(frmGestionarCliente frmCliente, Cliente objC) {
        this.frmCliente = frmCliente;
        this.objC = objC;
    }

    /**
     * Constructor por defecto que crea nuevas instancias del formulario y del cliente.
     */
    public ControladorGestionCliente() {
        this.frmCliente = new frmGestionarCliente();
        this.objC = new Cliente();        
    }
    
    /**
     * Método recursivo que asigna un ActionListener a todos los JButton dentro de un contenedor.
     * También soporta menús desplegables (JMenu) y contenedores anidados.
     *
     * @param Contenedor El contenedor que contiene los componentes a los que se les agregará el listener.
     */
    public void iniciarListener(Container Contenedor) {
        for (Component control : Contenedor.getComponents()) {
            if (control instanceof JButton) {
                ((JButton) control).addActionListener(this);
            } else if (control instanceof JMenu) {
                for (int i = 0; i < ((JMenu) control).getItemCount(); i++) {
                    ((JMenu) control).getItem(i).addActionListener(this);
                }
            } else if (control instanceof Container) {
                iniciarListener((Container) control);
            }
        }
    }
        
    /**
     * Obtiene los datos del cliente seleccionado en la tabla y los asigna al objeto PersonaDAO.
     *
     * @param dao   Objeto PersonaDAO utilizado para interactuar con la base de datos.
     * @param tabla Tabla que muestra los clientes registrados.
     */
    public void obtenerClienteTabla(PersonaDAO dao, JTable tabla) {
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Por favor selecciona un cliente.");
            return;
        }

        Cliente cliente = new Cliente();
        cliente.setNumeroId(Integer.parseInt(tabla.getValueAt(fila, 0).toString()));  
        cliente.setNombre(tabla.getValueAt(fila, 1).toString());
        cliente.setApellido(tabla.getValueAt(fila, 2).toString());
        cliente.setCorreo(tabla.getValueAt(fila, 3).toString());
        cliente.setTelefono(tabla.getValueAt(fila, 4).toString());
        cliente.setDireccion(tabla.getValueAt(fila, 5).toString());

        dao.setObjP(cliente);  
    }
    
    /**
     * Inicializa la ventana del formulario de gestión de cliente, configura su título,
     * visibilidad, botones y carga la lista de clientes desde la base de datos.
     */
    public void iniciar() {
        frmCliente.setTitle("Cliente ");
        frmCliente.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        frmCliente.getPnlEditarCliente().setVisible(false);
        frmCliente.getBtnEditar().addActionListener(this);
        iniciarListener(frmCliente);
       
        frmCliente.setVisible(true);
        PersonaDAO daoPersona = new PersonaDAO();
        frmCliente.getJtableClientes().setModel(daoPersona.listarClientes());
    }
    
    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Eliminar cliente
     * - Cargar datos del cliente para edición
     * - Guardar cambios realizados en el cliente
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource().equals(frmCliente.getBtnBorrar())) {
            PersonaDAO per = new PersonaDAO();
            PersonaDAO personaDAO = new PersonaDAO();
            obtenerClienteTabla(personaDAO, frmCliente.getJtableClientes());  
            JOptionPane.showMessageDialog(null, personaDAO.eliminar());
            frmCliente.getJtableClientes().setModel(per.listarClientes());
        }

        if (e.getSource().equals(frmCliente.getBtnEditar())) {
            int fila = frmCliente.getJtableClientes().getSelectedRow();
            if (fila > -1) {
                frmCliente.getTxtID().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 0).toString());
                frmCliente.getTxtNombre().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 1).toString());
                frmCliente.getTxtApellido().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 2).toString());
                frmCliente.getTxtDireccion().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 3).toString());
                frmCliente.getTxtCorreo().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 4).toString());
                frmCliente.getTxtTelefono().setText(
                        frmCliente.getJtableClientes().getValueAt(fila, 5).toString());

                frmCliente.getPnlEditarCliente().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(frmCliente,
                        "¡Seleccione el cliente a editar!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        
        if (e.getSource().equals(frmCliente.getBtnGuardarCambio())) {
            int fila = frmCliente.getJtableClientes().getSelectedRow();
            if (fila > -1) {
                try {
                    // Leer del formulario
                    Cliente clienteEditado = new Cliente();
                    clienteEditado.setNumeroId(
                        Integer.parseInt( frmCliente.getTxtID().getText() ));
                    clienteEditado.setNombre(
                        frmCliente.getTxtNombre().getText());
                    clienteEditado.setApellido(
                        frmCliente.getTxtApellido().getText());
                    clienteEditado.setDireccion(
                        frmCliente.getTxtDireccion().getText());
                    clienteEditado.setCorreo(
                        frmCliente.getTxtCorreo().getText());
                    clienteEditado.setTelefono(
                        frmCliente.getTxtTelefono().getText());


                    PersonaDAO dao = new PersonaDAO();
                    dao.setObjP(clienteEditado);
                    String mensaje = dao.actualizar();


                    JOptionPane.showMessageDialog(frmCliente, mensaje, "Exito",
                                                  JOptionPane.INFORMATION_MESSAGE);

                    limpiarCampos(frmCliente);
                    frmCliente.getPnlEditarCliente().setVisible(false);
                     frmCliente.getJtableClientes().setModel(dao.listarClientes());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frmCliente,
                        "Error al guardar cambios: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
                    ex.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(frmCliente,
                    "Seleccione un cliente antes de guardar",
                    "Error", JOptionPane.ERROR_MESSAGE);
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
                ((JComboBox) c).setSelectedIndex(0);
            } else if (c instanceof Container) {
                limpiarCampos((Container) c);
            }
        }
    } 
}