package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.lista.Lista;
import java.util.HashMap;
import java.util.HashSet;

public class RecorridosMinimos {
    private Grafo grafo;
    public RecorridosMinimos(Grafo g) {
        grafo = g;
    }

    public String dijkstra(String inicio, String fin) {
        String resultado = null;

        if (inicio != null && fin != null) {
            resultado = grafo.caminoMinimo(inicio, fin);
        }

        return resultado;
    }

    public String aStar(String inicio, String fin, Heuristica<String> heuristica) {
        String resultado = null;

        if (inicio != null && fin != null) {
            HashSet<String> visitados = new HashSet<>();
            HashMap<String, Integer> gScore = new HashMap<>();
            HashMap<String, String> padres = new HashMap<>();

            gScore.put(inicio, 0);
            resultado = aStarRec(inicio, fin, heuristica, visitados, gScore, padres);
        }

        return resultado;
    }

    private String aStarRec(String actual, String fin,
                            Heuristica<String> heuristica,
                            HashSet<String> visitados,
                            HashMap<String, Integer> gScore,
                            HashMap<String, String> padres) {

        String resultado = null;

        if (actual.equals(fin)) {
            resultado = reconstruirCamino(fin, padres);
        } else {
            visitados.add(actual);

            String mejorVecino = null;
            int mejorF = Integer.MAX_VALUE;

            String[] vertices = grafo.vertices();
            for (int i = 0; i < vertices.length; i++) {
                String vecino = vertices[i];

                if (!visitados.contains(vecino)) {
                    String caminoParcial = grafo.caminoMinimo(actual, vecino);
                    int costoG = (gScore.get(actual) != null ? gScore.get(actual) : 0) + caminoParcial.length();
                    int costoH = heuristica.calcularPuntaje(vecino, fin);
                    int costoF = costoG + costoH;

                    Integer gPrev = gScore.get(vecino);
                    boolean actualizar = (gPrev == null || costoG < gPrev);

                    if (actualizar) {
                        gScore.put(vecino, costoG);
                        padres.put(vecino, actual);
                    }

                    if (costoF < mejorF) {
                        mejorF = costoF;
                        mejorVecino = vecino;
                    }
                }
            }

            if (mejorVecino != null) {
                resultado = aStarRec(mejorVecino, fin, heuristica, visitados, gScore, padres);
            }
        }

        return resultado;
    }

    public String bfs(String inicio, String fin) {
        String resultado = null;
        if (inicio != null && fin != null) {
            HashSet<String> visitados = new HashSet<>();
            Lista<String> cola = new Lista<>();
            HashMap<String, String> padres = new HashMap<>();

            cola.agregar(inicio);
            visitados.add(inicio);

            while (!cola.vacio()) {
                String actual = cola.dato(0); // primero
                cola.eliminar(0);             // eliminarlo de la cola

                if (actual.equals(fin)) {
                    resultado = reconstruirCamino(fin, padres);
                } else {
                    String[] vertices = grafo.vertices();
                    for (int i = 0; i < vertices.length; i++) {
                        String vecino = vertices[i];
                        if (!visitados.contains(vecino) && !grafo.caminoMinimo(actual, vecino).isEmpty()) {
                            cola.agregar(vecino);
                            visitados.add(vecino);
                            padres.put(vecino, actual);
                        }
                    }
                }
            }
        }
        return resultado;
    }

    private String reconstruirCamino(String fin, HashMap<String, String> padres) {
        StringBuilder sb = new StringBuilder();
        reconstruirRec(fin, padres, sb);
        return sb.toString().trim();
    }

    private void reconstruirRec(String actual, HashMap<String, String> padres, StringBuilder sb) {
        String padre = padres.get(actual);
        if (padre != null) {
            reconstruirRec(padre, padres, sb);
        }
        sb.append(actual).append(" ");
    }
}