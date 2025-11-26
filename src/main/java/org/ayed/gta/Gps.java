package org.ayed.gta;

import org.ayed.tda.grafo.Heuristica;
import org.ayed.tda.grafo.Grafo;
import org.ayed.tda.lista.Lista;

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

    public Lista<Coordenada> calcularRutaDijkstra() {
        Lista<Coordenada> vacia = new Lista<>();
        if (destino == null) return vacia;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        Lista<String> rutaIds = recorridos.dijkstra(inicio, fin);
        return convertirLista(rutaIds);
    }

    public Lista<Coordenada> calcularRutaAEstrella(Heuristica<String> h) {
        Lista<Coordenada> vacia = new Lista<>();
        if (destino == null) return vacia;
        String inicio = coordToId(posicionActual);
        String fin = coordToId(destino);
        Lista<String> rutaIds = recorridos.aStar(inicio, fin, h);
        return convertirLista(rutaIds);
    }

    public boolean llegoAlDestino() {
        return destino != null && posicionActual.distanciaA(destino) == 0;
    }

    public int distanciaDirecta() {
        return (destino == null) ? -1 : posicionActual.distanciaA(destino);
    }

    public Lista<Coordenada> getRutaOptimaDijkstra(){
        return calcularRutaDijkstra();
    }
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