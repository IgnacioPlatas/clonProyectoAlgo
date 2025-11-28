package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.lista.Lista;

public class InformeGps {

    private Gps gps;
    private Coordenada inicio;
    private Coordenada destino;
    private Heuristica<String> heuristica;

    public InformeGps(Gps gps, Coordenada inicio, Coordenada destino, Heuristica<String> h) {
        this.gps = gps;
        this.inicio = inicio;
        this.destino = destino;
        this.heuristica = h;
        gps.moverA(inicio);
        gps.setDestino(destino);
    }

    /**
     * Muestro un informe del tiempo que tarda cada algoritmos! y doy resultados.
     */
    public void correrInforme() {
        // Dijkstra
        long startDijkstra = System.nanoTime();
        Lista<Coordenada> rutaDijkstra = gps.getRutaOptima("dijkstra", null);
        long endDijkstra = System.nanoTime();
        long tiempoDijkstra = endDijkstra - startDijkstra;

        // BFS
        long startBFS = System.nanoTime();
        Lista<Coordenada> rutaBFS = gps.getRutaOptima("bfs", null);
        long endBFS = System.nanoTime();
        long tiempoBFS = endBFS - startBFS;

        // A*
        long startAStar = System.nanoTime();
        Lista<Coordenada> rutaAStar = gps.getRutaOptima("aestrella", heuristica);
        long endAStar = System.nanoTime();
        long tiempoAStar = endAStar - startAStar;


        System.out.println("Informe de complejidad GPS");
        System.out.println("Mapa de prueba: " + gps.toString());
        System.out.println("Inicio: " + inicio + " Destino: " + destino);
        System.out.println();

        System.out.println("Dijkstra: tiempo = " + tiempoDijkstra + " ns, pasos = " + rutaDijkstra.tamanio());
        System.out.println("BFS     : tiempo = " + tiempoBFS + " ns, pasos = " + rutaBFS.tamanio());
        System.out.println("A*      : tiempo = " + tiempoAStar + " ns, pasos = " + rutaAStar.tamanio());
        System.out.println("--------------------------------------");


        System.out.println("Conclusión: algoritmos comparados bajo mismas condiciones.");
        System.out.println("BFS encuentra ruta sin pesos, Dijkstra respeta pesos, A* usa heurística para optimizar.");
    }
}