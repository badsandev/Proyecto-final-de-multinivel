package modelo;

/**
 * La clase DetalleFactura representa un ítem o línea dentro de una factura de venta.
 * Contiene la información del producto vendido, su cantidad y el precio unitario.
 * 
 * Autor: Juann
 */
public class DetalleFactura {

    /**
     * Objeto del tipo Menu que representa el producto vendido.
     */
    private Menu objMenu;

    /**
     * Cantidad de unidades del producto vendidas en esta línea de la factura.
     */
    private int cantidad;

    /**
     * Precio unitario del producto al momento de la venta.
     */
    private double precioUnitario;

    /**
     * Constructor que permite inicializar todos los atributos del detalle de la factura.
     * 
     * @param objMenu Objeto del menú vendido.
     * @param cantidad Cantidad de unidades vendidas.
     * @param precioUnitario Precio por unidad del producto.
     */
    public DetalleFactura(Menu objMenu, int cantidad, double precioUnitario) {
        this.objMenu = objMenu;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    /**
     * Calcula y retorna el subtotal del detalle (cantidad * precio unitario).
     * 
     * @return Valor total de este ítem.
     */
    public double getSubtotal() {
        return cantidad * precioUnitario;
    }

    /**
     * Retorna el objeto del menú asociado a este detalle.
     * 
     * @return Menu
     */
    public Menu getObjMenu() {
        return objMenu;
    }

    /**
     * Modifica el objeto del menú con el valor recibido.
     * 
     * @param objMenu
     */
    public void setObjMenu(Menu objMenu) {
        this.objMenu = objMenu;
    }

    /**
     * Retorna la cantidad de unidades vendidas.
     * 
     * @return int
     */
    public int getCantidad() {
        return cantidad;
    }

    /**
     * Modifica la cantidad de unidades vendidas con el valor recibido.
     * 
     * @param cantidad
     */
    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    /**
     * Retorna el precio unitario del producto.
     * 
     * @return double
     */
    public double getPrecioUnitario() {
        return precioUnitario;
    }

    /**
     * Modifica el precio unitario del producto con el valor recibido.
     * 
     * @param precioUnitario
     */
    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
