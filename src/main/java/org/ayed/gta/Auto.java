package org.ayed.gta;

public class Auto extends Vehiculo {
    public Auto(String nombre, int precio, int capacidadNafta) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.AUTO;
        this.cantRuedas = 4;
    }

    @Override
    public int calcularCostoMantenimiento() {
        int costo = 50 * cantRuedas;
        costo += capacidadNafta * 1;
        costo += (kilometraje / 1000) * 10;
        return costo;
    }
}
