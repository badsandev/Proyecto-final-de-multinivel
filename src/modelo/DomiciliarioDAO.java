package modelo;

import java.sql.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class DomiciliarioDAO {
    private Domiciliario objDomi;
    private ConexionBD objBD;

    public DomiciliarioDAO() {
        this.objDomi = null;
        this.objBD = new ConexionBD();
    }

    public DefaultTableModel listarDomiciliarios() {
        DefaultTableModel modelo = new DefaultTableModel();
        ConexionBD conexion = new ConexionBD();
        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();

            // Consulta SQL con el orden correcto de columnas
            String sql = """
                SELECT p.numeroid, p.nombre, p.apellido, p.correo, p.telefono, p.direccion,
                       d.placa, d.tipo_vehiculo
                FROM persona p
                JOIN login l ON p.correo = l.correo
                JOIN datos_domiciliario d ON p.numeroid = d.numeroid
                WHERE l.rol = 'Domiciliario'
                ORDER BY p.numeroid
            """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            ResultSetMetaData meta = rs.getMetaData();

            // Agregar nombres de columnas más descriptivos
            String[] columnNames = {
                "ID", "Nombre", "Apellido", "Correo", "Teléfono", 
                "Dirección", "Placa", "Tipo Vehículo"
            };
            
            for (String columnName : columnNames) {
                modelo.addColumn(columnName);
            }

            while (rs.next()) {
                Object[] fila = new Object[8];
                fila[0] = rs.getInt("numeroid");
                fila[1] = rs.getString("nombre");
                fila[2] = rs.getString("apellido");
                fila[3] = rs.getString("correo");
                fila[4] = rs.getString("telefono");
                fila[5] = rs.getString("direccion");
                fila[6] = rs.getString("placa");
                fila[7] = rs.getString("tipo_vehiculo");
                modelo.addRow(fila);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                "Error al listar domiciliarios: " + e.getMessage());
        }

        return modelo;
    }

    public String actualizarDomiciliario() {
        String mensaje = "";
        ConexionBD conexion = new ConexionBD();
        conexion.conectar();
        Connection conn = conexion.getConexion();

        try {
            // Iniciar transacción
            conn.setAutoCommit(false);

            // Actualizar tabla persona
            String sqlPersona = """
                UPDATE persona
                SET nombre = ?, apellido = ?, telefono = ?, direccion = ?
                WHERE numeroid = ?
            """;

            PreparedStatement stmtPersona = conn.prepareStatement(sqlPersona);
            stmtPersona.setString(1, objDomi.getNombre());
            stmtPersona.setString(2, objDomi.getApellido());
            stmtPersona.setString(3, objDomi.getTelefono());
            stmtPersona.setString(4, objDomi.getDireccion());
            stmtPersona.setInt(5, objDomi.getNumeroId());
            stmtPersona.executeUpdate();
            stmtPersona.close();

            // Actualizar tabla datos_domiciliario
            String sqlDomi = """
                UPDATE datos_domiciliario
                SET placa = ?, tipo_vehiculo = ?
                WHERE numeroid = ?
            """;

            PreparedStatement stmtDomi = conn.prepareStatement(sqlDomi);
            stmtDomi.setString(1, objDomi.getPlaca());
            stmtDomi.setString(2, objDomi.getTipoVehiculo());
            stmtDomi.setInt(3, objDomi.getNumeroId());
            stmtDomi.executeUpdate();
            stmtDomi.close();

            // Confirmar transacción
            conn.commit();
            mensaje = "Domiciliario actualizado correctamente.";

        } catch (SQLException e) {
            // Revertir transacción en caso de error
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al hacer rollback: " + ex.getMessage());
            }
            mensaje = "Error al actualizar domiciliario: " + e.getMessage();
        } finally {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException ignored) {}
        }

        return mensaje;
    }

    public String eliminarDomiciliario() {
        String mensaje = "";
        ConexionBD conexion = new ConexionBD();
        conexion.conectar();
        Connection conn = conexion.getConexion();

        try {
            // Iniciar transacción
            conn.setAutoCommit(false);

            // 1. Eliminar de login
            String sqlLogin = "DELETE FROM login WHERE correo = ?";
            PreparedStatement stmtLogin = conn.prepareStatement(sqlLogin);
            stmtLogin.setString(1, objDomi.getCorreo());
            stmtLogin.executeUpdate();
            stmtLogin.close();

            // 2. Eliminar de datos_domiciliario
            String sqlDomi = "DELETE FROM datos_domiciliario WHERE numeroid = ?";
            PreparedStatement stmtDomi = conn.prepareStatement(sqlDomi);
            stmtDomi.setInt(1, objDomi.getNumeroId());
            stmtDomi.executeUpdate();
            stmtDomi.close();

            // 3. Eliminar de persona
            String sqlPersona = "DELETE FROM persona WHERE numeroid = ?";
            PreparedStatement stmtPersona = conn.prepareStatement(sqlPersona);
            stmtPersona.setInt(1, objDomi.getNumeroId());
            stmtPersona.executeUpdate();
            stmtPersona.close();

            // Confirmar transacción
            conn.commit();
            mensaje = "Domiciliario eliminado correctamente.";

        } catch (SQLException e) {
            // Revertir transacción en caso de error
            try {
                conn.rollback();
            } catch (SQLException ex) {
                System.out.println("Error al hacer rollback: " + ex.getMessage());
            }
            mensaje = "Error al eliminar domiciliario: " + e.getMessage();
        } finally {
            try {
                conn.setAutoCommit(true);
                conn.close();
            } catch (SQLException ignored) {}
        }

        return mensaje;
    }
    
    public Domiciliario obtenerDomiciliarioPorCorreo(String correo) {
        Domiciliario d = null;
        ConexionBD conexion = new ConexionBD();
        try {
            conexion.conectar();
            String sql = """
            SELECT p.numeroid, p.nombre, p.apellido, p.correo, p.telefono, p.direccion,
                   d.placa, d.tipo_vehiculo
            FROM persona p
            JOIN datos_domiciliario d ON p.numeroid = d.numeroid
            WHERE p.correo = ?
        """;
            PreparedStatement stmt = conexion.getConexion().prepareStatement(sql);
            stmt.setString(1, correo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                d = new Domiciliario();
                d.setNumeroId(rs.getInt("numeroid"));
                d.setNombre(rs.getString("nombre"));
                d.setApellido(rs.getString("apellido"));
                d.setCorreo(rs.getString("correo"));
                d.setTelefono(rs.getString("telefono"));
                d.setDireccion(rs.getString("direccion"));
                d.setPlaca(rs.getString("placa"));
                d.setTipoVehiculo(rs.getString("tipo_vehiculo"));
            }
            rs.close();
            stmt.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener domiciliario: " + ex.getMessage());
        }
        return d;
    }

    public Domiciliario obtenerDomiciliarioPorId(int numeroId) {
        Domiciliario d = null;
        ConexionBD conexion = new ConexionBD();
        try {
            conexion.conectar();
            String sql = """
            SELECT p.numeroid, p.nombre, p.apellido, p.correo, p.telefono, p.direccion,
                   dd.placa, dd.tipo_vehiculo
            FROM persona p
            JOIN datos_domiciliario dd ON p.numeroid = dd.numeroid
            WHERE p.numeroid = ?
        """;
            PreparedStatement stmt = conexion.getConexion().prepareStatement(sql);
            stmt.setInt(1, numeroId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                d = new Domiciliario();
                d.setNumeroId(rs.getInt("numeroid"));
                d.setNombre(rs.getString("nombre"));
                d.setApellido(rs.getString("apellido"));
                d.setCorreo(rs.getString("correo"));
                d.setTelefono(rs.getString("telefono"));
                d.setDireccion(rs.getString("direccion"));
                d.setPlaca(rs.getString("placa"));
                d.setTipoVehiculo(rs.getString("tipo_vehiculo"));
            }
            rs.close();
            stmt.close();
            conexion.getConexion().close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener domiciliario por ID: " + ex.getMessage());
        }
        return d;
    }
    
    
    public DefaultTableModel listarPedidosPendientesDetallados(int idDomiciliario) {
    DefaultTableModel modelo = new DefaultTableModel();
    ConexionBD conexion = new ConexionBD();

    try {
        conexion.conectar();
        Connection conn = conexion.conectar();

        String sql = """
            SELECT 
                f.id_factura AS referencia,
                f.fecha,
                f.hora,
                p.direccion,
                p.nombre AS nombre_cliente,
                p.telefono,
                m.nombre AS menu,
                df.cantidad,
                f.metodo_pago,
                (df.cantidad * m.precio) AS total_pagar
            FROM venta v
            JOIN factura f ON v.id_factura = f.id_factura
            JOIN persona p ON f.id_cliente = p.numeroid
            JOIN detalle_factura df ON f.id_factura = df.id_factura
            JOIN menu m ON df.id_menu = m.id_menu
            WHERE v.id_domiciliario = ? AND f.estado = 'pendiente'
            ORDER BY f.fecha DESC
        """;

        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, idDomiciliario);
        ResultSet rs = stmt.executeQuery();

        String[] columnas = {
            "Referencia", "Fecha", "Hora", "Dirección", "Nombre Cliente",
            "Teléfono", "Menú", "Cantidad", "Medio de Pago", "Total a Pagar"
        };
        for (String col : columnas) {
            modelo.addColumn(col);
        }

        while (rs.next()) {
            Object[] fila = new Object[10];
            fila[0] = rs.getString("referencia");
            fila[1] = rs.getDate("fecha");
            fila[2] = rs.getTime("hora");
            fila[3] = rs.getString("direccion");
            fila[4] = rs.getString("nombre_cliente");
            fila[5] = rs.getString("telefono");
            fila[6] = rs.getString("menu");
            fila[7] = rs.getInt("cantidad");
            fila[8] = rs.getString("metodo_pago");
            fila[9] = rs.getDouble("total_pagar");
            modelo.addRow(fila);
        }

        rs.close();
        stmt.close();
        conn.close();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Error al listar pedidos pendientes: " + e.getMessage());
    }

    return modelo;
}

    
    

    public Domiciliario getObjDomi() {
        return objDomi;
    }

    public void setObjDomi(Domiciliario objDomi) {
        this.objDomi = objDomi;
    }

    public ConexionBD getObjBD() {
        return objBD;
    }

    public void setObjBD(ConexionBD objBD) {
        this.objBD = objBD;
    }
}