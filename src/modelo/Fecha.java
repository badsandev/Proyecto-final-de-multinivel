package modelo;

import java.util.Calendar;

/**
 * La clase Fecha permite representar una fecha con día, mes y año
 * en formato numérico (entero). Se utiliza para registrar fechas de pedidos,
 * entregas, facturación, etc.
 * 
 * Autor: Juann
 */
public class Fecha {

    /**
     * El atributo dd representa el día del mes en formato entero.
     */
    private int dd;

    /**
     * El atributo mm representa el número del mes (1-12) en formato entero.
     */
    private int mm;

    /**
     * El atributo nn representa el año en formato entero.
     */
    private int nn;

    /**
     * Constructor paramétrico que permite crear una fecha específica a 
     * partir de los siguientes parámetros:
     * 
     * @param dd Día.
     * @param mm Mes.
     * @param nn Año.
     */
    public Fecha(int dd, int mm, int nn) {
        this.dd = dd;
        this.mm = mm;
        this.nn = nn;
    }

    /**
     * Constructor por defecto que inicializa los atributos con la fecha actual
     * del sistema (día, mes y año).
     */
    public Fecha() {
        Calendar fecha = Calendar.getInstance();
        this.dd = fecha.get(Calendar.DAY_OF_MONTH);
        this.mm = fecha.get(Calendar.MONTH) + 1;
        this.nn = fecha.get(Calendar.YEAR);
    }

    /**
     * Retorna el día del mes.
     * @return int
     */
    public int getDd() {
        return dd;
    }

    /**
     * Modifica el día del mes con el valor recibido.
     * @param dd
     */
    public void setDd(int dd) {
        this.dd = dd;
    }

    /**
     * Retorna el número del mes.
     * @return int
     */
    public int getMm() {
        return mm;
    }

    /**
     * Modifica el mes con el valor recibido.
     * @param mm
     */
    public void setMm(int mm) {
        this.mm = mm;
    }

    /**
     * Retorna el año.
     * @return int
     */
    public int getNn() {
        return nn;
    }

    /**
     * Modifica el año con el valor recibido.
     * @param nn
     */
    public void setNn(int nn) {
        this.nn = nn;
    }

    /**
     * Retorna una representación en formato de texto de la fecha
     * con el formato dd/mm/aaaa.
     * @return String
     */
    @Override
    public String toString() {
        return String.format("%04d/%02d/%02d",nn, mm, dd);
    }
}
