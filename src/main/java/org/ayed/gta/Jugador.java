package org.ayed.gta;

import org.ayed.tda.lista.Lista;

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
     * Constructor.
     * @param inicio posición inicial del jugador
     * @param v vehículo que utiliza el jugador
     * @param m mapa en el que se desplaza
     * @param w controlador de movimiento (WASD)
     * @param r reloj del juego
     */
    public Jugador(Coordenada inicio, Vehiculo v, Mapa m, Wasd w, RelojJuego r){
        this.posicion = inicio;
        this.vehiculo = v;
        this.mapa = m;
        this.wasd = w;
        this.relojJuego = r;
        this.gps = new Gps(inicio, m.getGrafo());
    }

    /**
     * Obtiene la posición actual del jugador.
     *
     * @return la coordenada donde se encuentra.
     */
    public Coordenada getPosicion(){
        return posicion;
    }

    /**
     * Indica un nuevo destino al GPS del jugador.
     *
     * @param d coordenada destino.
     */
    public void setDestino(Coordenada d){
        gps.setDestino(d);
    }

    /**
     * Intenta mover al jugador según una tecla WASD indicada.
     * Realiza validaciones de terreno transitable, consumo de nafta,
     * límites del mapa y detección de recompensas.
     *
     * @param tecla carácter 'W', 'A', 'S' o 'D'
     * @return true si el movimiento fue válido, false en caso contrario
     */
    public boolean intentarMoverJugador(char tecla){
        Coordenada nueva = calcularNuevaCoordenada(tecla);
        if (nueva == null) return false;

        int x = nueva.getX();
        int y = nueva.getY();

        char[][] grid = mapa.getGrid();

        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length){
            System.out.println("Movimiento invalido, te fuiste fuera del mapa");
            return false;
        }

        char celda = grid[x][y];
        if (!esCeldaTransitable(celda)){
            System.out.println("Movimiento invalido, terreno no transitable");
            return false;
        }

        int costo = obtenerCosto(celda, posicion, nueva);

        wasd.mover(tecla, vehiculo, costo);

        if (vehiculo.getNivelNafta() <= 0){
            System.out.println("Te quedaste sin nafta");
            return false;
        }

        posicion = nueva;

        gps.moverA(nueva);

        detectarRecompensa(celda);

        if (gps.llegoAlDestino()){
            System.out.println("LLegaste al destino de la mision!!!");
        }

        return true;
    }

    /**
     * Calcula el costo de moverse entre dos celdas, considerando tipo de terreno
     * y congestión de tráfico en el grafo del mapa.
     *
     * @param celda tipo de celda destino
     * @param desde posición actual
     * @param hasta posición destino
     * @return costo total del movimiento
     */
    private int obtenerCosto(char celda, Coordenada desde, Coordenada hasta){
        int costo = (celda == 'R') ? 5 : 1;

        if (mapa.getGrafo().hayCongestion(desde, hasta)){
            System.out.println("Hay trafico, costo aumentado");
            costo *= 5;
        }
        return costo;
    }

    /**
     * Determina si una celda del mapa es transitable por el jugador.
     *
     * @param celda carácter del mapa
     * @return true si es transitable, false si es un obstáculo
     */
    private boolean esCeldaTransitable(char celda){
        return (celda == 'B' || celda == 'R' || celda == 'A' || celda == 'V' || celda == 'M');
    }

    /**
     * Calcula una nueva coordenada según la tecla WASD presionada.
     *
     * @param tecla W, A, S o D
     * @return nueva coordenada estimada, o null si la tecla es inválida
     */
    private Coordenada calcularNuevaCoordenada(char tecla){
        int x = posicion.getX();
        int y = posicion.getY();

        switch (Character.toUpperCase(tecla)){
            case 'W': return new Coordenada(x - 1, y);
            case 'S': return new Coordenada(x + 1, y);
            case 'A': return new Coordenada(x, y - 1);
            case 'D': return new Coordenada(x, y + 1);
        }
        return null;
    }

    /**
     * Detecta y aplica una recompensa si la celda contiene un ítem especial.
     * Puede otorgar créditos o un vehículo exótico.
     *
     * @param celda celda actual del jugador
     */
    public void detectarRecompensa(char celda){
        if (celda == 'M') {
            double prob = Math.random();

            if (prob < 0.95) {
                creditosColeccionados += 10;
                System.out.println("Coleccionaste 10 créditos");
            } else {
                coleccionoVehiculoExotico = true;
                System.out.println("Coleccionaste un vehiculo exotico!!!");
            }

            mapa.limpiarRecompensa(posicion);
        }
    }

    /**
     * Aplica las recompensas obtenidas al completar una misión,
     * incluyendo dinero, créditos y (si corresponde) vehículos exóticos.
     *
     * @param mision misión que el jugador completó
     */
    public void aplicarRecompensasDeMision(Mision mision){
        System.out.println("Mision completada, coleccionaste:");
        System.out.println("Ganaste $" + mision.getRecompensaDinero());
        System.out.println("Ganaste " + mision.getRecompensaCreditos() + "creditos");
        System.out.println("Coleccionaste " + creditosColeccionados + "creditos en la mision");

        if (coleccionoVehiculoExotico){
            System.out.println("Ganaste un vehiculo exotico");
        }

        creditosColeccionados = 0;
        coleccionoVehiculoExotico = false;
    }

    /**
     * Muestra por consola la ruta óptima desde la posición actual
     * hasta el destino configurado en el GPS, calculada mediante Dijkstra.
     */
    public void mostrarRutaOptima(){
        Lista<Coordenada> ruta = gps.getRutaOptimaDijkstra();
        System.out.println("Ruta Optima: ");
        for (int i = 0; i < ruta.tamanio(); i++){
            System.out.println(" -> " + ruta.dato(i));
        }
    }
}
