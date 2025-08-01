package modelo;

/**
 * La clase PlatoDelDia extiende la clase Menu y representa un tipo especial
 * de menú que puede incluir o no una sopa como parte del almuerzo del día.
 * 
 * Este tipo de menú suele cambiar diariamente y es una opción común en restaurantes.
 * 
 * Hereda atributos como id, nombre, precio, disponibilidad, categoría y tipo.
 * 
 * @author Juann
 */
public class PlatoDelDia extends Menu {

    /**
     * Indica si el plato del día incluye sopa o no.
     */
    private boolean incluyeSopa;

    /**
     * Constructor paramétrico que permite crear una instancia de PlatoDelDia
     * a partir de los siguientes parámetros:
     * 
     * @param id_menu Identificador único del menú.
     * @param nombre Nombre del plato.
     * @param precio Precio del plato.
     * @param disponible Estado de disponibilidad del plato.
     * @param nombreCategoria Categoría del menú (por ejemplo: almuerzo, especial, etc.).
     * @param nombreTipoMenu Tipo del menú (por ejemplo: tradicional, ejecutivo, etc.).
     * @param incluyeSopa Valor booleano que indica si el plato incluye sopa.
     */
    public PlatoDelDia(int id_menu, String nombre, double precio, boolean disponible, String nombreCategoria, String nombreTipoMenu,
                       boolean incluyeSopa) {
        super(id_menu, nombre, precio, disponible, nombreCategoria, nombreTipoMenu);
        this.incluyeSopa = incluyeSopa;
    }

    /**
     * Constructor por defecto que inicializa el plato con valores base e indica que sí incluye sopa.
     */
    public PlatoDelDia() {
        super();
        this.incluyeSopa = true;
    }

    /**
     * Retorna si el plato del día incluye sopa.
     * 
     * @return boolean
     */
    public boolean isIncluyeSopa() {
        return incluyeSopa;
    }

    /**
     * Modifica el valor que indica si el plato del día incluye sopa.
     * 
     * @param incluyeSopa Nuevo valor booleano.
     */
    public void setIncluyeSopa(boolean incluyeSopa) {
        this.incluyeSopa = incluyeSopa;
    }
}
