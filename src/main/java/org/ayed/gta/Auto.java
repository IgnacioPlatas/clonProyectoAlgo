package org.ayed.gta;

public class Auto extends Vehiculo {
    /**
     * Constructor de Exotico.
     *
     * @param nombre 			Nombre del Auto.
     * @param precio 			Precio del Auto.
     * @param capacidadNafta	Capacidad de nafta en litros.
     */
    public Auto(String nombre, int precio, int capacidadNafta) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.AUTO;
        this.cantRuedas = 4;
    }
    /**
     * Calcula el costo de mantenimiento diario del vehículo exótico
     * @return costo El costo total de mantenimiento expresado en pesos
     */
    @Override
    public int calcularCostoMantenimiento() {
        int costo = 50 * cantRuedas;
        costo += capacidadNafta * 1;
        costo += (kilometraje / 1000) * 10;
        return costo;
    }
    @Override
    public String getIcono() {
        return "🏎️";
    }
}
