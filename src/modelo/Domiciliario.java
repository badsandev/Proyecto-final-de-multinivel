package modelo;

/**
 * La clase Domiciliario representa a una persona encargada de realizar
 * entregas a domicilio dentro del sistema. Hereda de la clase abstracta Persona
 * y agrega atributos específicos como el tipo de vehículo y la placa.
 * 
 * Autor: Juann
 */
public class Domiciliario extends Persona {

    /**
     * El atributo tipoVehiculo representa el medio de transporte utilizado
     * por el domiciliario (por ejemplo: "Moto", "Bicicleta", "Carro").
     */
    private String tipoVehiculo;

    /**
     * El atributo placa representa la placa del vehículo utilizado por el domiciliario.
     */
    private String placa;

    /**
     * Constructor paramétrico que permite crear un domiciliario a partir
     * de sus datos personales y de vehículo.
     * 
     * @param numeroId Número de identificación del domiciliario.
     * @param nombre Nombre del domiciliario.
     * @param apellido Apellido del domiciliario.
     * @param correo Correo electrónico del domiciliario.
     * @param telefono Número de teléfono del domiciliario.
     * @param direccion Dirección del domiciliario.
     * @param tipoVehiculo Tipo de vehículo que utiliza.
     * @param placa Placa del vehículo.
     */
    public Domiciliario(int numeroId, String nombre, String apellido, String correo, 
                        String telefono, String direccion, String tipoVehiculo, String placa) {
        super(numeroId, nombre, apellido, correo, telefono, direccion);
        this.tipoVehiculo = tipoVehiculo;
        this.placa = placa;
    }

    /**
     * Constructor por defecto que inicializa los atributos con valores vacíos o por defecto.
     */
    public Domiciliario() {
        super();
        this.tipoVehiculo = "";
        this.placa = "";
    }

    /**
     * Retorna el tipo de vehículo utilizado por el domiciliario.
     * @return String
     */
    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    /**
     * Modifica el tipo de vehículo con el valor recibido.
     * @param tipoVehiculo
     */
    public void setTipoVehiculo(String tipoVehiculo) {
        this.tipoVehiculo = tipoVehiculo;
    }

    /**
     * Retorna la placa del vehículo del domiciliario.
     * @return String
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Modifica la placa del vehículo con el valor recibido.
     * @param placa
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * Retorna el rol del objeto, en este caso "Domiciliario".
     * Este método sobrescribe el método abstracto de la clase Persona.
     * 
     * @return String
     */
    @Override
    public String obtenerRol() {
        return "Domiciliario";
    }
}
