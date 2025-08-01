package modelo;

import java.util.Calendar;

/**
 * La clase Hora permite representar un objeto de tipo hora compuesto por
 * horas, minutos y segundos en formato entero. Puede utilizarse para registrar
 * el horario en el que se realizan operaciones o eventos en el sistema.
 * 
 * La clase también permite incrementar el valor de los segundos de forma controlada.
 * 
 * Autor: Juann
 */
public class Hora {

    /**
     * El atributo hh representa la hora del día en formato 24 horas.
     */
    private int hh;

    /**
     * El atributo mm representa los minutos en formato entero.
     */
    private int mm;

    /**
     * El atributo ss representa los segundos en formato entero.
     */
    private int ss;

    /**
     * Constructor paramétrico que permite inicializar una hora específica
     * a partir de los siguientes parámetros:
     * 
     * @param hh Hora del día (0–23).
     * @param mm Minutos (0–59).
     * @param ss Segundos (0–59).
     */
    public Hora(int hh, int mm, int ss) {
        this.hh = hh;
        this.mm = mm;
        this.ss = ss;
    }

    /**
     * Constructor por defecto que inicializa los atributos con la hora actual
     * del sistema (hora, minutos y segundos).
     */
    public Hora() {
        Calendar hr = Calendar.getInstance();
        this.hh = hr.get(Calendar.HOUR_OF_DAY);
        this.mm = hr.get(Calendar.MINUTE);
        this.ss = hr.get(Calendar.SECOND);  
    }

    /**
     * Incrementa el valor de los segundos en uno.
     * Si llega a 60, reinicia los segundos y suma un minuto.
     * Si los minutos llegan a 60, reinicia minutos y suma una hora.
     * Si la hora llega a 24, reinicia a 0.
     */
    public void incSS() {
        this.ss++;
        if (this.ss >= 60) {
            this.ss = 0;
            this.mm++;
            if (this.mm >= 60) {
                this.mm = 0;
                this.hh++;
                if (this.hh >= 24) {
                    this.hh = 0;
                }
            }
        }
    }

    /**
     * Retorna la hora actual en formato hh:mm:ss como texto.
     * @return String
     */
    @Override
    public String toString() {
        return hh + ":" + mm + ":" + ss;
    }

    /**
     * Retorna la hora del objeto.
     * @return int
     */
    public int getHh() {
        return hh;
    }

    /**
     * Modifica la hora con el valor recibido.
     * @param hh
     */
    public void setHh(int hh) {
        this.hh = hh;
    }

    /**
     * Retorna los minutos del objeto.
     * @return int
     */
    public int getMm() {
        return mm;
    }

    /**
     * Modifica los minutos con el valor recibido.
     * @param mm
     */
    public void setMm(int mm) {
        this.mm = mm;
    }

    /**
     * Retorna los segundos del objeto.
     * @return int
     */
    public int getSs() {
        return ss;
    }

    /**
     * Modifica los segundos con el valor recibido.
     * @param ss
     */
    public void setSs(int ss) {
        this.ss = ss;
    }
}
