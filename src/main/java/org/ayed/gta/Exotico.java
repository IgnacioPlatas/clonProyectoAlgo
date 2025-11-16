package org.ayed.gta;

public class Exotico extends Vehiculo {
    public Exotico(String nombre, int precio, int capacidadNafta, int cantRuedas) {
        super(nombre, precio, capacidadNafta);
        this.tipo = TipoVehiculo.EXOTICO;
        this.cantRuedas = cantRuedas; // variable
    }

    @Override
    public int calcularCostoMantenimiento() {
        int costoRuedas = 0;
        for (int i = 1; i <= cantRuedas; i++) {
            costoRuedas += i * 10;
        }
        return costoRuedas + capacidadNafta * 1 + 100;
    }
}
