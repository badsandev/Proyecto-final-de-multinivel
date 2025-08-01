package modelo;

/**
 * La clase abstracta Persona representa una entidad genérica con atributos
 * comunes como número de identificación, nombre, apellido, correo,
 * teléfono y dirección.
 * 
 * Esta clase está diseñada para ser extendida por clases concretas como 
 * Cliente, Domiciliario, Administrador, entre otros, que deberán 
 * implementar el método {@code obtenerRol()}.
 * 
 * Es una clase base para la gestión de usuarios en el sistema.
 * 
 * @author Juann
 */
public abstract class Persona {

    /**
     * Número de identificación de la persona.
     */
    private int numeroId;

    /**
     * Nombre de la persona.
     */
    private String nombre;

    /**
     * Apellido de la persona.
     */
    private String apellido;

    /**
     * Correo electrónico de la persona.
     */
    private String correo;

    /**
     * Número de teléfono de la persona.
     */
    private String telefono;

    /**
     * Dirección de residencia o contacto de la persona.
     */
    private String direccion;

    /**
     * Constructor paramétrico que inicializa todos los atributos de la persona.
     * 
     * @param numeroId Número de identificación.
     * @param nombre Nombre de la persona.
     * @param apellido Apellido de la persona.
     * @param correo Correo electrónico.
     * @param telefono Número de teléfono.
     * @param direccion Dirección de residencia o contacto.
     */
    public Persona(int numeroId, String nombre, String apellido, String correo,
                   String telefono, String direccion) {
        this.numeroId = numeroId;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores vacíos o cero.
     */
    public Persona() {
        this.numeroId = 0;
        this.nombre = "";
        this.apellido = "";
        this.correo = "";
        this.telefono = "";
        this.direccion = "";
    }

    /**
     * Método abstracto que debe ser implementado por las subclases para
     * indicar el rol específico de la persona dentro del sistema.
     * 
     * @return String
     */
    public abstract String obtenerRol();

    /**
     * Retorna el número de identificación de la persona.
     * 
     * @return int
     */
    public int getNumeroId() {
        return numeroId;
    }

    /**
     * Modifica el número de identificación de la persona.
     * 
     * @param numeroId Nuevo número de identificación.
     */
    public void setNumeroId(int numeroId) {
        this.numeroId = numeroId;
    }

    /**
     * Retorna el nombre de la persona.
     * 
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre de la persona.
     * 
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna el apellido de la persona.
     * 
     * @return String
     */
    public String getApellido() {
        return apellido;
    }

    /**
     * Modifica el apellido de la persona.
     * 
     * @param apellido Nuevo apellido.
     */
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    /**
     * Retorna el correo electrónico de la persona.
     * 
     * @return String
     */
    public String getCorreo() {
        return correo;
    }

    /**
     * Modifica el correo electrónico de la persona.
     * 
     * @param correo Nuevo correo electrónico.
     */
    public void setCorreo(String correo) {
        this.correo = correo;
    }

    /**
     * Retorna el número de teléfono de la persona.
     * 
     * @return String
     */
    public String getTelefono() {
        return telefono;
    }

    /**
     * Modifica el número de teléfono de la persona.
     * 
     * @param telefono Nuevo número de teléfono.
     */
    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    /**
     * Retorna la dirección de la persona.
     * 
     * @return String
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Modifica la dirección de la persona.
     * 
     * @param direccion Nueva dirección.
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Retorna una representación en cadena del nombre completo y correo de la persona.
     * 
     * @return String
     */
    @Override
    public String toString() {
        return nombre + " " + apellido + " (" + correo + ")";
    }
}
