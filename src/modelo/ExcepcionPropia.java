
package modelo;

/**
 * La clase ExcepcionPropia se utiliza para lanzar excepciones personalizadas
 * cuando no se cumplen ciertas condiciones en la interfaz gráfica.
 * En este caso, verifica que todos los campos JTextField estén llenos.
 *
 * @author [TuNombre]
 */
public class ExcepcionPropia extends Exception {

    /**
     * Constructor por defecto que crea una excepción sin mensaje específico.
     */
    public ExcepcionPropia() {
        super("Error: Algunos campos obligatorios están vacíos.");
    }

    /**
     * Constructor que permite definir un mensaje personalizado para la excepción.
     *
     * @param mensaje Mensaje descriptivo del error ocurrido.
     */
    public ExcepcionPropia(String mensaje) {
        super(mensaje);
    }
    
    
}