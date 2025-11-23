package org.ayed.gta;

import java.util.HashMap;
import java.util.HashSet;

public class Grafo {
    private HashMap<String, HashMap<String, Integer>> adyacencia;

    public Grafo(){
        adyacencia = new HashMap<>();
    }

    public void agregarVertice(String v){
        if (!adyacencia.containsKey(v)){
            adyacencia.put(v, new HashMap<>());
        }
    }

    public void agregarArista(String origen, String destino, int peso){
        adyacencia.get(origen).put(destino, peso);
    }

    public String[] vertices(){
        return adyacencia.keySet().toArray(new String[0]);
    }

    public String caminoMinimo(String inicio, String fin){
        HashMap<String, Integer> dist = new HashMap<>();
        HashMap<String, String> previo = new HashMap<>();
        HashSet<String> visitados = new HashSet<>();

        for(String v: adyacencia.keySet()){
            dist.put(v, Integer.MAX_VALUE);
            previo.put(v, null);
        }

        dist.put(inicio, 0);
        boolean continuar = true;
        while(visitados.size() < adyacencia.size() && continuar){
            String actual = obtenerMinimo(dist, visitados);
            if (actual == null) {
                continuar = false;
            } else {
                visitados.add(actual);

                if (actual.equals(fin)) {
                    continuar = false;
                } else {
                    for (String vecino : adyacencia.get(actual).keySet()){
                        int nuevo = dist.get(actual) + adyacencia.get(actual).get(vecino);
                        if(nuevo < dist.get(vecino)){
                            dist.put(vecino, nuevo);
                            previo.put(vecino, actual);
                        }
                    }
                }
            }
        }

        return reconstruirCamino(fin, previo);
    }

    private String obtenerMinimo(HashMap<String, Integer> dist, HashSet<String> visitados){
        String minNodo = null;
        int minDist = Integer.MAX_VALUE;

        for (String v: dist.keySet()){
            if(!visitados.contains(v) && dist.get(v) < minDist){
                minDist = dist.get(v);
                minNodo = v;
            }
        }

        return minNodo;
    }

    private String reconstruirCamino(String fin, HashMap<String, String> previo){
        StringBuilder sb = new StringBuilder();
        String actual = fin;
        while(actual != null){
            sb.insert(0, actual + " ");
            actual = previo.get(actual);
        }
        return sb.toString().trim();
    }
}
