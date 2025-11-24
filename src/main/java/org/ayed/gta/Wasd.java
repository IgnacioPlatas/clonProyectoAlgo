package org.ayed.gta;

public class Wasd {
    private RelojJuego reloj;

    /**
     * Constructor
     *
     * @param reloj El reloj del juego que permitirá avanzar el tiempo con cada movimiento.
     */
    public Wasd(RelojJuego reloj) {
        this.reloj = reloj;
    }

    /**
     * Procesa un movimiento del jugador según la tecla ingresada.
     * Las teclas válidas son: W, A, S y D (mayúsculas o minúsculas).
     *
     * Si hay nafta disponible, se realiza el movimiento y se actualiza el estado
     * del vehículo y del reloj. Si no, muestra un mensaje indicando que no es posible moverse.
     *
     * @param tecla    Tecla presionada por el jugador.
     * @param vehiculo Vehículo que se está utilizando para moverse.
     * @param costoCalle Costo o tiempo base de la calle recorrida
     */
    public void mover(char tecla, Vehiculo vehiculo, double costoCalle) {

        // Primero verificamos si se puede mover por tiempo
        if (reloj.tiempoAgotado()) {
            System.out.println("¡La misión falló! Te quedaste sin tiempo.");
        } else {
            switch (Character.toUpperCase(tecla)) {

                case 'W':
                case 'A':
                case 'S':
                case 'D':
                    if (vehiculo.getNivelNafta() <= 0) {
                        System.out.println("¡La misión falló! Te quedaste sin nafta.");
                    } else {

                        vehiculo.consumirNaftaPorMovimiento();

                        vehiculo.sumarKilometro();

                        double tiempoNecesario = costoCalle / vehiculo.getVelocidadMaxima();

                        reloj.avanzar(tiempoNecesario);

                        System.out.println("Movimiento realizado: " + tecla);
                        mostrarEstado(vehiculo);

                        if (reloj.tiempoAgotado()) {
                            System.out.println("¡La misión falló! Tiempo agotado.");
                        }
                    }

                    break;

                default:
                    System.out.println("Tecla no válida.");
            }
        }
    }

    /**
     * Muestra por consola el estado actual del vehículo y del tiempo
     *
     * @param vehiculo Vehículo del cual se mostrará el estado actual.
     */
    private void mostrarEstado(Vehiculo vehiculo) {
        System.out.println("Nafta: " + vehiculo.getNivelNafta());
        System.out.println("Kilómetros: " + vehiculo.getKilometraje());
        System.out.println("Tiempo: " + reloj.getMinutos() + " min");
    }
}

