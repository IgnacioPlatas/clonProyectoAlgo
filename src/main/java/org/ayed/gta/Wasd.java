package org.ayed.gta;

public class Wasd {
    private RelojJuego reloj;

    public Wasd(RelojJuego reloj){
        this.reloj = reloj;
    }

    /**
     * Procesa el movimiento del jugador: consume nafta, suma km y avanza tiempo.
     *
     * Jugador YA validó si se puede mover y YA calculó la coordenada.
     *
     * @param vehiculo  el vehículo usado
     * @param costoCalle costo base del terreno
     */
    public void procesarMovimiento(Vehiculo vehiculo, int costoCalle){

        boolean valido = true;


        if (reloj.tiempoAgotado()) {
            System.out.println("¡La misión falló! No queda tiempo.");
            valido = false;
        }


        if (valido && vehiculo.getNivelNafta() <= 0) {
            System.out.println("¡Sin nafta!");
            valido = false;
        }


        if (valido && vehiculo.getVelocidadMaxima() <= 0){
            System.out.println("Velocidad inválida: no se puede calcular tiempo.");
            valido = false;
        }

        if (valido) {


            vehiculo.consumirNaftaPorMovimiento();


            vehiculo.sumarKilometro();


            double tiempo = (double) costoCalle / vehiculo.getVelocidadMaxima();
            reloj.avanzar(tiempo);

            if (reloj.tiempoAgotado()) {
                System.out.println("¡Tiempo agotado!");
                valido = false;
            }
        }

    }
}
