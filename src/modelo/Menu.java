package modelo;

/**
 * La clase Menu representa un elemento disponible en el restaurante, con
 * atributos como su identificador, nombre, precio, disponibilidad, 
 * categoría y tipo de menú al que pertenece.
 * 
 * Esta clase es utilizada para registrar y gestionar los productos que
 * forman parte de la carta del establecimiento.
 * 
 * @author Juann
 */
public class Menu {

    /**
     * Identificador único del menú.
     */
    private int id_menu;

    /**
     * Nombre del producto del menú.
     */
    private String nombre;

    /**
     * Precio del producto del menú.
     */
    private double precio;

    /**
     * Indica si el producto está disponible para la venta.
     */
    private boolean disponible;

    /**
     * Nombre de la categoría a la que pertenece el menú (ej. bebidas, comidas, etc.).
     */
    private String nombreCategoria;

    /**
     * Nombre del tipo de menú (ej. desayuno, almuerzo, cena).
     */
    private String nombreTipoMenu;

    /**
     * Constructor paramétrico que permite crear una instancia de Menu
     * con todos sus atributos.
     * 
     * @param id_menu Identificador del menú.
     * @param nombre Nombre del producto.
     * @param precio Precio del producto.
     * @param disponible Estado de disponibilidad.
     * @param nombreCategoria Categoría del menú.
     * @param nombreTipoMenu Tipo de menú.
     */
    public Menu(int id_menu, String nombre, double precio, boolean disponible, 
                String nombreCategoria, String nombreTipoMenu) {
        this.id_menu = id_menu;
        this.nombre = nombre;
        this.precio = precio;
        this.disponible = disponible;
        this.nombreCategoria = nombreCategoria;
        this.nombreTipoMenu = nombreTipoMenu;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores neutros.
     */
    public Menu() {
        this.id_menu = 0;
        this.nombre = "";
        this.precio = 0;
        this.disponible = true;
        this.nombreCategoria = "";
        this.nombreTipoMenu = "";
    }

    /**
     * Retorna el identificador del menú.
     * 
     * @return int
     */
    public int getId_menu() {
        return id_menu;
    }

    /**
     * Modifica el identificador del menú.
     * 
     * @param id_menu Nuevo ID del menú.
     */
    public void setId_menu(int id_menu) {
        this.id_menu = id_menu;
    }

    /**
     * Retorna el nombre del producto del menú.
     * 
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del producto del menú.
     * 
     * @param nombre Nuevo nombre del menú.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna el precio del menú.
     * 
     * @return double
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Modifica el precio del menú.
     * 
     * @param precio Nuevo precio.
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    /**
     * Retorna si el menú está disponible o no.
     * 
     * @return boolean
     */
    public boolean isDisponible() {
        return disponible;
    }

    /**
     * Modifica el estado de disponibilidad del menú.
     * 
     * @param disponible Nuevo estado (true si está disponible).
     */
    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Retorna el nombre de la categoría del menú.
     * 
     * @return String
     */
    public String getNombreCategoria() {
        return nombreCategoria;
    }

    /**
     * Modifica el nombre de la categoría del menú.
     * 
     * @param nombreCategoria Nueva categoría.
     */
    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    /**
     * Retorna el nombre del tipo de menú (desayuno, almuerzo, cena, etc.).
     * 
     * @return String
     */
    public String getNombreTipoMenu() {
        return nombreTipoMenu;
    }

    /**
     * Modifica el tipo de menú al que pertenece.
     * 
     * @param nombreTipoMenu Nuevo tipo de menú.
     */
    public void setNombreTipoMenu(String nombreTipoMenu) {
        this.nombreTipoMenu = nombreTipoMenu;
    }

    /**
     * Retorna una representación en cadena del menú con su nombre, categoría y precio.
     * 
     * @return String
     */
    @Override
    public String toString() {
        return nombre + " (" + nombreCategoria + ") - $" + precio;
    }
}
