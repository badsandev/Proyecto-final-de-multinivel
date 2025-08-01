package modelo;

/**
 * La clase Venta representa una transacción de compra realizada en el sistema.
 * Cada venta se asocia a un domiciliario encargado de la entrega y a una
 * factura de venta correspondiente al detalle de la compra.
 * 
 * Esta clase permite registrar, acceder y modificar los datos relacionados
 * con una venta específica.
 * 
 * @author Juann
 */
public class Venta {

    /**
     * Identificador único de la venta.
     */
    private int id;

    /**
     * Objeto Domiciliario asociado a la venta, responsable de realizar el domicilio.
     */
    private Domiciliario objD;

    /**
     * Objeto FacturaVenta que contiene los detalles de los productos vendidos y el valor total.
     */
    private FacturaVenta objFV;

    /**
     * Constructor paramétrico que permite crear una instancia de Venta a partir de
     * los siguientes parámetros:
     * 
     * @param id Identificador único de la venta.
     * @param objD Objeto Domiciliario asociado a la venta.
     * @param objFV Objeto FacturaVenta que contiene los detalles de la venta.
     */
    public Venta(int id, Domiciliario objD, FacturaVenta objFV) {
        this.id = id;
        this.objD = objD;
        this.objFV = objFV;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores por defecto:
     * id en 0, y objetos vacíos para domiciliario y factura de venta.
     */
    public Venta() {
        this.id = 0;
        this.objD = new Domiciliario();
        this.objFV = new FacturaVenta();
    }

    /**
     * Retorna el identificador único de la venta.
     * 
     * @return int
     */
    public int getId() {
        return id;
    }

    /**
     * Modifica el identificador de la venta con el valor recibido.
     * 
     * @param id Nuevo identificador.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retorna el objeto Domiciliario asignado a la venta.
     * 
     * @return Domiciliario
     */
    public Domiciliario getObjD() {
        return objD;
    }

    /**
     * Modifica el objeto Domiciliario asignado a la venta.
     * 
     * @param objD Nuevo objeto domiciliario.
     */
    public void setObjD(Domiciliario objD) {
        this.objD = objD;
    }

    /**
     * Retorna el objeto FacturaVenta asociado a la venta.
     * 
     * @return FacturaVenta
     */
    public FacturaVenta getObjFV() {
        return objFV;
    }

    /**
     * Modifica el objeto FacturaVenta asociado a la venta.
     * 
     * @param objFV Nueva factura de venta.
     */
    public void setObjFV(FacturaVenta objFV) {
        this.objFV = objFV;
    }
}
