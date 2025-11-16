package org.ayed.gta;

public class Moto extends Vehiculo {
    public Moto(String nombre, int precio, int capacidadNafta) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.MOTO;
        this.cantRuedas = 2;
    }

    @Override
    public int calcularCostoMantenimiento() {
        int costo = 30 * cantRuedas;
        costo += capacidadNafta * 1;
        costo += (kilometraje / 500) * 10;
        return costo;
    }
}
