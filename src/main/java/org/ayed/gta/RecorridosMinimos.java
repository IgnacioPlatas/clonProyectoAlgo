package org.ayed.gta;

import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.lista.Lista;
import java.util.HashMap;
import java.util.HashSet;

public class RecorridosMinimos {
    private Grafo<String> grafo;
    public RecorridosMinimos(Grafo<String> g){
        grafo = g;
    }

    public String bfs(String inicio, String fin){
        if (inicio == null || fin == null) return null;

        HashSet<String> visitados = new HashSet<>();
        Lista<String> cola = new Lista<>();
        HashMap<String,String> padre = new HashMap<>();

        cola.agregar(inicio);
        visitados.add(inicio);

        while (!cola.vacio()){
            String actual = cola.dato(0);
            cola.eliminar(0);

            if (actual.equals(fin)){
                return reconstruirCamino(fin, padre);
            }

            for (String vecino : grafo.obtenerAdyacentes(actual).keySet()){
                if (!visitados.contains(vecino)){
                    visitados.add(vecino);
                    padre.put(vecino, actual);
                    cola.agregar(vecino);
                }
            }
        }

        return null;
    }

    public String dijkstra(String inicio, String fin) {
        String resultado = null;

        if (inicio == null || fin == null) return null;

        HashMap<String, Integer> dist = new HashMap<>();
        HashMap<String, String> padre = new HashMap<>();
        HashSet<String> visitados = new HashSet<>();

        for(String v : grafo.vertices()){
            dist.put(v, Integer.MAX_VALUE);
        }

        dist.put(inicio, 0);
        String actual = inicio;
        while(actual != null){
            if (actual.equals(fin)) {
                return reconstruirCamino(fin, padre);
            }
            visitados.add(actual);
            for (String vecino : grafo.obtenerAdyacentes(actual).keySet()){
                int peso = grafo.obtenerArista(actual, vecino);
                int nuevaDist = dist.get(actual) + peso;
                if(nuevaDist < dist.get(vecino)){
                    dist.put(vecino, nuevaDist);
                    padre.put(vecino, actual);
                }
            }

            actual = null;
            int mejor = Integer.MAX_VALUE;
            for (String v : grafo.vertices()){
                if (!visitados.contains(v) && dist.get(v) < mejor){
                    mejor = dist.get(v);
                    actual = v;
                }
            }
        }

        return null;
    }

    public String aStar(String inicio, String fin, Heuristica<String> h) {

        if (inicio == null || fin == null) return null;

        HashSet<String> visitados = new HashSet<>();
        HashMap<String,Integer> gScore = new HashMap<>();
        HashMap<String,String> padre = new HashMap<>();

        for (String v : grafo.vertices()) {
            gScore.put(v, Integer.MAX_VALUE);
        }
        gScore.put(inicio, 0);

        String actual = inicio;

        while (actual != null) {

            if (actual.equals(fin)) {
                return reconstruirCamino(fin, padre);
            }

            visitados.add(actual);

            for (String vecino : grafo.obtenerAdyacentes(actual).keySet()) {
                if (!visitados.contains(vecino)) {

                    int peso = grafo.obtenerArista(actual, vecino);
                    int tentative = gScore.get(actual) + peso;

                    if (tentative < gScore.get(vecino)) {
                        gScore.put(vecino, tentative);
                        padre.put(vecino, actual);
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

        return null;
    }

    private String reconstruirCamino(String fin, HashMap<String,String> padres) {
        StringBuilder sb = new StringBuilder();
        reconstruirRec(fin, padres, sb);
        return sb.toString().trim();
    }

    private void reconstruirRec(String actual, HashMap<String,String> padres, StringBuilder sb) {
        String p = padres.get(actual);
        if (p != null) {
            reconstruirRec(p, padres, sb);
        }
        sb.append(actual).append(" ");
    }
}