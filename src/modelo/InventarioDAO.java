package modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class InventarioDAO {
    private Connection conexion;

    public InventarioDAO() {
        this.conexion = new ConexionBD().getConexion(); // ✅ Correcto
    }

    public boolean actualizarInventarioPorPedido(int idMenu, int cantidadPedida) {
        boolean exito = true;
        boolean menuDisponible = true;

        try {
            conexion.setAutoCommit(false);

            // 1. Obtener ingredientes necesarios para el menú
            String sqlIngredientes = "SELECT id_ingrediente, cantidad_necesaria FROM menu_ingredientes WHERE id_menu = ?";
            PreparedStatement psIngredientes = conexion.prepareStatement(sqlIngredientes);
            psIngredientes.setInt(1, idMenu);
            ResultSet rsIngredientes = psIngredientes.executeQuery();

            while (rsIngredientes.next()) {
                int idIngrediente = rsIngredientes.getInt("id_ingrediente");
                double cantidadNecesaria = rsIngredientes.getDouble("cantidad_necesaria");

                // 2. Obtener cantidad disponible en inventario
                String sqlInventario = "SELECT cantidad_disponible FROM inventario WHERE id_ingrediente = ?";
                PreparedStatement psInventario = conexion.prepareStatement(sqlInventario);
                psInventario.setInt(1, idIngrediente);
                ResultSet rsInventario = psInventario.executeQuery();

                if (rsInventario.next()) {
                    double cantidadDisponible = rsInventario.getDouble("cantidad_disponible");
                    double cantidadDescontar = cantidadNecesaria * cantidadPedida;

                    if (cantidadDisponible >= cantidadDescontar) {
                        // 3. Actualizar inventario restando la cantidad usada
                        String sqlActualizar = "UPDATE inventario SET cantidad_disponible = ? WHERE id_ingrediente = ?";
                        PreparedStatement psActualizar = conexion.prepareStatement(sqlActualizar);
                        psActualizar.setDouble(1, cantidadDisponible - cantidadDescontar);
                        psActualizar.setInt(2, idIngrediente);
                        psActualizar.executeUpdate();
                    } else {
                        menuDisponible = false;
                        exito = false;
                        System.out.println("No hay suficiente del ingrediente ID: " + idIngrediente);
                    }

                } else {
                    menuDisponible = false;
                    exito = false;
                    System.out.println("Ingrediente no encontrado: " + idIngrediente);
                }

                rsInventario.close();
                psInventario.close();
            }

            String sqlActualizarMenu = "UPDATE menu SET disponible = ? WHERE id_menu = ?";
            PreparedStatement psMenu = conexion.prepareStatement(sqlActualizarMenu);
            psMenu.setBoolean(1, menuDisponible);
            psMenu.setInt(2, idMenu);
            psMenu.executeUpdate();
            psMenu.close();

            if (exito) {
                conexion.commit();
            } else {
                conexion.rollback();
            }

            rsIngredientes.close();
            psIngredientes.close();
            conexion.setAutoCommit(true);
        } catch (SQLException e) {
            exito = false;
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
            e.printStackTrace();
        }

        return exito;
    }
    
    public boolean crearIngrediente(int id, String nombre, double cantidad) {
        String sql = "INSERT INTO inventario (id_ingrediente, nombre_ingrediente, cantidad_disponible) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setString(2, nombre);
            ps.setDouble(3, cantidad);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al crear ingrediente: " + e.getMessage());
            return false;
        }
    }
    
    public boolean actualizarNombreIngrediente(int id, String nuevoNombre) {
        String sql = "UPDATE inventario SET nombre_ingrediente = ? WHERE id_ingrediente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setString(1, nuevoNombre);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al cambiar nombre: " + e.getMessage());
            return false;
        }
    }
    
        /**
     * Actualiza la cantidad disponible de un ingrediente.
     *
     * @param id Ingrediente a actualizar.
     * @param nuevaCantidad Nueva cantidad disponible (debe ser mayor o igual a cero).
     * @return true si fue exitoso.
     */
    public boolean actualizarCantidadIngrediente(int id, double nuevaCantidad) {
        String sql = "UPDATE inventario SET cantidad_disponible = ? WHERE id_ingrediente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            if (nuevaCantidad < 0) {
                throw new IllegalArgumentException("La cantidad no puede ser negativa.");
            }

            ps.setDouble(1, nuevaCantidad);
            ps.setInt(2, id);
            int filasActualizadas = ps.executeUpdate();
            return filasActualizadas > 0;

        } catch (SQLException | IllegalArgumentException ex) {
            System.err.println("Error al actualizar cantidad: " + ex.getMessage());
            return false;
        }
    }
    
    public boolean eliminarIngrediente(int id) {
        String sql = "DELETE FROM inventario WHERE id_ingrediente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error al eliminar ingrediente: " + e.getMessage());
            return false;
        }
    }
    
    public void mostrarIngrediente(int id) {
        String sql = "SELECT * FROM inventario WHERE id_ingrediente = ?";
        try (PreparedStatement ps = conexion.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                System.out.println("Ingrediente: " + rs.getString("nombre_ingrediente"));
                System.out.println("Cantidad disponible: " + rs.getDouble("cantidad_disponible"));
            } else {
                System.out.println("Ingrediente no encontrado.");
            }
        } catch (SQLException e) {
            System.err.println("Error al buscar ingrediente: " + e.getMessage());
        }
    }
    

    public DefaultTableModel listarIngredientes() {
        String[] columnas = {"ID", "Nombre", "Cantidad Disponible"};
        DefaultTableModel modelo = new DefaultTableModel(null, columnas);

        String sql = "SELECT id_ingrediente, nombre_ingrediente, cantidad_disponible FROM inventario";

        try (PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Object[] fila = {
                    rs.getInt("id_ingrediente"),
                    rs.getString("nombre_ingrediente"),
                    rs.getDouble("cantidad_disponible")
                };
                modelo.addRow(fila);
            }

        } catch (SQLException e) {
            System.err.println("Error al listar ingredientes: " + e.getMessage());
        }

        return modelo;
    }
}
