package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

public class Gps {

    private Coordenada posicionActual;
    private Coordenada destino;
    private Grafo<String> grafo;
    private RecorridosMinimos recorridos;

    /**
     * Constructor.
     * Crea un GPS asociado a un grafo y establece la posición inicial.
     * @param posicionInicial Coordenada donde inicia el GPS
     * @param g Grafo que representa el mapa del juego.
     */
    public Gps(Coordenada posicionInicial, Grafo<String> g) {
        posicionActual = posicionInicial;
        grafo = g;
        recorridos = new RecorridosMinimos(grafo);
    }

    /**
     * Establece un nuevo destino.
     *
     * @param destinoNuevo Coordenada del destino deseado.
     */
    public void setDestino(Coordenada destinoNuevo) {
        destino = destinoNuevo;
    }

    /**
     * Obtiene la posición actual.
     *
     * @return Coordenada actual.
     */
    public Coordenada getPosicionActual() {
        return posicionActual;
    }

    /**
     * Obtiene el destino actual.
     *
     * @return Coordenada del destino.
     */
    public Coordenada getDestino() {
        return destino;
    }

    /**
     * Mueve la posición actual a una nueva coordenada.
     *
     * @param nueva Nueva posición.
     */
    public void moverA(Coordenada nueva) {
        posicionActual = nueva;
    }

    /**
     * Convierte una coordenada a un ID de vértice del grafo.
     * El formato es "x,y".
     *
     * @param c Coordenada a convertir.
     * @return Identificador del vértice.
     */
    private String coordToId(Coordenada c) {
        return c.getX() + "," + c.getY();
    }

    /**
     * Calcula una ruta óptima desde la posición actual hasta el destino,
     * utilizando el algoritmo de Dijkstra.
     *
     * @return Lista de coordenadas que representan la ruta mínima,
     *         o una lista vacía si no hay destino configurado.
     */
    public Lista<Coordenada> calcularRutaDijkstra() {
        Lista<Coordenada> vacia = new Lista<>();
        if (destino == null) return vacia;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        Lista<String> rutaIds = recorridos.dijkstra(inicio, fin);
        return convertirLista(rutaIds);
    }

    /**
     * Calcula una ruta óptima utilizando el algoritmo A*.
     *
     * @param h Heurística utilizada para estimar la distancia restante.
     * @return Lista de coordenadas que representan la ruta óptima,
     *         o una lista vacía si no hay destino configurado.
     */
    public Lista<Coordenada> calcularRutaAEstrella(Heuristica<String> h) {
        Lista<Coordenada> vacia = new Lista<>();
        if (destino == null) return vacia;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        Lista<String> rutaIds = recorridos.aStar(inicio, fin, h);
        return convertirLista(rutaIds);
    }

    /**
     * Indica si la posición actual coincide exactamente con el destino.
     *
     * @return true si ya se llegó al destino, false en caso contrario.
     */
    public boolean llegoAlDestino() {
        return destino != null && posicionActual.distanciaA(destino) == 0;
    }

    /**
     * Calcula la distancia directa (euclidiana o Manhattan según implementación)
     * entre la posición actual y el destino.
     *
     * @return distancia al destino, o -1 si no hay destino configurado.
     */
    public int distanciaDirecta() {
        return (destino == null) ? -1 : posicionActual.distanciaA(destino);
    }

    /**
     * Devuelve la ruta óptima calculada mediante Dijkstra.
     *
     * @return Lista de coordenadas del camino óptimo.
     */
    public Lista<Coordenada> getRutaOptimaDijkstra(){
        return calcularRutaDijkstra();
    }

    /**
     * Convierte una lista de IDs "x,y" en una lista de objetos.
     *
     * @param ids Lista de identificadores de vértices.
     * @return Lista de coordenadas correspondientes.
     */
    private Lista<Coordenada> convertirLista(Lista<String> ids){
        Lista<Coordenada> res = new Lista<>();
        if (ids == null) return res;

        for (int i = 0; i < ids.tamanio(); i++){
            String id = ids.dato(i);
            String[] p = id.split(",");
            int x = Integer.parseInt(p[0].trim());
            int y = Integer.parseInt(p[1].trim());
            res.agregar(new Coordenada(x, y));
        }
        return res;
    }

    @Override
    public String toString() {
        return "GPS[pos=" + posicionActual + ", dest=" + destino + "]";
    }
}