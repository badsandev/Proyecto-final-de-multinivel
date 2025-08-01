package Control;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import modelo.Menu;
import modelo.MenuDAO;
import vista.frmGestionarMenu;
/**
 * La clase ControladorGestionarMenu permite gestionar las acciones relacionadas con
 * el formulario de gestión de menús (frmGestionarMenu).
 * Este controlador escucha eventos de botones como Registrar, Editar y Eliminar,
 * además de coordinar la interacción entre la interfaz gráfica y el modelo de datos.
 *
 * @author [Juan]
 */
public class ControladorGestionarMenu implements ActionListener {

    /**
     * El formulario frmGestionarMenu representa la interfaz gráfica donde se muestran
     * y gestionan los datos de los menús.
     */
    private frmGestionarMenu vistaMenu;

    /**
     * El objeto MenuDAO permite interactuar con la base de datos para operaciones
     * sobre los menús (insertar, actualizar, eliminar y listar).
     */
    private MenuDAO dao;

    /**
     * Constructor por defecto que crea nuevas instancias del formulario y del DAO.
     */
    public ControladorGestionarMenu() {
        this.vistaMenu = new frmGestionarMenu();
        this.dao = new MenuDAO();
    }

    /**
     * Constructor paramétrico que inicializa el controlador con una instancia existente
     * del formulario de gestión de menú.
     *
     * @param vistaMenu Instancia del formulario de gestión de menú.
     */
    public ControladorGestionarMenu(frmGestionarMenu vistaMenu) {
        this.vistaMenu = vistaMenu;
        this.dao = new MenuDAO(); 
    }

    /**
     * Inicializa la ventana del formulario de gestión de menú, configura su título,
     * visibilidad, botones, tabla y carga los datos desde la base de datos.
     */
    public void iniciar() {
        vistaMenu.setTitle("Gestión de Menús");
        vistaMenu.setDefaultCloseOperation(JInternalFrame.DISPOSE_ON_CLOSE);
        iniciarListener(vistaMenu);
        cargarTabla();
        vistaMenu.setVisible(true);
    }

    /**
     * Método recursivo que asigna un ActionListener a todos los JButton dentro de un contenedor.
     * También agrega un MouseListener a la tabla para seleccionar filas.
     *
     * @param contenedor El contenedor que contiene los componentes a los que se les agregará el listener.
     */
    private void iniciarListener(Container contenedor) {
        for (Component c : contenedor.getComponents()) {
            if (c instanceof JButton) {
                ((JButton) c).addActionListener(this);
            } else if (c instanceof Container) {
                iniciarListener((Container) c);
            }
        }

        // AGREGADO: Listener específico para la tabla
        vistaMenu.getTblGestionarMenu().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 1) { // Un click para seleccionar
                    cargarDatosEnFormulario();
                }
            }
        });
    }

    /**
     * Carga los datos de los menús desde la base de datos y actualiza la tabla.
     */
    private void cargarTabla() {
        try {
            DefaultTableModel modelo = dao.listarMenu();
            vistaMenu.getTblGestionarMenu().setModel(modelo);
            System.out.println("Tabla cargada con " + modelo.getRowCount() + " filas"); // Debug
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistaMenu, "Error al cargar la tabla: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Carga los datos de la fila seleccionada en la tabla hacia los campos del formulario.
     */
    private void cargarDatosEnFormulario() {
        int fila = vistaMenu.getTblGestionarMenu().getSelectedRow();
        if (fila == -1) {
            return; // No hay fila seleccionada
        }

        try {
            // Asumimos columnas: 0=id_menu, 1=nombre, 2=precio, 3=tipo_menu
            vistaMenu.getTxtID().setText(vistaMenu.getTblGestionarMenu().getValueAt(fila, 0).toString());
            vistaMenu.getTxtNombre().setText(vistaMenu.getTblGestionarMenu().getValueAt(fila, 1).toString());
            vistaMenu.getTxtPrecio().setText(vistaMenu.getTblGestionarMenu().getValueAt(fila, 2).toString());
            vistaMenu.getTxtCategoria().setText(vistaMenu.getTblGestionarMenu().getValueAt(fila, 3).toString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistaMenu, "Error al cargar datos: " + e.getMessage(),
                                          "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Limpia los campos del formulario de gestión de menú.
     */
    private void limpiarCampos() {
        vistaMenu.getTxtID().setText("");
        vistaMenu.getTxtNombre().setText("");
        vistaMenu.getTxtPrecio().setText("");
        vistaMenu.getTxtCategoria().setText("");
    }

    /**
     * Método que responde a los eventos generados por los botones del formulario.
     * Ejecuta las acciones correspondientes a:
     * - Registrar nuevo menú
     * - Editar menú existente
     * - Eliminar menú seleccionado
     *
     * @param e Objeto ActionEvent que representa el evento ocurrido.
     */
    @Override
    public void actionPerformed(ActionEvent e) {

        // Acción: Botón Registrar
        if (e.getSource().equals(vistaMenu.getBtnRegistrar())) {
            try {
                if (vistaMenu.getTxtNombre().getText().trim().isEmpty() ||
                    vistaMenu.getTxtPrecio().getText().trim().isEmpty() ||
                    vistaMenu.getTxtCategoria().getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(vistaMenu, "Todos los campos son obligatorios");
                    return;
                }

                Menu m = new Menu();
                m.setNombre(vistaMenu.getTxtNombre().getText().trim());
                m.setPrecio(Double.parseDouble(vistaMenu.getTxtPrecio().getText().trim()));
                m.setNombreTipoMenu(vistaMenu.getTxtCategoria().getText().trim());

                String msg = dao.insertarMenu(m);
                JOptionPane.showMessageDialog(vistaMenu, msg);
                cargarTabla();
                limpiarCampos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaMenu, "El precio debe ser un número válido",
                                              "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vistaMenu, "Error al registrar: " + ex.getMessage(),
                                              "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }

        // Acción: Botón Editar
        if (e.getSource().equals(vistaMenu.getBtnEditar())) {
            try {
                if (vistaMenu.getTxtID().getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(vistaMenu, "Selecciona un menú de la tabla para editar");
                    return;
                }

                Menu m = new Menu();
                m.setId_menu(Integer.parseInt(vistaMenu.getTxtID().getText().trim()));
                m.setNombre(vistaMenu.getTxtNombre().getText().trim());
                m.setPrecio(Double.parseDouble(vistaMenu.getTxtPrecio().getText().trim()));
                m.setNombreTipoMenu(vistaMenu.getTxtCategoria().getText().trim());

                dao.setObjMenu(m);
                String msg = dao.actualizarMenu();
                JOptionPane.showMessageDialog(vistaMenu, msg);
                cargarTabla();
                limpiarCampos();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaMenu, "El ID y precio deben ser números válidos",
                                              "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vistaMenu, "Error al editar: " + ex.getMessage(),
                                              "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }

        // Acción: Botón Borrar
        if (e.getSource().equals(vistaMenu.getBtnBorrarMenu())) {
            try {
                if (vistaMenu.getTxtID().getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(vistaMenu, "Selecciona un menú de la tabla para eliminar");
                    return;
                }

                int confirmacion = JOptionPane.showConfirmDialog(vistaMenu,
                        "¿Estás seguro de que quieres eliminar este menú?",
                        "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

                if (confirmacion == JOptionPane.YES_OPTION) {
                    Menu m = new Menu();
                    m.setId_menu(Integer.parseInt(vistaMenu.getTxtID().getText().trim()));
                    dao.setObjMenu(m);
                    String msg = dao.eliminarMenu();
                    JOptionPane.showMessageDialog(vistaMenu, msg);
                    cargarTabla();
                    limpiarCampos();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(vistaMenu, "El ID debe ser un número válido",
                                              "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(vistaMenu, "Error al eliminar: " + ex.getMessage(),
                                              "Error", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        }
    }
}