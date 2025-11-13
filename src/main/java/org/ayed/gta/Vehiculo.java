package org.ayed.gta;

public class Vehiculo {
    private String nombre;
    private TipoVehiculo tipo;
    private int precio;
    private int cantRuedas;
    private int capacidadNafta;
    private int kilometraje = 0;
    private int velocidadMaxima = 0;
    private int nivelNafta = 0;

    /**
     * Constructor de vehículo.
     *
     * @param nombre 			Nombre del vehículo.
     * @param tipo 				Tipo de vehículo, puede ser auto o moto.
     * @param precio 			Precio del vehículo.
     * @param capacidadNafta	Capacidad de nafta en litros.

     */
    public Vehiculo(String nombre, TipoVehiculo tipo, int precio, int capacidadNafta) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.capacidadNafta = capacidadNafta;

        if (tipo == TipoVehiculo.AUTO) {
            this.cantRuedas = 4;
        } else if (tipo == TipoVehiculo.MOTO) {
            this.cantRuedas = 2;
        }
        else if (tipo == TipoVehiculo.EXOTICO) {
            this.cantRuedas = 0;
        }
    }

    /**
     * Asigna cantidaa de ruedas para el tipo de vehiculo exotico.
     * @param cantRuedas Cantidad de ruedas del vehiculo
     */
    public void setRuedas(int cantRuedas) {
        if(this.tipo == TipoVehiculo.EXOTICO)
            this.cantRuedas = cantRuedas;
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
    /**
     * Calcula el costo de mantenimiento diario de este vehículo.
     * 
     * @return costoTotal Costo de mantenimiento.
     */
    public int calcularCostoMantenimiento() {
        int costoRueda;
        int costoTotal = 0;

        if (tipo == TipoVehiculo.AUTO) {
            costoRueda = 50;
            costoTotal = costoRueda * cantRuedas + capacidadNafta * 1;
            costoTotal += (kilometraje / 1000) * 10;

        } else if (tipo == TipoVehiculo.MOTO) {
            costoRueda = 30;
            costoTotal = costoRueda * cantRuedas + capacidadNafta * 1;
            costoTotal += (kilometraje / 500) * 10;

        } else if (tipo == TipoVehiculo.EXOTICO) {
            int costoRuedas = 0;
            for (int i = 1; i <= cantRuedas; i++) {
                costoRuedas += i * 10;
            }
            costoTotal = costoRuedas + capacidadNafta * 1 + 100;
        }

        return costoTotal;
    }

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
     * Devuelve la información del vehículo en una cadena.
     * 
     * @return String con información del vehículo.
     */
    @Override
    public String toString() {
        return nombre + " - " + tipo + " - $" + precio + " - Ruedas: " + cantRuedas + " - Capacidad Nafta: " + capacidadNafta;
    }
}