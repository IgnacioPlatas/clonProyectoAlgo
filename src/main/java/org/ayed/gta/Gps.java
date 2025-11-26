package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.grafo.Grafo;

public class Gps {

    private Coordenada posicionActual;
    private Coordenada destino;
    private Grafo<String> grafo;
    private RecorridosMinimos recorridos;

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

    public String calcularRutaDijkstra() {
        if (destino == null) return null;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        return recorridos.dijkstra(inicio, fin);
    }

    public String calcularRutaAEstrella(Heuristica<String> h) {
        if (destino == null) return null;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        return recorridos.aStar(inicio, fin, h);
    }

    public boolean llegoAlDestino() {
        return destino != null && posicionActual.distanciaA(destino) == 0;
    }

    public int distanciaDirecta() {
        return (destino == null) ? -1 : posicionActual.distanciaA(destino);
    }

    @Override
    public String toString() {
        return "GPS[pos=" + posicionActual + ", dest=" + destino + "]";
    }
}