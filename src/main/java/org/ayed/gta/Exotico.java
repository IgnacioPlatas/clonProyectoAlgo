package org.ayed.gta;

public class Exotico extends Vehiculo {
    /**
     * Constructor de Exotico.
     *
     * @param nombre 			Nombre del Exotico.
     * @param precio 			Precio del Exotico.
     * @param capacidadNafta	Capacidad de nafta en litros.
     * @param cantRuedas        Cantidad de ruedas.
     */
    public Exotico(String nombre, int precio, int capacidadNafta, int cantRuedas) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.EXOTICO;
        this.cantRuedas = cantRuedas; // variable
    }

    /**
     * Calcula el costo de mantenimiento diario del vehículo exótico
     * @return El costo total de mantenimiento expresado en pesos
     */
    @Override
    public int calcularCostoMantenimiento() {
        int costoRuedas = 0;
        for (int i = 1; i <= cantRuedas; i++) {
            costoRuedas += i * 10;
        }
        return costoRuedas + capacidadNafta * 1 + 100;
    }
    @Override
    public String getIcono() {
        return "🏎️";
    }

}
