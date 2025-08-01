package modelo;

import com.toedter.calendar.JDateChooser;
import java.awt.Dimension;
import java.sql.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.WeekFields;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.util.Date;
import javax.swing.JPanel;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;


public class PedidoDAO {
    private ConexionBD conexionBD;

    public PedidoDAO(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }

    public PedidoDAO() {
        this.conexionBD = new ConexionBD();
    }

    public void cargarPedidoPendiente(FacturaVenta factura, String horaActual) {
        Connection conexion = conexionBD.getConexion();
        PreparedStatement insertarFactura = null;
        PreparedStatement insertarDetalle = null;
        

        try {

            conexion.setAutoCommit(false);
            String sqlFactura = "insert into factura (id_factura, id_cliente, "
                    + "hora, fecha, metodo_pago, estado) " +
                                "VALUES (?, ?, ?, ?, ?, 'pendiente')";
            insertarFactura = conexion.prepareStatement(sqlFactura);
            insertarFactura.setString(1, factura.getIdFactura());
            insertarFactura.setInt(2, factura.getObjCliente().getNumeroId());
            insertarFactura.setString(3, horaActual);
            insertarFactura.setString(4, factura.getFecha());
            insertarFactura.setString(5, factura.getMetodoPago());
            insertarFactura.executeUpdate();

            String comandoDetalle = "INSERT INTO detalle_factura (id_factura,"
                    + " id_menu, cantidad, precio_unitario) " +
                                "VALUES (?, ?, ?, ?)";
            insertarDetalle = conexion.prepareStatement(comandoDetalle);

            for (DetalleFactura detalle : factura.getDetalles()) {
                insertarDetalle.setString(1, factura.getIdFactura());
                insertarDetalle.setInt(2, detalle.getObjMenu().getId_menu());
                insertarDetalle.setInt(3, detalle.getCantidad());
                insertarDetalle.setDouble(4, detalle.getPrecioUnitario());
                insertarDetalle.addBatch();
            }

            insertarDetalle.executeBatch();

            conexion.commit();
            mensaje("Pedido pendiente cargado correctamente. ID Factura: " + 
                    factura.getIdFactura());

        } catch (SQLException ex) {
            try {
                if (conexion != null) conexion.rollback();
            } catch (SQLException e2) {
                mensaje("Error al hacer rollback: " + e2.getMessage());
            }
            mensaje("Error al cargar pedido pendiente: " + ex.getMessage());
        } finally {
            try {
                if (conexion != null) conexion.setAutoCommit(true);
                if (insertarFactura != null) insertarFactura.close();
                if (insertarDetalle != null) insertarDetalle.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                mensaje("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }

 
    public void cargarPedidosPendientesEnTabla(JTable tabla) {
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        modelo.setRowCount(0);
        Connection conexion = conexionBD.getConexion();

        String consultaSQL = 
            "SELECT f.id_factura AS Referencia, f.fecha AS Fecha, f.hora AS Hora, " +
            "CONCAT(p.nombre, ' ', p.apellido) AS Cliente, p.direccion AS Dirección, " +
            "m.nombre AS Platillo, df.cantidad AS Cantidad, " +
            "f.metodo_pago AS 'Medio de pago', " +
            "(df.precio_unitario * df.cantidad) AS 'Total a pagar' " +
            "FROM factura f " +
            "JOIN persona p ON f.id_cliente = p.numeroid " +
            "JOIN detalle_factura df ON f.id_factura = df.id_factura " +
            "JOIN menu m ON df.id_menu = m.id_menu " +
            "WHERE f.estado = 'pendiente'";

        try (
            Statement consulta = conexion.createStatement();
            ResultSet resultados = consulta.executeQuery(consultaSQL)) {

            while (resultados.next()) {
                modelo.addRow(new Object[]{
                    resultados.getString("Referencia"),
                    resultados.getString("Fecha"),
                    resultados.getString("Hora"),
                    resultados.getString("Cliente"),
                    resultados.getString("Dirección"),
                    resultados.getString("Platillo"),
                    resultados.getInt("Cantidad"),
                    resultados.getString("Medio de pago"),
                    resultados.getDouble("Total a pagar")
                });
            }

        } catch (SQLException ex) {
            mensaje("Error al cargar pedidos pendientes: " + ex.getMessage());
        }
    }

    
    public boolean aceptarPedido(String idFactura) {
        Connection conexion = conexionBD.getConexion();
        try (
                
             PreparedStatement ps = conexion.prepareStatement(
                     "update factura set estado = 'aceptado' where id_factura = ?")) {

            ps.setString(1, idFactura);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            mensaje("Error al aceptar pedido: " + ex.getMessage());
            return false;
        }
    }

    public boolean rechazarPedido(String idFactura) {
        Connection conexion = conexionBD.getConexion();
        try (
                
             PreparedStatement ps = conexion.prepareStatement(
                     "update factura set estado = 'rechazado' where id_factura = ?")) {

            ps.setString(1, idFactura);
            return ps.executeUpdate() > 0;

        } catch (SQLException ex) {
            mensaje("Error al rechazar pedido: " + ex.getMessage());
            return false;
        }
    }
    
    public DefaultTableModel obtenerPedidosPendientesCliente(int idCliente) {
        Connection conexion = conexionBD.getConexion();
        DefaultTableModel modelo = new DefaultTableModel();

        String sql = """
            SELECT 
                f.id_factura AS referencia,
                GROUP_CONCAT(m.tipo_menu SEPARATOR ', ') AS menu,
                GROUP_CONCAT(m.nombre SEPARATOR ', ') AS platillo,
                f.metodo_pago AS medio_pago,
                SUM(df.precio_unitario * df.cantidad) AS total
            FROM factura f
            JOIN detalle_factura df ON f.id_factura = df.id_factura
            JOIN menu m ON df.id_menu = m.id_menu
            WHERE f.estado = 'pendiente' AND f.id_cliente = ?
            GROUP BY f.id_factura, f.metodo_pago
            ORDER BY f.id_factura
        """;

        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, idCliente); // ← Aquí usas el ID del cliente
            ResultSet rs = stmt.executeQuery();

            modelo.addColumn("Referencia");
            modelo.addColumn("Menú");
            modelo.addColumn("Platillo");
            modelo.addColumn("Medio de Pago");
            modelo.addColumn("Total");

            while (rs.next()) {
                Object[] fila = new Object[5];
                fila[0] = rs.getString("referencia");
                fila[1] = rs.getString("menu");
                fila[2] = rs.getString("platillo");
                fila[3] = rs.getString("medio_pago");
                fila[4] = rs.getDouble("total");
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al consultar pedidos pendientes: " + e.getMessage());
        }

        return modelo;
    }
    
  
    public JPanel generarGraficoIngresosPorMenu(Date fechaSeleccionada) {
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        try (Connection conexion = conexionBD.nuevaConexion()) {  // ✅ conexión fresca y cerrada al final

            if (conexion == null) {
                mensaje("No se pudo abrir conexión para generar el gráfico.");
                return new JPanel(); // Devolvemos panel vacío
            }

            LocalDate fecha = fechaSeleccionada.toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate inicioSemana = fecha.with(WeekFields.of(Locale.getDefault()).dayOfWeek(), 1);
            LocalDate finSemana = inicioSemana.plusDays(6);

            String sql = """
            SELECT 
                m.nombre AS menu,
                SUM(df.cantidad * df.precio_unitario) AS ingresos
            FROM factura f
            JOIN detalle_factura df ON f.id_factura = df.id_factura
            JOIN menu m ON df.id_menu = m.id_menu
            WHERE f.fecha >= ? AND f.fecha <= ? AND f.estado = 'aceptado'
            GROUP BY m.nombre
            ORDER BY ingresos DESC
        """;

            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setDate(1, java.sql.Date.valueOf(inicioSemana));
                stmt.setDate(2, java.sql.Date.valueOf(finSemana));

                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String menu = rs.getString("menu");
                    double ingresos = rs.getDouble("ingresos");
                    dataset.addValue(ingresos, "Ingresos", menu);
                }

                if (dataset.getRowCount() == 0) {
                    mensaje("No se encontraron datos para la semana seleccionada.");
                }

            }

        } catch (SQLException e) {
            mensaje("Error al generar gráfico: " + e.getMessage());
            e.printStackTrace();
        }

        JFreeChart chart = ChartFactory.createBarChart(
                "Ingresos por Menú - Semana",
                "Menú",
                "Ingresos ($)",
                dataset,
                PlotOrientation.VERTICAL,
                false, true, false
        );

        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(670, 330));
        return chartPanel;
    }





    
    public DefaultTableModel obtenerConsolidadoSemanal(Date fechaSeleccionada) {
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("Referencia");
        modelo.addColumn("Fecha");
        modelo.addColumn("Cliente");
        modelo.addColumn("Menú");
        modelo.addColumn("Cantidad");
        modelo.addColumn("Ingresos");

        Connection conexion = conexionBD.getConexion();

        try {
            LocalDate fecha = fechaSeleccionada.toInstant()
                    .atZone(ZoneId.systemDefault()).toLocalDate();

            WeekFields weekFields = WeekFields.of(Locale.getDefault());
            LocalDate inicioSemana = fecha.with(weekFields.dayOfWeek(), 1);
            LocalDate finSemana = inicioSemana.plusDays(6);

            String sql = """
            SELECT 
                f.id_factura AS referencia,
                f.fecha,
                CONCAT(p.nombre, ' ', p.apellido) AS cliente,
                m.nombre AS menu,
                SUM(df.cantidad) AS cantidad,
                SUM(df.precio_unitario * df.cantidad) AS ingresos
            FROM factura f
            JOIN persona p ON f.id_cliente = p.numeroid
            JOIN detalle_factura df ON f.id_factura = df.id_factura
            JOIN menu m ON df.id_menu = m.id_menu
            WHERE f.estado = 'aceptado' AND f.fecha BETWEEN ? AND ?
            GROUP BY f.id_factura, f.fecha, cliente, menu
            ORDER BY f.fecha, f.id_factura
        """;

            try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
                stmt.setDate(1, java.sql.Date.valueOf(inicioSemana));
                stmt.setDate(2, java.sql.Date.valueOf(finSemana));

                ResultSet rs = stmt.executeQuery();

                while (rs.next()) {
                    Object[] fila = new Object[6];
                    fila[0] = rs.getString("referencia");
                    fila[1] = rs.getString("fecha");
                    fila[2] = rs.getString("cliente");
                    fila[3] = rs.getString("menu");
                    fila[4] = rs.getInt("cantidad");
                    fila[5] = rs.getDouble("ingresos");
                    modelo.addRow(fila);
                }
            }

        } catch (SQLException e) {
            mensaje("Error al obtener consolidado semanal: " + e.getMessage());
        } finally {
            try {
                if (conexion != null) {
                    conexion.close();
                }
            } catch (SQLException e) {
                mensaje("Error al cerrar conexión: " + e.getMessage());
            }
        }

        return modelo;
    }


    
       public DefaultTableModel listarPedidosEnCamino() {
        DefaultTableModel modelo = new DefaultTableModel();
        ConexionBD conexion = new ConexionBD();

        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();
            System.out.println("Conexión exitosa a la base de datos");

            String sql = """
            SELECT 
                v.id_venta,
                f.id_factura AS referencia,
                f.fecha,
                f.hora,
                CONCAT(p.nombre, ' ', p.apellido) AS nombre_cliente,
                p.direccion,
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
            WHERE v.estado = 'en_camino'
        """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            String[] columnas = {
                "ID Venta", "Referencia", "Fecha", "Hora", "Nombre Cliente",
                "Dirección", "Teléfono", "Menú", "Cantidad", "Medio de Pago", "Total a Pagar"
            };
            for (String col : columnas) {
                modelo.addColumn(col);
            }

            while (rs.next()) {
                Object[] fila = new Object[11];
                fila[0] = rs.getString("id_venta");
                fila[1] = rs.getString("referencia");
                fila[2] = rs.getDate("fecha");
                fila[3] = rs.getTime("hora");
                fila[4] = rs.getString("nombre_cliente");
                fila[5] = rs.getString("direccion");
                fila[6] = rs.getString("telefono");
                fila[7] = rs.getString("menu");
                fila[8] = rs.getInt("cantidad");
                fila[9] = rs.getString("metodo_pago");
                fila[10] = rs.getDouble("total_pagar");

                modelo.addRow(fila);
            }

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al listar pedidos en camino: " + e.getMessage());
        }

        return modelo;
    }

    public boolean marcarPedidoComoEntregado(String idVenta) {
        ConexionBD conexion = new ConexionBD();
        boolean actualizado = false;

        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();

            String sql = "UPDATE venta SET estado = 'entregado' WHERE id_venta = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, idVenta);

            int filas = stmt.executeUpdate();
            actualizado = filas > 0;

            stmt.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al marcar venta como entregada: " + e.getMessage());
        }

        return actualizado;
    }

    public boolean asignarPedidoADomiciliario(String idFactura, int idDomiciliario) {
        ConexionBD conexion = new ConexionBD();
        boolean exito = false;

        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();

            String sql = """
            UPDATE venta
            SET id_domiciliario = ?, estado = 'en_camino'
            WHERE id_factura = ?
        """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, idDomiciliario);
            stmt.setString(2, idFactura);

            int filas = stmt.executeUpdate();
            exito = filas > 0;

            stmt.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al asignar pedido: " + e.getMessage());
        }

        return exito;
    }

    private String generarIdVenta() {
        // Genera un número aleatorio de 6 cifras
        int aleatorio = (int) (Math.random() * 900000) + 100000; // entre 100000 y 999999
        return "V" + aleatorio;
    }

    public boolean crearVentaParaPedido(String idFactura, int idDomiciliario) {
        ConexionBD conexion = new ConexionBD();
        conexion.conectar();
        Connection conn = conexion.getConexion();
        boolean exito = false;

        try {

            String idVenta = generarIdVenta(); // o puedes usar UUID

            String sql = """
            INSERT INTO venta (id_venta, id_domiciliario, estado, id_factura)
            VALUES (?, ?, 'pendiente', ?)
        """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, idVenta);
            stmt.setInt(2, idDomiciliario);
            stmt.setString(3, idFactura);

            int filas = stmt.executeUpdate();
            exito = filas > 0;

            stmt.close();
            conn.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al crear venta: " + e.getMessage());
        }

        return exito;
    }
    
    
    
        public DefaultTableModel listarPedidosDisponibles() {
        DefaultTableModel modelo = new DefaultTableModel();
        ConexionBD conexion = new ConexionBD();

        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();
            System.out.println("🟢 Conexión exitosa a la base de datos");

            String sql = """
            SELECT 
                f.id_factura AS referencia, 
                f.fecha AS fecha, 
                f.hora AS hora, 
                CONCAT(p.nombre, ' ', p.apellido) AS nombre_cliente, 
                p.direccion AS direccion, 
                p.telefono AS telefono,
                m.nombre AS menu, 
                df.cantidad AS cantidad, 
                f.metodo_pago AS metodo_pago, 
                (df.cantidad * m.precio) AS total_pagar
            FROM factura f 
            JOIN persona p ON f.id_cliente = p.numeroid 
            JOIN detalle_factura df ON f.id_factura = df.id_factura
            JOIN menu m ON df.id_menu = m.id_menu 
            WHERE f.estado = 'pendiente'
        """;

            System.out.println("🔍 Ejecutando consulta SQL...");

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            String[] columnas = {
                "Referencia", "Fecha", "Hora", "Nombre Cliente", "Dirección",
                "Teléfono", "Menú", "Cantidad", "Medio de Pago", "Total a Pagar"
            };
            for (String col : columnas) {
                modelo.addColumn(col);
            }

            int contador = 0;
            while (rs.next()) {
                Object[] fila = new Object[10];
                fila[0] = rs.getString("referencia");
                fila[1] = rs.getDate("fecha");
                fila[2] = rs.getTime("hora");
                fila[3] = rs.getString("nombre_cliente");
                fila[4] = rs.getString("direccion");
                fila[5] = rs.getString("telefono");
                fila[6] = rs.getString("menu");
                fila[7] = rs.getInt("cantidad");
                fila[8] = rs.getString("metodo_pago");
                fila[9] = rs.getDouble("total_pagar");
                modelo.addRow(fila);

                System.out.println("✅ Pedido agregado: " + fila[0]);
                contador++;
            }

            System.out.println("Total pedidos cargados: " + contador);

            rs.close();
            stmt.close();
            conn.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "❌ Error al listar pedidos: " + e.getMessage());
        }

        return modelo;
    }
    
    
    public boolean actualizarEstadoFactura(String idFactura, String nuevoEstado) {
        ConexionBD conexion = new ConexionBD();
        try {
            conexion.conectar();
            Connection conn = conexion.getConexion();

            String sql = "UPDATE factura SET estado = ? WHERE id_factura = ?";
            try (PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setString(1, nuevoEstado);
                ps.setString(2, idFactura);

                int filas = ps.executeUpdate();
                return filas > 0;
            } finally {
                if (conn != null) {
                    conn.close();
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    


    
    
    public void mensaje(String msj) {
        JOptionPane.showMessageDialog(null, msj);
    }
}
