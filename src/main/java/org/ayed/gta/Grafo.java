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
        
    }
}
