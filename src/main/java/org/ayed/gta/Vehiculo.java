package org.ayed.gta;

public abstract class Vehiculo {
    protected String nombre;
    protected String marca;
    protected TipoVehiculo tipo;
    protected int precio;
    protected int cantRuedas;
    protected int capacidadNafta;
    protected int kilometraje = 0;
    protected int velocidadMaxima = 0;
    protected int nivelNafta = 0;

    /**
     * Constructor de vehículo.
     *
     * @param nombre 			Nombre del vehículo.
     * @param precio 			Precio del vehículo.
     * @param capacidadNafta	Capacidad de nafta en litros.

     */
    public Vehiculo(String nombre, int precio, int capacidadNafta) {
        this.nombre = nombre;
        this.precio = precio;
        this.capacidadNafta = capacidadNafta;
        this.marca = nombre.split(" ")[0];

    }

    public String getMarca(){
        return marca;
    }

    /**
     * Obtiene el nombre del vehículo.
     * 
     * @return nombre 	Nombre del vehículo.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el tipo de vehículo.
     * 
     * @return tipo 	Tipo de vehículo.
     */
    public TipoVehiculo getTipo() {
        return tipo;
    }

    /**
     * Obtiene el precio del vehículo.
     * 
     * @return precio 	Precio del vehículo.
     */
    public int getPrecio() {
        return precio;
    }

    /**
     * Obtiene la cantidad de ruedas del vehículo.
     * 
     * @return cantRuedas 	Cantidad de ruedas.
     */
    public int getCantRuedas() {
        return cantRuedas;
    }

    /**
     * Obtiene la capacidad de nafta del vehículo.
     * 
     * @return capacidadNafta 	Capacidad de nafta.
     */
    public int getCapacidadNafta() {
        return capacidadNafta;
    }

    /**
     * Obtiene los kilometros del vehiculo.
     *
     * @return kilometraje Kilometraje del vehiculo
     */
    public int getKilometraje() { return kilometraje;}

    /**
     * Obtiene la velocidad maxima del vehicuo.
     *
     * @return velocidadMaxima Velocidad Maxima del vehiculo
     */
    public int getVelocidadMaxima() { return velocidadMaxima;}

    /**
     * Asigna el kilometraje actual del vehículo.
     *
     * @param kilometraje nuevo valor de kilometraje.
     */
    public void setKilometraje(int kilometraje) { this.kilometraje = kilometraje;}

    /**
     * Asigna la velocidad máxima del vehículo.
     *
     * @param velocidadMaxima nueva velocidad máxima.
     */
    public void setVelocidadMaxima(int velocidadMaxima) { this.velocidadMaxima = velocidadMaxima;}

    /**
     * Devuelve la cantidad actual de nafta en el tanque del vehículo.
     *
     * @return nivelNafta el nivel de nafta.
     */
    public int getNivelNafta() { return nivelNafta;}

    public int getNafta(){ return nivelNafta;}

    /**
     * Calcula el costo de mantenimiento diario de cada vehículo.
     */
    public abstract int calcularCostoMantenimiento();

    /**
     * Carga una cantidad específica de nafta en el tanque del vehículo.
     * Si la cantidad supera la capacidad máxima, se carga solo hasta llenarlo.
     * Cada litro cuesta $1.
     *
     * @param litros cantidad de litros a cargar.
     * @return costo  costo total de la carga.
     */
    public int cargarNafta(int litros) {
        int costo = 0;

        if (litros > 0) {
            int espacioDisponible = capacidadNafta - nivelNafta;
            int litrosCargados;

            if (litros > espacioDisponible) {
                litrosCargados = espacioDisponible;
            } else {
                litrosCargados = litros;
            }

            nivelNafta += litrosCargados;
            costo = litrosCargados; // $1 por litro
        }

        return costo;
    }

    /**
     * Carga el tanque del vehículo hasta su capacidad máxima.
     * Cada litro cuesta $1.
     *
     * @return costo  costo total de la carga.
     */
    public int cargarNaftaCompleta() {
        int litrosCargados = capacidadNafta - nivelNafta;
        nivelNafta = capacidadNafta;
        int costo = litrosCargados;
        return costo;
    }

    /**
     * Consume 1 litro de nafta por cada movimiento del vehículo.
     * Si no hay nafta, no baja de 0.
     */
    public void consumirNaftaPorMovimiento() {
        if (nivelNafta > 0) {
            nivelNafta --;
        }
    }

    /**
     * Suma 1 km al kilometraje cada vez que el vehículo se mueve.
     */
    public void sumarKilometro() {
        kilometraje ++;
    }

    public String getIcono() {
        return "🚗";
    }

    /**
     * Devuelve la información del vehículo en una cadena.
     * 
     * @return String con información del vehículo.
     */
    @Override
    public String toString() {
        return nombre + " - " + tipo + " - $" + precio + " - Ruedas: " + cantRuedas + " - Capacidad Nafta: " + capacidadNafta;
    }
}