/**
 * La clase Excepciones representa un tipo de excepción personalizada utilizada en la aplicación
 * para gestionar errores de entrada, validaciones, base de datos y estados no permitidos.
 * Cada excepción tiene un código identificador y un mensaje descriptivo que ayuda a identificar
 * el origen del problema.
 *
 * @author [TuNombre]
 */
package modelo;

public class Excepciones extends Exception {
    
    /**
     * Código numérico que identifica el tipo de error o excepción.
     */
    private int codigo;
    
    /**
     * Mensaje descriptivo asociado al código de error.
     */
    private String mensaje;

    /**
     * Constructor que recibe un código de error y un dato adicional opcional.
     * Dependiendo del código, se asigna un mensaje predefinido más un dato extra opcional.
     *
     * @param codigo   Código identificador del tipo de error.
     * @param datoExtra Información adicional para personalizar el mensaje (puede ser null).
     */
    public Excepciones(int codigo, String datoExtra) {
        this.codigo = codigo;

        switch (codigo) {
            case 100:
                mensaje = "Error de formato de entrada. Dato inválido: ";
                break;
            case 101:
                mensaje = "Dato obligatorio no ingresado: ";
                break;
            case 102:
                mensaje = "No se permiten valores numéricos en este campo: ";
                break;
            case 103:
                mensaje = "No se permiten letras en este campo: ";
                break;
            case 200:
                mensaje = "No hay datos para mostrar: ";
                break;
            case 300:
                mensaje = "Error en la conexión con la base de datos.";
                break;
            case 400:
                mensaje = "Operación no permitida para el estado actual.";
                break;
            default:
                mensaje = "Error desconocido.";
                break;
        }

        this.mensaje = mensaje + (datoExtra != null ? datoExtra : "");
    }

    /**
     * Constructor simplificado que solo recibe un código de error sin información adicional.
     *
     * @param codigo Código identificador del tipo de error.
     */
    public Excepciones(int codigo) {
        this(codigo, "");
    }

    /**
     * Devuelve una representación en cadena del objeto Excepciones,
     * incluyendo el código y el mensaje de error.
     *
     * @return Cadena que describe la excepción.
     */
    @Override
    public String toString() {
        return "ExcepcionAplicacion [Código: " + codigo + "] - " + mensaje;
    }
}