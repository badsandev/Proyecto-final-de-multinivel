package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 * La clase FacturaVenta representa una factura de venta generada en el sistema,
 * que incluye información del cliente, el método de pago, la fecha, los ítems vendidos
 * (detalles) y el identificador de la venta y de la factura.
 * 
 * Autor: Juann
 */
public class FacturaVenta {

    /**
     * Identificador único de la factura.
     */
    private String idFactura;

    /**
     * Identificador de la venta asociada a esta factura.
     */
    private String idVenta;

    /**
     * Objeto que representa al cliente al que se le realizó la venta.
     */
    private Cliente objCliente;

    /**
     * Fecha en la que se generó la factura, en formato de texto (ej. "2025/07/09").
     */
    private String fecha;

    /**
     * Método de pago utilizado por el cliente (ej. "Efectivo", "Tarjeta").
     */
    private String metodoPago;

    /**
     * Lista de detalles de la factura, donde cada elemento representa un producto vendido.
     */
    private List<DetalleFactura> detalles;

    /**
     * Constructor por defecto que inicializa la lista de detalles y el cliente.
     */
    public FacturaVenta() {
        this.detalles = new ArrayList<DetalleFactura>();
        this.objCliente = new Cliente();
    }

    /**
     * Agrega un nuevo detalle a la factura con los datos del producto, cantidad y precio unitario.
     * 
     * @param objMenu Objeto del tipo Menu que representa el producto.
     * @param cantidad Cantidad del producto vendido.
     * @param precioUnitario Precio por unidad del producto.
     */
    public void agregarDetalle(Menu objMenu, int cantidad, double precioUnitario) {
        DetalleFactura detalle = new DetalleFactura(objMenu, cantidad, precioUnitario);
        detalles.add(detalle);
    }

    /**
     * Calcula el precio total de la factura sumando los subtotales de cada detalle.
     * 
     * @return Total en valor monetario.
     */
    public double calcularPrecioTotal() {
        double total = 0;
        for (DetalleFactura d : detalles) {
            total += d.getSubtotal();
        }
        return total;
    }

    /**
     * Retorna el ID de la factura.
     * @return String
     */
    public String getIdFactura() {
        return idFactura;
    }

    /**
     * Modifica el ID de la factura con el valor recibido.
     * @param idFactura
     */
    public void setIdFactura(String idFactura) {
        this.idFactura = idFactura;
    }

    /**
     * Retorna el ID de la venta asociada.
     * @return String
     */
    public String getIdVenta() {
        return idVenta;
    }

    /**
     * Modifica el ID de la venta con el valor recibido.
     * @param idVenta
     */
    public void setIdVenta(String idVenta) {
        this.idVenta = idVenta;
    }

    /**
     * Retorna el objeto cliente asociado a la factura.
     * @return Cliente
     */
    public Cliente getObjCliente() {
        return objCliente;
    }

    /**
     * Modifica el cliente asociado a la factura con el objeto recibido.
     * @param objCliente
     */
    public void setObjCliente(Cliente objCliente) {
        this.objCliente = objCliente;
    }

    /**
     * Retorna la fecha de emisión de la factura.
     * @return String
     */
    public String getFecha() {
        return fecha;
    }

    /**
     * Modifica la fecha de la factura con el valor recibido.
     * @param fecha
     */
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    /**
     * Retorna el método de pago utilizado.
     * @return String
     */
    public String getMetodoPago() {
        return metodoPago;
    }

    /**
     * Modifica el método de pago con el valor recibido.
     * @param metodoPago
     */
    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    /**
     * Retorna la lista de detalles de la factura.
     * @return List de DetalleFactura
     */
    public List<DetalleFactura> getDetalles() {
        return detalles;
    }
}
