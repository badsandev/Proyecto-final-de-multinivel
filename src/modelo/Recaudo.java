package modelo;

import java.util.ArrayList;

/**
 * La clase Recaudo permite almacenar y gestionar un conjunto de objetos de tipo
 * FacturaVenta. Representa el registro de todas las ventas realizadas
 * y permite, si se amplía, realizar cálculos relacionados con el total recaudado.
 * 
 * Esta clase centraliza las facturas como parte del control de ingresos del sistema.
 * 
 * @author Juann
 */
public class Recaudo {

    /**
     * Lista que almacena todas las facturas de venta registradas en el sistema.
     */
    private ArrayList<FacturaVenta> listaF;

    /**
     * Constructor paramétrico que permite inicializar la lista de facturas
     * a partir de una lista recibida como parámetro.
     * 
     * @param listaF Lista de objetos FacturaVenta.
     */
    public Recaudo(ArrayList<FacturaVenta> listaF) {
        this.listaF = listaF;
    }

    /**
     * Constructor por defecto que inicializa la lista vacía de facturas de venta.
     */
    public Recaudo() {
        this.listaF = new ArrayList<FacturaVenta>();
    }

    /**
     * Retorna la lista completa de facturas de venta registradas.
     * 
     * @return ArrayList<FacturaVenta>
     */
    public ArrayList<FacturaVenta> getListaF() {
        return listaF;
    }

    /**
     * Modifica la lista de facturas de venta con la lista recibida.
     * 
     * @param listaF Nueva lista de objetos FacturaVenta.
     */
    public void setListaF(ArrayList<FacturaVenta> listaF) {
        this.listaF = listaF;
    }
}
