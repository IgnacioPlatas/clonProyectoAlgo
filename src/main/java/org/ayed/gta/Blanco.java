package org.ayed.gta;

public class Blanco {

    private int fila;
    private int columna;
    private String nodo;   // ID del grafo, ejemplo "5,12"

    /**
     * Crea un blanco en la posición dada del mapa.
     *
     * @param fila    Fila dentro del mapa.
     * @param columna Columna dentro del mapa.
     */
    public Blanco(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        this.nodo = fila + "," + columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    /**
     * Devuelve el identificador exacto del grafo
     * correspondiente a este blanco.
     *
     * @return ID de nodo del grafo, en el formato "f,c".
     */
    public String getNodo() {
        return nodo;
    }

    @Override
    public String toString() {
        return "Blanco(" + fila + "," + columna + ")";
    }
}