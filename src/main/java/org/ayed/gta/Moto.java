package org.ayed.gta;

public class Moto extends Vehiculo {
    /**
     * Constructor de Exotico.
     *
     * @param nombre 			Nombre del Moto.
     * @param precio 			Precio del Moto.
     * @param capacidadNafta	Capacidad de nafta en litros.
     *
     */
    public Moto(String nombre, int precio, int capacidadNafta, int cantRuedas) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.MOTO;
        this.cantRuedas = cantRuedas;
    }
    /**
     * Calcula el costo de mantenimiento diario del vehículo exótico
     * @return costo El costo total de mantenimiento expresado en pesos
     */
    @Override
    public int calcularCostoMantenimiento() {
        int costo = 30 * cantRuedas;
        costo += capacidadNafta * 1;
        costo += (kilometraje / 500) * 10;
        return costo;
    }
    @Override
    public String getIcono() {
        return "🏍️";
    }

}
