package modelo;

/**
 * La clase ComidaRapida representa un tipo específico de menú que corresponde
 * a comidas rápidas. Hereda de la clase Menu y agrega un atributo adicional
 * para indicar si la comida está acompañada de gaseosa.
 * 
 * Autor: Juann
 */
public class ComidaRapida extends Menu {

    /**
     * Indica si la comida rápida viene acompañada de gaseosa.
     */
    private boolean acompanadaDeGaseosa;

    /**
     * Constructor paramétrico que permite inicializar todos los atributos
     * de la clase, incluyendo los heredados de Menu.
     *
     * @param id_menu            ID del menú.
     * @param nombre             Nombre del menú.
     * @param precio             Precio del menú.
     * @param disponible         Estado de disponibilidad.
     * @param nombreCategoria    Nombre de la categoría del menú.
     * @param nombreTipoMenu     Nombre del tipo de menú.
     * @param acompanadaDeGaseosa Indica si se acompaña de gaseosa.

     */
    public ComidaRapida(int id_menu, String nombre, double precio, boolean disponible,
                        String nombreCategoria, String nombreTipoMenu,
                        boolean acompanadaDeGaseosa) {
        super(id_menu, nombre, precio, disponible, nombreCategoria, nombreTipoMenu);
        this.acompanadaDeGaseosa = acompanadaDeGaseosa;
    }

    /**
     * Constructor por defecto que inicializa la comida rápida con valores
     * predeterminados. El menú es inicializado desde la clase padre y la
     * gaseosa está activada por defecto.
     */
    public ComidaRapida() {
        super();
        this.acompanadaDeGaseosa = true;
    }

    /**
     * Retorna si la comida está acompañada de gaseosa.
     *
     * @return true si viene con gaseosa, false en caso contrario.
     */
    public boolean isAcompanadaDeGaseosa() {
        return acompanadaDeGaseosa;
    }

    /**
     * Modifica el valor que indica si la comida viene con gaseosa.
     *
     * @param acompanadaDeGaseosa true para incluir gaseosa, false para no incluirla.
     */
    public void setAcompanadaDeGaseosa(boolean acompanadaDeGaseosa) {
        this.acompanadaDeGaseosa = acompanadaDeGaseosa;
    }
}
