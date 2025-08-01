package modelo;

/**
 * La clase Desayuno extiende la clase Menu y representa un tipo de menú específico
 * que puede incluir café o no. Se utiliza para diferenciar los productos de tipo desayuno
 * dentro del sistema de ventas.
 * 
 * Autor: Juann
 */
public class Desayuno extends Menu {

    /**
     * Indica si el desayuno incluye café (true) o no (false).
     */
    private boolean conCafe;

    /**
     * Constructor paramétrico que permite inicializar un objeto Desayuno con todos sus atributos.
     * 
     * @param id_menu Identificador único del menú.
     * @param nombre Nombre del desayuno.
     * @param precio Precio del desayuno.
     * @param disponible Disponibilidad del desayuno (true si está disponible).
     * @param nombreCategoria Nombre de la categoría a la que pertenece.
     * @param nombreTipoMenu Tipo de menú (por ejemplo: "Desayuno").
     * @param conCafe Indica si incluye café.
     */
    public Desayuno(int id_menu, String nombre, double precio, boolean disponible, 
                    String nombreCategoria, String nombreTipoMenu, boolean conCafe) {
        super(id_menu, nombre, precio, disponible, nombreCategoria, nombreTipoMenu);
        this.conCafe = conCafe;
    }

    /**
     * Constructor por defecto que crea un desayuno disponible, con café incluido
     * e inicializa los demás atributos heredados con valores por defecto.
     */
    public Desayuno() {
        super();
        this.conCafe = true;
    }

    /**
     * Retorna si el desayuno incluye café.
     * 
     * @return boolean
     */
    public boolean isConCafe() {
        return conCafe;
    }

    /**
     * Modifica el valor del atributo conCafe con el valor recibido.
     * 
     * @param conCafe true si incluye café, false si no.
     */
    public void setConCafe(boolean conCafe) {
        this.conCafe = conCafe;
    }
}
