package modelo;

/**
 * La clase MateriasPrimas representa los insumos o materiales base utilizados
 * para la elaboración de productos dentro del sistema del restaurante.
 * Cada materia prima cuenta con un identificador, nombre y una unidad de medida.
 * 
 * Esta clase permite registrar y gestionar las materias primas disponibles
 * para el control de inventario y producción.
 * 
 * @author Juann
 */
public class MateriasPrimas {

    /**
     * Identificador único de la materia prima.
     */
    private int id;

    /**
     * Nombre de la materia prima.
     */
    private String nombre;

    /**
     * Unidad de medida asociada a la materia prima (ej. kg, litros, unidades).
     */
    private String unidadM;

    /**
     * Constructor paramétrico que permite crear una instancia de MateriasPrimas
     * a partir de los siguientes parámetros:
     * 
     * @param id Identificador de la materia prima.
     * @param nombre Nombre de la materia prima.
     * @param unidadM Unidad de medida correspondiente.
     */
    public MateriasPrimas(int id, String nombre, String unidadM) {
        this.id = id;
        this.nombre = nombre;
        this.unidadM = unidadM;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores vacíos o cero.
     */
    public MateriasPrimas() {
        this.id = 0;
        this.nombre = "";
        this.unidadM = "";
    }

    /**
     * Retorna el identificador de la materia prima.
     * 
     * @return int
     */
    public int getId() {
        return id;
    }

    /**
     * Modifica el identificador de la materia prima.
     * 
     * @param id Nuevo identificador.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retorna el nombre de la materia prima.
     * 
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre de la materia prima.
     * 
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna la unidad de medida de la materia prima.
     * 
     * @return String
     */
    public String getUnidadM() {
        return unidadM;
    }

    /**
     * Modifica la unidad de medida de la materia prima.
     * 
     * @param unidadM Nueva unidad de medida.
     */
    public void setUnidadM(String unidadM) {
        this.unidadM = unidadM;
    }
}
