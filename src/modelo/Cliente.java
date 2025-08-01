package modelo;

/**
 * La clase Cliente representa a un cliente del sistema.
 * Hereda de la clase abstracta Persona y sobrescribe el método
 * {@code obtenerRol} para indicar su rol específico.
 * 
 * Autor: Juann
 */
public class Cliente extends Persona {

    /**
     * Constructor paramétrico que permite crear un cliente con los siguientes datos:
     * 
     * @param numeroId Número de identificación del cliente.
     * @param nombre Nombre del cliente.
     * @param apellido Apellido del cliente.
     * @param correo Correo electrónico del cliente.
     * @param telefono Número de teléfono del cliente.
     * @param direccion Dirección de residencia del cliente.
     */
    public Cliente(int numeroId, String nombre, String apellido, String correo, 
                   String telefono, String direccion) {
        super(numeroId, nombre, apellido, correo, telefono, direccion);
    }

    /**
     * Constructor por defecto. Inicializa un cliente con valores vacíos o por defecto
     * utilizando el constructor de la clase Persona.
     */
    public Cliente() {
        super();
    }

    /**
     * Retorna el rol del objeto, que en este caso es "Cliente".
     * 
     * @return String con el rol "Cliente".
     */
    @Override
    public String obtenerRol() {
        return "Cliente";
    }
}
