package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 * Clase encargada de gestionar las operaciones relacionadas con la entidad Menu
 * en la base de datos, incluyendo inserción, consulta, actualización y eliminación.
 */
public class MenuDAO {
    private ConexionBD objBD;
    private Menu objMenu;

    /**
    * Constructor por defecto que inicializa la conexión con la base de datos.
    */
    public MenuDAO() {
        this.objBD = new ConexionBD();
    }

    /**
    * Lista todos los menús disponibles en la base de datos.
    * @return Modelo de tabla con los menús.
    */
    /**
 * Lista todos los menús disponibles en la base de datos.
 *
 * @return Modelo de tabla con los datos de los menús.
 */
        public DefaultTableModel listarMenu() {
            Connection conexion = objBD.getConexion();
            PreparedStatement consulta = null;
            ResultSet resultado = null;
            DefaultTableModel modelo = new DefaultTableModel();

            try {
                String comando = "SELECT id_menu, nombre, precio, tipo_menu FROM menu";
                consulta = conexion.prepareStatement(comando);
                resultado = consulta.executeQuery();

                ResultSetMetaData meta = resultado.getMetaData();
                int columnCount = meta.getColumnCount();

                // Establecer encabezados
                for (int i = 1; i <= columnCount; i++) {
                    modelo.addColumn(meta.getColumnName(i));
                }

                // Agregar filas
                while (resultado.next()) {
                    Object[] fila = new Object[columnCount];
                    for (int i = 0; i < columnCount; i++) {
                        fila[i] = resultado.getObject(i + 1); // Columnas empiezan en 1
                    }
                    modelo.addRow(fila);
                }

            } catch (SQLException e) {
                mensaje("Error al listar menú: " + e.getMessage());
            } finally {
                try {
                    if (resultado != null) resultado.close();
                    if (consulta != null) consulta.close();
                } catch (SQLException ex) {
                    mensaje("Error al cerrar recursos: " + ex.getMessage());
                }
            }

            return modelo;
        }

    /**
    * Inserta un nuevo menú en la base de datos.
    * @param menu Objeto Menu a insertar.
    * @return Mensaje indicando el resultado de la operación.
    */
    public String insertarMenu(Menu menu) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        String mensaje = "";

        try {
            String comando = "insert into menu (nombre, precio, tipo_menu) values (?, ?, ?)";
            consulta=  conexion.prepareStatement(comando);
            consulta.setString(1, menu.getNombre());
            consulta.setDouble(2, menu.getPrecio());
            consulta.setString(3, menu.getNombreTipoMenu());

            int filas = consulta.executeUpdate();
            mensaje = (filas > 0) ? "menú agregado correctamente." : "no se pudo agregar el menú.";

        } catch (SQLException e) {
            mensaje = "error al insertar menú: " + e.getMessage();
        }

        return mensaje;
    }

    /**
    * Actualiza un menú existente en la base de datos usando el objeto interno objMenu.
    * @return Mensaje indicando el resultado de la operación.
    */
    public String actualizarMenu() {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        String mensaje = "";

        try {
            String comando = "update menu set nombre = ?, precio = ?, tipo_menu = ? where id_menu = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, objMenu.getNombre());
            consulta.setDouble(2, objMenu.getPrecio());
            consulta.setString(3, objMenu.getNombreTipoMenu());
            consulta.setInt(4, objMenu.getId_menu());

            int filas = consulta.executeUpdate();
            mensaje = (filas > 0) ? "menú actualizado correctamente." : "no se pudo actualizar.";

        } catch (SQLException e) {
            mensaje = "error al actualizar menú: " + e.getMessage();
        }

        return mensaje;
    }

    /**
    * Elimina un menú de la base de datos usando el objeto interno objMenu.
    * @return Mensaje indicando el resultado de la operación.
    */
    public String eliminarMenu() {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        
        String mensaje = "";

        try {
            String comando = "delete from menu where id_menu = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setInt(1, objMenu.getId_menu());

            int filas = consulta.executeUpdate();
            mensaje = (filas > 0) ? "menú eliminado correctamente." : "no se pudo eliminar.";

        } catch (SQLException e) {
            mensaje = "error al eliminar menú: " + e.getMessage();
        }

        return mensaje;
    }

    /**
    * Obtiene una lista con todos los tipos de menú distintos registrados en la base de datos.
    * @return Lista de tipos de menú.
    */
    public List<String> obtenerTiposDeMenu() {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        List<String> tipos = new ArrayList<>();

        try {
            String comando = "select distinct tipo_menu from menu";
            consulta = conexion.prepareStatement(comando);
            ResultSet rs = consulta.executeQuery();

            while (rs.next()) {
                tipos.add(rs.getString("tipo_menu"));
            }

        } catch (SQLException ex) {
            mensaje("error al obtener los tipos de menú: " + ex.getMessage());
        }

        return tipos;
    }

    /**
    * Obtiene una lista de platillos que pertenecen a un tipo de menú específico.
    * @param tipo Tipo de menú a consultar.
    * @return Lista de nombres de platillos.
    */
    public List<String> obtenerPlatillosPorTipoMenu(String tipo) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        List<String> platillos = new ArrayList<>();

        try {
            String comando = "select nombre from menu where tipo_menu = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, tipo);
            ResultSet rs = consulta.executeQuery();

            while (rs.next()) {
                platillos.add(rs.getString("nombre"));
            }

        } catch (SQLException ex) {
            mensaje("error al obtener platillos: " + ex.getMessage());
        }

        return platillos;
    }

    /**
    * Busca un menú en la base de datos según su ID.
    * @param id ID del menú a consultar.
    * @return Objeto Menu encontrado o null si no existe.
    */
    public Menu obtenerMenuPorId(int id) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        Menu objM = null;

        try {
            String comando = "select * from menu where id_menu = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setInt(1, id);
            ResultSet rs = consulta.executeQuery();

            if (rs.next()) {
                objM = new Menu();
                objM.setId_menu(rs.getInt("id_menu"));
                objM.setNombre(rs.getString("nombre"));
                objM.setPrecio(rs.getDouble("precio"));
                objM.setNombreTipoMenu(rs.getString("tipo_menu"));
            }

        } catch (SQLException ex) {
            mensaje("error al obtener menú: " + ex.getMessage());
        }

        return objM;
    }

    /**
    * Obtiene el precio de un menú según su nombre.
    * @param nombre Nombre del menú.
    * @return Precio del menú o 0 si no se encuentra.
    */
    public double obtenerPrecioPorNombre(String nombre) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        double precio = 0;

        try {
            String comando = "select precio from menu where nombre = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, nombre);
            ResultSet rs = consulta.executeQuery();

            if (rs.next()) {
                precio = rs.getDouble("precio");
            }

        } catch (SQLException ex) {
            mensaje("error al obtener precio del menú: " + ex.getMessage());
        }

        return precio;
    }

    /**
    * Obtiene el ID de un menú según su nombre.
    * @param nombre Nombre del menú.
    * @return ID del menú o -1 si no se encuentra.
    */
    public int obtenerIdPorNombre(String nombre) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        int id = -1;

        try {
            String comando = "select id_menu from menu where nombre = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, nombre);
            ResultSet rs = consulta.executeQuery();

            if (rs.next()) {
                id = rs.getInt("id_menu");
            }

        } catch (SQLException ex) {
            mensaje("error al obtener id del menú: " + ex.getMessage());
        }

        return id;
    }

    /**
    * Muestra un mensaje en pantalla mediante un cuadro de diálogo.
    * @param msj Mensaje a mostrar.
    */
       public void mensaje(String msj) {
        JOptionPane.showMessageDialog(null, msj);
    }

       /**
        * Establece el objeto Menu usado para actualizar o eliminar.
        * @param objMenu Objeto Menu a configurar.
        */
    public void setObjMenu(Menu objMenu) {
        this.objMenu = objMenu;
    }

    /**
    * Obtiene el objeto Menu actualmente asignado.
    * @return Objeto Menu actual.
    */
    public Menu getObjMenu() {
        return objMenu;
    }
}
