package modelo;

/**
 * La clase Administrador representa a un usuario con rol de administrador
 * dentro del sistema. Hereda de la clase abstracta {@link Persona}.
 * 
 * Este tipo de usuario tiene permisos especiales como gestionar usuarios,
 * productos y generar reportes administrativos.
 * 
 * @author Juann
 */
public class Administrador extends Persona {

    /**
     * Constructor paramétrico que permite crear un administrador con los datos básicos
     * heredados de la clase {@code Persona}.
     * 
     * @param numeroId Número de identificación del administrador.
     * @param nombre Nombre del administrador.
     * @param apellido Apellido del administrador.
     * @param correo Correo electrónico del administrador.
     * @param telefono Número de teléfono del administrador.
     * @param direccion Dirección de residencia del administrador.
     */
    public Administrador(int numeroId, String nombre, String apellido, String correo,
                         String telefono, String direccion) {
        super(numeroId, nombre, apellido, correo, telefono, direccion);
    }

    /**
     * Constructor por defecto que inicializa los atributos del administrador
     * con valores predeterminados mediante el constructor de la clase base {@code Persona}.
     */
    public Administrador() {
        super();
    }

    /**
     * Retorna el rol específico de este tipo de persona, que es "administrador".
     * 
     * @return Una cadena de texto que representa el rol "administrador".
     */
    @Override
    public String obtenerRol() {
        return "administrador";
    }
}
