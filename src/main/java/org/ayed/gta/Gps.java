package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;

public class Gps {

    private Coordenada posicionActual;
    private Coordenada destino;
    private Grafo grafo;
    private RecorridosMinimos recorridos;

    public Gps(Coordenada posicionInicial, Grafo g) {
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
        String ruta = null;

        if (destino != null) {
            String inicio = coordToId(posicionActual);
            String fin = coordToId(destino);
            ruta = recorridos.dijkstra(inicio, fin);
        }

        return ruta;
    }

    public String calcularRutaAEstrella(Heuristica<String> h) {
        String ruta = null;

        if (destino != null) {
            String inicio = coordToId(posicionActual);
            String fin = coordToId(destino);
            ruta = recorridos.aStar(inicio, fin, h);
        }

        return ruta;
    }

    public boolean llegoAlDestino() {
        boolean llego = false;

        if (destino != null) {
            if (posicionActual.distanciaA(destino) == 0) {
                llego = true;
            }
        }

        return llego;
    }

    public int distanciaDirecta() {
        int r = -1;

        if (destino != null) {
            r = posicionActual.distanciaA(destino);
        }

        return r;
    }

    public String toString() {
        return "GPS[pos=" + posicionActual + ", dest=" + destino + "]";
    }
}