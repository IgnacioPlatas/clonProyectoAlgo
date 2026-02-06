package org.ayed.gta;

import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.lista.Lista;
import java.util.HashMap;
import java.util.HashSet;

public class RecorridosMinimos {
    private Grafo<String> grafo;

    /**
     * Constructor.
     * Crea una instancia que trabajará sobre el grafo indicado.
     *
     * @param g grafo sobre el cual se aplicarán los algoritmos de recorrido mínimo
     */
    public RecorridosMinimos(Grafo<String> g){
        grafo = g;
    }

    /**
     * Realiza una búsqueda en anchura (BFS) desde un vértice de inicio hasta uno final.
     * Es útil cuando el grafo no tiene pesos o cuando se busca el menor número de pasos.
     *
     * @param inicio vértice inicial
     * @param fin vértice destino
     * @return lista con el camino desde inicio hasta fin, o null si no existe camino
     */
    public Lista<String> bfs(String inicio, String fin){
        Lista<String> resultado = null;

        if (inicio != null && fin != null) {

            HashSet<String> visitados = new HashSet<>();
            HashMap<String,String> padre = new HashMap<>();
            Lista<String> cola = new Lista<>();

            cola.agregar(inicio);
            visitados.add(inicio);

            while (!cola.vacio() && resultado == null) {

                String actual = cola.dato(0);
                cola.eliminar(0);

                if (actual.equals(fin)) {
                    resultado = reconstruirCamino(fin, padre);
                } else {
                    for (String vecino : grafo.obtenerAdyacentes(actual).keySet()) {
                        if (!visitados.contains(vecino)) {
                            visitados.add(vecino);
                            padre.put(vecino, actual);
                            cola.agregar(vecino);
                        }
                    }
                }
            }
        }

        return resultado;
    }

    /**
     * Implementación del algoritmo de Dijkstra para grafos con pesos positivos.
     * Calcula el camino de menor costo desde el vértice inicial al final.
     *
     * @param inicio vértice de origen
     * @param fin vértice destino
     * @return lista con el camino mínimo o null si no existe
     */
    public Lista<String> dijkstra(String inicio, String fin) {

        Lista<String> resultado = null;

        if (inicio != null && fin != null) {

            HashMap<String, Integer> dist = new HashMap<>();
            HashMap<String, String> padre = new HashMap<>();
            HashSet<String> visitados = new HashSet<>();

            for (String v : grafo.vertices()) {
                dist.put(v, Integer.MAX_VALUE);
            }

            dist.put(inicio, 0);
            String actual = inicio;

            while (actual != null && resultado == null) {

                if (actual.equals(fin)) {
                    resultado = reconstruirCamino(fin, padre);
                } else {
                    visitados.add(actual);

                    for (String vecino : grafo.obtenerAdyacentes(actual).keySet()) {
                        int peso = grafo.obtenerArista(actual, vecino);

                        if (dist.get(actual) != Integer.MAX_VALUE) {
                            int posible = dist.get(actual) + peso;
                            if (posible < dist.get(vecino)) {
                                dist.put(vecino, posible);
                                padre.put(vecino, actual);
                            }
                        }
                    }

                    actual = null;
                    int mejor = Integer.MAX_VALUE;

                    for (String v : grafo.vertices()) {
                        int dv = dist.get(v);
                        if (!visitados.contains(v) && dv < mejor) {
                            mejor = dv;
                            actual = v;
                        }
                    }
                }
            }
        }

        return resultado;
    }


    /**
     * Implementación del algoritmo A* (A estrella), una búsqueda informada que
     * combina costo real + heurística para encontrar caminos eficientes.
     *
     * @param inicio vértice de origen
     * @param fin vértice destino
     * @param h función heurística para estimar el costo al destino
     * @return lista con el camino encontrado o null si no existe
     */
    public Lista<String> aStar(String inicio, String fin, Heuristica<String> h) {

        Lista<String> resultado = null;

        if (inicio != null && fin != null) {

            HashSet<String> visitados = new HashSet<>();
            HashMap<String,Integer> gScore = new HashMap<>();
            HashMap<String,String> padre = new HashMap<>();

            for (String v : grafo.vertices()) {
                gScore.put(v, Integer.MAX_VALUE);
            }
            gScore.put(inicio, 0);

            String actual = inicio;

            while (actual != null && resultado == null) {

                if (actual.equals(fin)) {
                    resultado = reconstruirCamino(fin, padre);
                } else {

                    visitados.add(actual);

                    for (String vecino : grafo.obtenerAdyacentes(actual).keySet()) {
                        if (!visitados.contains(vecino)) {

                            int peso = grafo.obtenerArista(actual, vecino);
                            if (gScore.get(actual) != Integer.MAX_VALUE){
                                int tentative = gScore.get(actual) + peso;
                                if (tentative < gScore.get(vecino)) {
                                    gScore.put(vecino, tentative);
                                    padre.put(vecino, actual);
                                }
                            }
                        }
                    }

                    actual = null;
                    int mejorF = Integer.MAX_VALUE;

                    for (String v : grafo.vertices()) {
                        if (!visitados.contains(v)) {
                            int f = gScore.get(v) + h.calcularPuntaje(v, fin);
                            if (f < mejorF) {
                                mejorF = f;
                                actual = v;
                            }
                        }
                    }
                }
            }
        }

        return resultado;
    }

    /**
     * Reconstruye el camino desde el vértice final hacia atrás utilizando el
     * mapa de padres generado por el algoritmo.
     *
     * @param fin vértice destino
     * @param padre mapa que indica el predecesor de cada vértice
     * @return lista con el camino completo desde el inicio al fin
     */
    private Lista<String> reconstruirCamino(String fin, HashMap<String,String> padre) {
        Lista<String> camino = new Lista<>();
        reconstruirRec(fin, padre, camino);
        return camino;
    }

    /**
     * Método recursivo auxiliar para reconstruir el camino.
     *
     * @param actual vértice actual
     * @param padre mapa de padres
     * @param lista lista donde se agregan los vértices del camino
     */
    private void reconstruirRec(String actual, HashMap<String,String> padre, Lista<String> lista) {
        String p = padre.get(actual);
        if (p != null) {
            reconstruirRec(p, padre, lista);
        }
        lista.agregar(actual);
    }
}