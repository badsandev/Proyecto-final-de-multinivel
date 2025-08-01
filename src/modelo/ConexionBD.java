package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * La clase {@code ConexionBD} permite establecer y gestionar conexiones
 * con una base de datos MySQL. Proporciona métodos para conectarse,
 * obtener el estado de la conexión y realizar reconexiones.
 * 
 * Es utilizada en el sistema para centralizar la lógica de acceso
 * a la base de datos.
 * 
 * @author USUARIO
 */
public class ConexionBD {

    /**
     * Objeto que representa la conexión activa a la base de datos.
     */
    private Connection conexion;

    /**
     * Nombre de la base de datos a la cual se desea conectar.
     */
    private String bd;

    /**
     * Usuario de la base de datos.
     */
    private String usuario;

    /**
     * Contraseña asociada al usuario.
     */
    private String clave;

    /**
     * Mensaje que refleja el estado actual de la conexión.
     */
    private String mensaje;

    /**
     * Constructor que permite inicializar todos los atributos.
     * 
     * @param conexion Objeto {@code Connection} ya creado.
     * @param bd Nombre de la base de datos.
     * @param usuario Usuario de conexión.
     * @param clave Contraseña del usuario.
     * @param mensaje Mensaje de estado.
     */
    public ConexionBD(Connection conexion, String bd, String usuario, String clave, String mensaje) {
        this.conexion = conexion;
        this.bd = bd;
        this.usuario = usuario;
        this.clave = clave;
        this.mensaje = mensaje;
    }

    /**
     * Constructor por defecto. Inicializa la base de datos como "latiendademitia",
     * usuario "root", clave "123456", y sin conexión activa.
     */
    public ConexionBD() {
        this.conexion = null;
        this.bd = "latiendademitia";
        this.usuario = "root";
        this.clave = "123456";
        this.mensaje = "";
    }

    /**
     * Establece una conexión a la base de datos e imprime el estado en consola.
     */
    public void conectar1() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String ruta = "jdbc:mysql://127.0.0.1:3306/" + bd;
            System.out.println(ruta);
            conexion = DriverManager.getConnection(ruta, usuario, clave);
            if (conexion != null) {
                mensaje = "Conexión establecida con éxito...";
            } else {
                mensaje = "No se pudo establecer conexión...";
            }
        } catch (ClassNotFoundException ex) {
            mensaje = "Error: Driver JDBC no encontrado.";
        } catch (SQLException ex) {
            mensaje = "Error: No se puede conectar con MySQL.";
        }
    }

    /**
     * Establece y retorna una nueva conexión a la base de datos.
     * 
     * @return Objeto {@code Connection} o {@code null} si ocurre error.
     */
    public Connection conectar() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String ruta = "jdbc:mysql://127.0.0.1:3306/" + bd;
            return DriverManager.getConnection(ruta, usuario, clave);
        } catch (Exception e) {
            mensaje = "Error en la conexión: " + e.getMessage();
            return null;
        }
    }

    /**
     * Establece y retorna una nueva conexión, independiente de la conexión actual.
     * 
     * @return Nueva instancia de {@code Connection} o {@code null} si ocurre un error.
     */
    public Connection nuevaConexion() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String ruta = "jdbc:mysql://127.0.0.1:3306/" + bd;
            return DriverManager.getConnection(ruta, usuario, clave);
        } catch (Exception e) {
            mensaje = "Error al abrir nueva conexión: " + e.getMessage();
            return null;
        }
    }

    /**
     * Retorna la conexión actual. Si no existe, intenta conectarse.
     * 
     * @return Objeto {@code Connection}.
     */
    public Connection getConexion() {
        if (conexion == null) {
            conexion = conectar();
        }
        return conexion;
    }

    /**
     * Modifica la conexión actual con el objeto recibido.
     * 
     * @param conexion Objeto {@code Connection}.
     */
    public void setConexion(Connection conexion) {
        this.conexion = conexion;
    }

    /**
     * Retorna el nombre actual de la base de datos.
     * 
     * @return Nombre de la base de datos como {@code String}.
     */
    public String getBd() {
        return bd;
    }

    /**
     * Modifica el nombre de la base de datos con el valor recibido.
     * 
     * @param bd Nuevo nombre de la base de datos.
     */
    public void setBd(String bd) {
        this.bd = bd;
    }

    /**
     * Retorna el nombre del usuario configurado.
     * 
     * @return Usuario como {@code String}.
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Modifica el nombre del usuario con el valor recibido.
     * 
     * @param usuario Nuevo nombre de usuario.
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * Retorna la contraseña configurada.
     * 
     * @return Contraseña como {@code String}.
     */
    public String getClave() {
        return clave;
    }

    /**
     * Modifica la contraseña con el valor recibido.
     * 
     * @param clave Nueva contraseña.
     */
    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * Retorna el mensaje actual del estado de conexión.
     * 
     * @return Mensaje como {@code String}.
     */
    public String getMensaje() {
        return mensaje;
    }

    /**
     * Modifica el mensaje de estado con el valor recibido.
     * 
     * @param mensaje Nuevo mensaje de estado.
     */
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    /**
     * Representación en texto del objeto con todos sus atributos.
     * 
     * @return Cadena representando el objeto.
     */
    @Override
    public String toString() {
        return "Conexion{" + "conexion=" + conexion + ", bd=" + bd + ", "
                + "usuario=" + usuario + ", clave=" + clave + ", mensaje=" + mensaje + '}';
    }
}
