package org.ayed.gta;

/**
 * Representa una misión dentro del juego.
 * Cada misión tiene una dificultad, un tiempo límite, 
 * recompensas de dinero y créditos, un vehículo asignado
 * y coordenadas de inicio y destino.
 */
public class Mision {
    public enum Dificultad {
        FACIL, MODERADA, DIFICIL
    }

    private Dificultad dificultad;
    private int tiempoLimite; // en segundos
    private int recompensaDinero;
    private int recompensaCreditos;
    private TipoVehiculo tipoVehiculoRestringido; // solo para difícil
    private Vehiculo vehiculoAsignado;
    private Coordenada inicio;
    private Coordenada destino;

    /**
     * Crea una misión aleatoria de la dificultad indicada.
     * Asigna coordenadas de inicio y destino válidas (transitables).
     * 
     * @param dificultad Dificultad de la misión.
     * @param mapa Mapa sobre el cual generar la misión.
     */
    public Mision(Dificultad dificultad, Mapa mapa) {
        this.dificultad = dificultad;

        switch(dificultad) {
            case FACIL:
                tiempoLimite = 1000;
                recompensaDinero = 1000;
                recompensaCreditos = 10;
                tipoVehiculoRestringido = null;
                break;
            case MODERADA:
                tiempoLimite = 500;
                recompensaDinero = 2500;
                recompensaCreditos = 20;
                tipoVehiculoRestringido = null;
                break;
            case DIFICIL:
                tiempoLimite = 250;
                recompensaDinero = 7500;
                recompensaCreditos = 50;
                tipoVehiculoRestringido = generarTipoAleatorio();
                break;
        }

        // Generar coordenadas de inicio y destino
        inicio = generarCoordenadaValida(mapa);
        do {
            destino = generarCoordenadaValida(mapa);
        } while (inicio.getX() == destino.getX() && inicio.getY() == destino.getY());
    }

    /**
     * Genera un tipo de vehículo aleatorio para misiones difíciles.
     * Puede ser AUTO o MOTO, EXOTICO no se puede asignar directamente.
     */
    private TipoVehiculo generarTipoAleatorio() {
        if (Math.random() < 0.5) {
            return TipoVehiculo.AUTO;
        } else {
            return TipoVehiculo.MOTO;
        }
    }

    /**
     * Devuelve una coordenada aleatoria transitable dentro del mapa.
     * 
     * @param mapa Mapa en el que buscar la coordenada.
     * @return Coordenada válida.
     */
    private Coordenada generarCoordenadaValida(Mapa mapa) {
        char[][] grid = mapa.getGrid();
        int filas = grid.length;
        int columnas = grid[0].length;

        int x, y;
        do {
            x = (int)(Math.random() * filas);
            y = (int)(Math.random() * columnas);
        } while (!esTransitable(grid[x][y]));

        return new Coordenada(x, y);
    }

    /**
     * Indica si una casilla es transitable según la clase Mapa.
     */
    private boolean esTransitable(char c) {
        return c == 'B' || c == 'R' || c == 'A' || c == 'V' || c == 'M';
    }

    // ===== Getters y Setters =====
    public Dificultad getDificultad() { return dificultad; }
    public int getTiempoLimite() { return tiempoLimite; }
    public int getRecompensaDinero() { return recompensaDinero; }
    public int getRecompensaCreditos() { return recompensaCreditos; }
    public TipoVehiculo getTipoVehiculoRestringido() { return tipoVehiculoRestringido; }
    public Vehiculo getVehiculoAsignado() { return vehiculoAsignado; }
    public Coordenada getInicio() { return inicio; }
    public Coordenada getDestino() { return destino; }

    /**
     * Asigna un vehículo a la misión.
     * 
     * @param vehiculo Vehículo a asignar.
     * @throws ExcepcionMision si el vehículo no es del tipo requerido.
     */
    public void asignarVehiculo(Vehiculo vehiculo) {
        if (dificultad == Dificultad.DIFICIL && vehiculo.getTipo() != tipoVehiculoRestringido) {
            throw new ExcepcionMision("El vehículo asignado no cumple con la restricción de la misión difícil.");
        }
        this.vehiculoAsignado = vehiculo;
    }

    @Override
    public String toString() {
        String res = "Misión: " + dificultad +
                     "\nTiempo límite: " + tiempoLimite + " seg" +
                     "\nRecompensa: $" + recompensaDinero + " y " + recompensaCreditos + " créditos" +
                     "\nInicio: " + inicio +
                     "\nDestino: " + destino;
        if (dificultad == Dificultad.DIFICIL) {
            res += "\nTipo de vehículo requerido: " + tipoVehiculoRestringido;
        }
        return res;
    }
}