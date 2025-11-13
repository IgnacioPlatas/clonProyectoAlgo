package org.ayed.gta;

public class Vehiculo {
    private String nombre;
    private TipoVehiculo tipo;
    private int precio;
    private int cantRuedas;
    private int capacidadNafta;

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
    public void asignarRuedas(int cantRuedas) {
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
     * Calcula el costo de mantenimiento diario de este vehículo.
     * 
     * @return Costo de mantenimiento en pesos.
     */
    public int calcularCostoMantenimiento() {
        int costoRueda;
        if (tipo == TipoVehiculo.AUTO) {
            costoRueda = 50;
        } else {
            costoRueda = 30;
        }
        return costoRueda * cantRuedas + capacidadNafta * 1;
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