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
     * Constructor: inicializa el GPS con una posición y un grafo.
     */
    public Gps(Coordenada posicionInicial, Grafo<String> g) {
        posicionActual = posicionInicial;
        grafo = g;
        recorridos = new RecorridosMinimos(grafo);
    }

    public void setDestino(Coordenada destinoNuevo) {
        destino = destinoNuevo;
    }

    public Coordenada getPosicionActual() {
        return posicionActual;
    }

    public Coordenada getDestino() {
        return destino;
    }

    public void moverA(Coordenada nueva) {
        posicionActual = nueva;
    }

    private String coordToId(Coordenada c) {
        return c.getX() + "," + c.getY();
    }

    /**
     * Calcula la ruta óptima con Dijkstra.
     */
    public Lista<Coordenada> calcularRutaDijkstra() {
        Lista<Coordenada> resultado = new Lista<>();
        if (destino != null) {
            String inicio = coordToId(posicionActual);
            String fin = coordToId(destino);
            Lista<String> rutaIds = recorridos.dijkstra(inicio, fin);
            resultado = convertirLista(rutaIds);
        }
        return resultado;
    }

    /**
     * Calcula la ruta óptima con A* usando la heurística dada.
     */
    public Lista<Coordenada> calcularRutaAEstrella(Heuristica<String> h) {
        Lista<Coordenada> resultado = new Lista<>();
        if (destino != null) {
            String inicio = coordToId(posicionActual);
            String fin = coordToId(destino);
            Lista<String> rutaIds = recorridos.aStar(inicio, fin, h);
            resultado = convertirLista(rutaIds);
        }
        return resultado;
    }

    /**
     * Calcula la ruta óptima con BFS.
     */
    public Lista<Coordenada> calcularRutaBFS() {
        Lista<Coordenada> resultado = new Lista<>();
        if (destino != null) {
            String inicio = coordToId(posicionActual);
            String fin = coordToId(destino);
            Lista<String> rutaIds = recorridos.bfs(inicio, fin);
            resultado = convertirLista(rutaIds);
        }
        return resultado;
    }

    /**
     * Devuelve la ruta óptima según el algoritmo elegido.
     * @param algoritmo "dijkstra", "astar" o "bfs"
     * @param heuristica heurística para A*, se ignora para los otros
     */
    public Lista<Coordenada> getRutaOptima(String algoritmo, Heuristica<String> heuristica) {
        Lista<Coordenada> resultado = new Lista<>();
        if (algoritmo.equalsIgnoreCase("dijkstra")) {
            resultado = calcularRutaDijkstra();
        } else if (algoritmo.equalsIgnoreCase("astar")) {
            resultado = calcularRutaAEstrella(heuristica);
        } else if (algoritmo.equalsIgnoreCase("bfs")) {
            resultado = calcularRutaBFS();
        }
        return resultado;
    }

    public boolean llegoAlDestino() {
        boolean resultado = false;
        if (destino != null && posicionActual.distanciaA(destino) == 0) {
            resultado = true;
        }
        return resultado;
    }

    public int distanciaDirecta() {
        int resultado = -1;
        if (destino != null) {
            resultado = posicionActual.distanciaA(destino);
        }
        return resultado;
    }

    /**
     * Convierte una lista de IDs "x,y" a una lista de coordenadas.
     */
    private Lista<Coordenada> convertirLista(Lista<String> ids) {
        Lista<Coordenada> res = new Lista<>();
        if (ids != null) {
            for (int i = 0; i < ids.tamanio(); i++) {
                String id = ids.dato(i);
                String[] p = id.split(",");
                int x = Integer.parseInt(p[0].trim());
                int y = Integer.parseInt(p[1].trim());
                res.agregar(new Coordenada(x, y));
            }
        }
        return res;
    }

    @Override
    public String toString() {
        return "GPS[pos=" + posicionActual + ", dest=" + destino + "]";
    }
}