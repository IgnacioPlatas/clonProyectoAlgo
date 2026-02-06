package org.ayed.gta;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.grafo.Heuristica;

public class Jugador {
    private Coordenada posicion;
    private Vehiculo vehiculo;
    private Mapa mapa;
    private Gps gps;
    private Wasd wasd;
    private RelojJuego relojJuego;
    private int creditosColeccionados = 0;
    private boolean coleccionoVehiculoExotico = false;

    /**
     * Contructor de la clase Jugador
     * @param inicio La coordenada inicial del jugador en el mapa.
     * @param v El vehículo que el jugador controla.
     * @param m El mapa en el que el jugador se mueve.
     * @param w El controlador de teclas (wasd) para mover al jugador.
     * @param r El reloj del juego que gestiona el tiempo durante la mision.
     */
    public Jugador(Coordenada inicio, Vehiculo v, Mapa m, Wasd w, RelojJuego r) {
        this.posicion = inicio;
        this.vehiculo = v;
        this.mapa = m;
        this.wasd = w;
        this.relojJuego = r;
        this.gps = new Gps(inicio, m.getGrafo());
    }

    /**
     * Obtiene la posición actual del jugador en el mapa.
     *
     * @return La coordenada actual del jugador.
     */
    public Coordenada getPosicion() {
        return posicion;
    }

    /**
     * Establece el destino del jugador.
     * @param d La coordenada del destino que el jugador debe alcanzar.
     */
    public void setDestino(Coordenada d) {
        gps.setDestino(d);
    }

    /**
     * Intenta mover al jugador en función de la tecla presionada.
     * @param tecla La tecla presionada que indica la dirección en la que el jugador intenta moverse.
     * @return true si el movimiento es exitoso sino false
     */
    public boolean intentarMoverJugador(char tecla) {
        boolean movimientoRealizado = false;
        Coordenada nueva = calcularNuevaCoordenada(tecla);

        if (nueva != null) {
            int x = nueva.getX();
            int y = nueva.getY();
            char[][] grid = mapa.getGrid();

            boolean dentroDeMapa = (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length);
            if (dentroDeMapa) {
                char celda = grid[x][y];
                if (esCeldaTransitable(celda)) {
                    int costo = obtenerCosto(celda, posicion, nueva);

                    wasd.procesarMovimiento(vehiculo, costo);

                    posicion = nueva;
                    gps.moverA(nueva);

                    detectarRecompensa(celda);

                    if (gps.llegoAlDestino()) {
                        System.out.println("¡Llegaste al destino de la misión!");
                    }

                    movimientoRealizado = true;
                } else {
                    System.out.println("Movimiento inválido: terreno no transitable");
                }
            } else {
                System.out.println("Movimiento inválido: fuera del mapa");
            }
        } else {
            System.out.println("Movimiento inválido: tecla no reconocida");
        }

        return movimientoRealizado;
    }

    /**
     * Calcula el costo de moverse a una nueva celda en el mapa.
     * @param celda La celda de destino en el mapa, que determina el costo básico de movimiento.
     * @param desde La coordenada actual del jugador
     * @param hasta La coordenada de destino
     * @return El costo del movimiento a la celda indicada.
     */
    private int obtenerCosto(char celda, Coordenada desde, Coordenada hasta) {
        int costo = (celda == 'R') ? 5 : 1;
        if (mapa.getGrafo().hayCongestion(desde, hasta)) {
            System.out.println("Hay tráfico, costo aumentado");
            costo *= 5;
        }
        return costo;
    }

    /**
     * Verifica si una celda en el mapa es transitable.
     * @param celda La celda a verificar.
     * @return Devuelve true si la celda es transitable sino false
     */
    private boolean esCeldaTransitable(char celda) {
        return (celda == 'B' || celda == 'R' || celda == 'A' || celda == 'V' || celda == 'M');
    }

    /**
     * Calcula la nueva coordenada en el mapa en función de la tecla presionada.
     * @param tecla La tecla presionada que indica la dirección del movimiento.
     * @return Una nueva coordenada calculada según la tecla presionada.
     */
    private Coordenada calcularNuevaCoordenada(char tecla) {
        Coordenada resultado = null;
        int x = posicion.getX();
        int y = posicion.getY();

        switch (Character.toUpperCase(tecla)) {
            case 'W': resultado = new Coordenada(x - 1, y); break;
            case 'S': resultado = new Coordenada(x + 1, y); break;
            case 'A': resultado = new Coordenada(x, y - 1); break;
            case 'D': resultado = new Coordenada(x, y + 1); break;
        }

        return resultado;
    }

    /**
     * Detecta si el jugador ha recogido una recompensa en la celda actual.
     * @param celda La celda en la que el jugador se encuentra. Si es una recompensa, se activa la detección.
     */
    public void detectarRecompensa(char celda) {
        if (celda == 'M') {
            double prob = Math.random();
            if (prob < 0.95) {
                creditosColeccionados += 10;
                System.out.println("Coleccionaste 10 créditos");
            } else {
                coleccionoVehiculoExotico = true;
                System.out.println("Coleccionaste un vehículo exótico!!!");
            }
            mapa.limpiarRecompensa(posicion);
        }
    }

    /**
     * Aplica las recompensas obtenidas durante una misión.
     * @param mision La misión que contiene las recompensas de dinero y créditos.
     */
    public void aplicarRecompensasDeMision(Mision mision) {
        System.out.println("Misión completada, coleccionaste:");
        System.out.println("Ganaste $" + mision.getRecompensaDinero());
        System.out.println("Ganaste " + mision.getRecompensaCreditos() + " créditos");
        System.out.println("Coleccionaste " + creditosColeccionados + " créditos en la misión");

        if (coleccionoVehiculoExotico) {
            System.out.println("Ganaste un vehículo exótico");
        }

        creditosColeccionados = 0;
        coleccionoVehiculoExotico = false;
    }

    /**
     * Muestra la ruta óptima calculada por el GPS utilizando el algoritmo y heurística proporcionados.
     * @param algoritmo El algoritmo de búsqueda utilizado para calcular la ruta óptima.
     * @param heuristica La heurística que se utiliza para optimizar la ruta, si es necesario.
     */
    public void mostrarRutaOptima(String algoritmo, Heuristica<String> heuristica) {
        Lista<Coordenada> ruta = gps.getRutaOptima(algoritmo, heuristica);
        System.out.println("Ruta Óptima (" + algoritmo + "): ");
        for (int i = 0; i < ruta.tamanio(); i++) {
            System.out.println(" -> " + ruta.dato(i));
        }
    }
}
