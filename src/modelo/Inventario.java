package modelo;

import java.util.ArrayList;

/**
 * La clase Inventario representa un conjunto de materias primas agrupadas bajo
 * un nombre identificador, lo cual permite gestionar los insumos disponibles
 * en el restaurante.
 * 
 * Cada inventario cuenta con un identificador, un nombre y una lista de objetos
 * de tipo {@link MateriasPrimas}, los cuales representan los materiales incluidos.
 * 
 * Esta clase es clave para la administración del stock de materias primas.
 * 
 * @author Juann
 */
public class Inventario {

    /**
     * Identificador único del inventario.
     */
    private int id;

    /**
     * Nombre que describe el inventario o su propósito.
     */
    private String nombre;

    /**
     * Lista de materias primas contenidas en el inventario.
     */
    private ArrayList<MateriasPrimas> materias;

    /**
     * Constructor paramétrico que permite crear una instancia de Inventario
     * a partir de los siguientes parámetros:
     * 
     * @param id Identificador del inventario.
     * @param nombre Nombre del inventario.
     * @param materias Lista de materias primas que componen el inventario.
     */
    public Inventario(int id, String nombre, ArrayList<MateriasPrimas> materias) {
        this.id = id;
        this.nombre = nombre;
        this.materias = materias;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores vacíos
     * o cero, y una lista vacía de materias primas.
     */
    public Inventario() {
        this.id = 0;
        this.nombre = "";
        this.materias = new ArrayList<MateriasPrimas>();
    }

    /**
     * Retorna el identificador del inventario.
     * 
     * @return int
     */
    public int getId() {
        return id;
    }

    /**
     * Modifica el identificador del inventario.
     * 
     * @param id Nuevo identificador.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retorna el nombre del inventario.
     * 
     * @return String
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del inventario.
     * 
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Retorna la lista de materias primas del inventario.
     * 
     * @return ArrayList<MateriasPrimas>
     */
    public ArrayList<MateriasPrimas> getMaterias() {
        return materias;
    }

    /**
     * Modifica la lista de materias primas del inventario.
     * 
     * @param materias Nueva lista de materias.
     */
    public void setMaterias(ArrayList<MateriasPrimas> materias) {
        this.materias = materias;
    }

    /**
     * Retorna una representación en cadena del inventario, incluyendo
     * su identificador, nombre y lista de materias primas.
     * 
     * @return String
     */
    @Override
    public String toString() {
        return "Inventario{" + "id=" + id + ", nombre=" + nombre + ", materias=" + materias + '}';
    }
}
