package modelo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

/**
 * Clase PersonaDAO que maneja las operaciones de base de datos para personas (clientes y domiciliarios).
 * Proporciona métodos para autenticación, CRUD y consultas específicas.
 * 
 * @author Juan
 */
public class PersonaDAO {
    private Persona objP;
    private ConexionBD objBD;
    private Connection conexion;

    /**
     * Constructor que inicializa la conexión a la base de datos.
     */
    public PersonaDAO() {
        this.objP = null;
        this.objBD = new ConexionBD();
       this.conexion = objBD.getConexion();
        
    }

    /**
     * Valida las credenciales de un usuario en el sistema.
     * 
     * @param correo Correo electrónico del usuario
     * @param contrasena Contraseña del usuario
     * @return String con el rol del usuario si las credenciales son válidas, null en caso contrario
     */
    public String validarCredenciales(String correo, String contrasena) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        ResultSet resultado = null;

        try {
            String comando = "select rol from login where correo = ? and contrasena = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, correo);
            consulta.setString(2, contrasena);

            resultado = consulta.executeQuery();

            if (resultado.next()) {
                return resultado.getString("rol");
            }

        } catch (SQLException ex) {
            mensaje("¡verifique sus credenciales!");
        }

        return null;
    }

    
    /**
     * Verifica si un usuario con el ID especificado ya existe en el sistema.
     * 
     * @param id Número de identificación del usuario a validar
     * @return true si el usuario no existe, false si ya existe
     */
    public boolean validarUsuario(int id) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        ResultSet resultado = null;

        try {
            String comando = "select * from persona where numeroid = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setInt(1, id);

            resultado = consulta.executeQuery();

            if (resultado.next()) {
                return false;
            }
        } catch (SQLException ex) {
            mensaje("error al validar");
        }

        return true;
    }

     /**
     * Crea un nuevo usuario en el sistema.
     * 
     * @param persona Objeto Persona con los datos del usuario
     * @param contrasena Contraseña para la cuenta del usuario
     */
    public void crearUsuario(Persona persona, String contrasena) {
        Connection conexion = objBD.getConexion();
        PreparedStatement psPersona = null;
        PreparedStatement psLogin = null;

        if (!validarUsuario(persona.getNumeroId())) {
            mensaje("¡el usuario ya se encuentra registrado!");
            return;
        }

        try {
            String comando = "insert into persona (numeroid, nombre, apellido,"
                    + " correo, telefono, direccion) values (?, ?, ?, ?, ?, ?)";
            psPersona = conexion.prepareStatement(comando);
            psPersona.setInt(1, persona.getNumeroId());
            psPersona.setString(2, persona.getNombre());
            psPersona.setString(3, persona.getApellido());
            psPersona.setString(4, persona.getCorreo());
            psPersona.setString(5, persona.getTelefono());
            psPersona.setString(6, persona.getDireccion());

            int filasPersona = psPersona.executeUpdate();

            if (filasPersona > 0) {
                String sqlLogin = "insert into login (correo, contrasena, rol) values (?, ?, ?)";
                psLogin = conexion.prepareStatement(sqlLogin);
                psLogin.setString(1, persona.getCorreo());
                psLogin.setString(2, contrasena);
                psLogin.setString(3, persona.obtenerRol());

                int filasLogin = psLogin.executeUpdate();

                if (filasLogin > 0) {
                    mensaje("usuario registrado exitosamente.");
                } else {
                    mensaje("error al registrar en tabla login.");
                }
            } else {
                mensaje("error al registrar en tabla persona.");
            }

        } catch (SQLException ex) {
            mensaje("error al crear el usuario");
        }
    }

    /**
     * Obtiene un cliente por su número de identificación.
     * 
     * @param id Número de identificación del cliente
     * @return Objeto Persona con los datos del cliente, null si no se encuentra
     */
    public Persona obtenerClientePorId(int id) {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        ResultSet resultado = null;
        Persona objP = new Cliente();

        try {
            String comando = "select * from persona where numeroid = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setInt(1, id);
            resultado = consulta.executeQuery();

            if (resultado.next()) {
                objP.setNumeroId(resultado.getInt("numeroid"));
                objP.setNombre(resultado.getString("nombre"));
                objP.setApellido(resultado.getString("apellido"));
                objP.setCorreo(resultado.getString("correo"));
                objP.setTelefono(resultado.getString("telefono"));
                objP.setDireccion(resultado.getString("direccion"));
                return objP;
            }

        } catch (SQLException ex) {
            System.err.println("error al obtener cliente: " + ex.getMessage());
        }

        return null;
    }

    /**
     * Obtiene un cliente por su correo electrónico.
     * 
     * @param correo Correo electrónico del cliente
     * @return Objeto Cliente con los datos encontrados, null si no se encuentra
     */
    public Cliente obtenerClientePorCorreo(String correo) {
        Cliente cliente = null;

        String sql = "select p.* from persona p join login l on p.correo ="
                + " l.correo where l.correo = ? and l.rol = 'Cliente'";

        try (Connection conn = objBD.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, correo);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                cliente = new Cliente();
                cliente.setNumeroId(rs.getInt("numeroid"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellido(rs.getString("apellido"));
                cliente.setCorreo(rs.getString("correo"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setDireccion(rs.getString("direccion"));
            }

        } catch (SQLException e) {
            System.out.println("error obteniendo cliente: " + e.getMessage());
        }

        return cliente;
    }
    
    /**
     * Genera un modelo de tabla con la lista de todos los clientes.
     * 
     * @return DefaultTableModel con los datos de los clientes
     */
    public DefaultTableModel listarClientes() {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        ResultSet resultado = null;
        DefaultTableModel modelo = new DefaultTableModel();

        try {
            String comando = "select p.numeroid, p.nombre, p.apellido, p.correo,"
                    + " p.telefono, p.direccion from persona p join login l on "
                    + "p.correo = l.correo where l.rol = 'Cliente'";
            consulta = conexion.prepareStatement(comando);
            resultado = consulta.executeQuery();

            ResultSetMetaData meta = resultado.getMetaData();
            for (int i = 1; i <= meta.getColumnCount(); i++) {
                modelo.addColumn(meta.getColumnName(i));
            }

            while (resultado.next()) {
                Object[] fila = new Object[meta.getColumnCount()];
                for (int i = 0; i < meta.getColumnCount(); i++) {
                    fila[i] = resultado.getObject(i + 1);
                }
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            mensaje("error al listar clientes: " + e.getMessage());
        }

        return modelo;
    }
    /**
     * Obtiene una lista de nombres completos de clientes con su ID.
     * 
     * @return Lista de Strings con el formato "ID - Nombre Apellido"
     */
    public List<String> obtenerNombresClientes() {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT CONCAT(p.numeroid, ' - ', p.nombre, ' ', p.apellido) AS nombre_completo " +
                     "FROM persona p " +
                     "JOIN login l ON p.correo = l.correo " +
                     "WHERE l.rol = 'cliente'";

        try (Connection conexion = objBD.conectar();
             Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                lista.add(rs.getString("nombre_completo")); // Ejemplo: "1010 - Ana Martínez"
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al obtener nombres: " + e.getMessage());
        }

        return lista;
    }

    
    /**
     * Genera un modelo de tabla con la lista de todos los domiciliarios.
     * 
     * @return DefaultTableModel con los datos de los domiciliarios
     */
    public DefaultTableModel listarDomiciliarios() {
        Connection conexion = objBD.getConexion();
        PreparedStatement consulta = null;
        ResultSet resultado = null;
        DefaultTableModel modelo = new DefaultTableModel();

        try {
            String comando = """
                select p.numeroid, p.nombre, p.apellido, p.correo, p.telefono, p.direccion,
                       d.placa, d.tipo_vehiculo
                from persona p
                join login l on p.correo = l.correo
                join datos_domiciliario d on p.numeroid = d.numeroid
                where l.rol = 'Domiciliario'
                order by p.numeroid
            """;

            consulta = conexion.prepareStatement(comando);
            resultado = consulta.executeQuery();

            String[] columnas = {
                "ID", "Nombre", "Apellido", "Correo", "Teléfono", 
                "Dirección", "Placa", "Tipo Vehículo"
            };
            for (String col : columnas) {
                modelo.addColumn(col);
            }

            while (resultado.next()) {
                Object[] fila = new Object[8];
                fila[0] = resultado.getInt("numeroid");
                fila[1] = resultado.getString("nombre");
                fila[2] = resultado.getString("apellido");
                fila[3] = resultado.getString("correo");
                fila[4] = resultado.getString("telefono");
                fila[5] = resultado.getString("direccion");
                fila[6] = resultado.getString("placa");
                fila[7] = resultado.getString("tipo_vehiculo");
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            mensaje("error al listar domiciliarios: " + e.getMessage());
        }

        return modelo;
    }

    /**
     * Actualiza los datos de un domiciliario en la base de datos.
     * 
     * @return String con mensaje de éxito o error
     */
    public String actualizarDomiciliario() {
        Connection conexion = objBD.getConexion();
        String mensaje = "";

        try {
            conexion.setAutoCommit(false);

            String comandoPersona = "update persona set nombre = ?, apellido = ?, telefono = ?, direccion = ? where numeroid = ?";
            PreparedStatement stmtPersona = conexion.prepareStatement(comandoPersona);
            stmtPersona.setString(1, objP.getNombre());
            stmtPersona.setString(2, objP.getApellido());
            stmtPersona.setString(3, objP.getTelefono());
            stmtPersona.setString(4, objP.getDireccion());
            stmtPersona.setInt(5, objP.getNumeroId());
            stmtPersona.executeUpdate();
            stmtPersona.close();

            String comandoDomi = "update datos_domiciliario set placa = ?, tipo_vehiculo = ? where numeroid = ?";
            PreparedStatement stmtDomi = conexion.prepareStatement(comandoDomi);
            stmtDomi.setString(1, ((Domiciliario) objP).getPlaca());
            stmtDomi.setString(2, ((Domiciliario) objP).getTipoVehiculo());
            stmtDomi.setInt(3, objP.getNumeroId());
            stmtDomi.executeUpdate();
            stmtDomi.close();

            conexion.commit();
            mensaje = "domiciliario actualizado correctamente.";

        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.err.println("error al hacer rollback: " + ex.getMessage());
            }
            mensaje = "error al actualizar domiciliario: " + e.getMessage();
        } finally {
            try {
                conexion.setAutoCommit(true);
                conexion.close();
            } catch (SQLException ignored) {}
        }

        return mensaje;
    }

    /**
     * Elimina un domiciliario del sistema.
     * 
     * @return String con mensaje de éxito o error
     */
    public String eliminarDomiciliario() {
        Connection conexion = objBD.getConexion();
        String mensaje = "";

        try {
            conexion.setAutoCommit(false);

            String comandoLogin = "delete from login where correo = ?";
            PreparedStatement stmtLogin = conexion.prepareStatement(comandoLogin);
            stmtLogin.setString(1, objP.getCorreo());
            stmtLogin.executeUpdate();
            stmtLogin.close();

            String comandoDomi = "delete from datos_domiciliario where numeroid = ?";
            PreparedStatement stmtDomi = conexion.prepareStatement(comandoDomi);
            stmtDomi.setInt(1, objP.getNumeroId());
            stmtDomi.executeUpdate();
            stmtDomi.close();

            String comandoPersona = "delete from persona where numeroid = ?";
            PreparedStatement stmtPersona = conexion.prepareStatement(comandoPersona);
            stmtPersona.setInt(1, objP.getNumeroId());
            stmtPersona.executeUpdate();
            stmtPersona.close();

            conexion.commit();
            mensaje = "domiciliario eliminado correctamente.";

        } catch (SQLException e) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.out.println("error al hacer rollback: " + ex.getMessage());
            }
            mensaje = "error al eliminar domiciliario: " + e.getMessage();
        } finally {
            try {
                conexion.setAutoCommit(true);
                conexion.close();
            } catch (SQLException ignored) {}
        }

        return mensaje;
    }

    /**
     * Actualiza los datos de un cliente en la base de datos.
     * 
     * @return String con mensaje de éxito o error
     */
    public String actualizar() {
        Connection conexion = null;
        PreparedStatement consulta = null;
        String mensaje = "";

        try {
            conexion = objBD.conectar();
            String comando = "UPDATE persona SET nombre = ?, apellido = ?, telefono = ?, direccion = ? WHERE numeroid = ?";
            consulta = conexion.prepareStatement(comando);
            consulta.setString(1, objP.getNombre());
            consulta.setString(2, objP.getApellido());
            consulta.setString(3, objP.getTelefono());
            consulta.setString(4, objP.getDireccion());
            consulta.setInt(5, objP.getNumeroId());

            int filas = consulta.executeUpdate();
            if (filas > 0) {
                mensaje = "Cliente actualizado correctamente.";
            } else {
                mensaje = "No se encontró el cliente para actualizar.";
            }

        } catch (SQLException e) {
            mensaje = "Error al intentar actualizar: " + e.getMessage();
        } finally {
            try {
                if (consulta != null) consulta.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                mensaje += " (Error cerrando conexión)";
            }
        }

        return mensaje;
    }

    /**
     * Elimina un cliente del sistema.
     * 
     * @return String con mensaje de éxito o error
     */
    public String eliminar() {
        Connection conexion = null;
        String mensaje = "";

        try {
            conexion = objBD.conectar();
            conexion.setAutoCommit(false);

            String comandoLogin = "DELETE FROM login WHERE correo = ?";
            PreparedStatement stmtLogin = conexion.prepareStatement(comandoLogin);
            stmtLogin.setString(1, objP.getCorreo());
            int borradoLogin = stmtLogin.executeUpdate();
            stmtLogin.close();

            String comandoPersona = "DELETE FROM persona WHERE numeroid = ?";
            PreparedStatement stmtPersona = conexion.prepareStatement(comandoPersona);
            stmtPersona.setInt(1, objP.getNumeroId());
            int borradoPersona = stmtPersona.executeUpdate();
            stmtPersona.close();

            if (borradoLogin > 0 && borradoPersona > 0) {
                conexion.commit();
                mensaje = "Cliente eliminado exitosamente.";
            } else {
                conexion.rollback();
                mensaje = "No se pudo eliminar completamente el cliente.";
            }

        } catch (SQLException e) {
            try {
                if (conexion != null) conexion.rollback();
            } catch (SQLException ex2) {
                mensaje = "Error haciendo rollback: " + ex2.getMessage();
            }
            mensaje = "Error al eliminar cliente: " + e.getMessage();
        } finally {
            try {
                if (conexion != null) conexion.setAutoCommit(true);
                if (conexion != null) conexion.close();
            } catch (SQLException ignored) {}
        }

        return mensaje;
    }

    /**
     * Obtiene los datos de un domiciliario desde una tabla JTable.
     * 
     * @param daoPersona Instancia de PersonaDAO
     * @param tabla JTable con los datos de domiciliarios
     */
    public void obtenerDomiciliarioTabla(PersonaDAO daoPersona, JTable tabla) {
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

        daoPersona.setObjP(d);
    }

    /**
     * Obtiene el objeto Persona actual.
     * 
     * @return Objeto Persona
     */
    public Persona getObjP() {
        return objP;
    }

    /**
     * Establece el objeto Persona actual.
     * 
     * @param objP Objeto Persona a establecer
     */
    public void setObjP(Persona objP) {
        this.objP = objP;
    }

    /**
     * Obtiene el objeto de conexión a la base de datos.
     * 
     * @return Objeto ConexionBD
     */
    public ConexionBD getObjBD() {
        return objBD;
    }

    /**
     * Establece el objeto de conexión a la base de datos.
     * 
     * @param objBD Objeto ConexionBD a establecer
     */
    public void setObjBD(ConexionBD objBD) {
        this.objBD = objBD;
    }

    /**
     * Muestra un mensaje en un diálogo emergente.
     * 
     * @param msj Mensaje a mostrar
     */
    public void mensaje(String msj) {
        JOptionPane.showMessageDialog(null, msj);
    }
}
