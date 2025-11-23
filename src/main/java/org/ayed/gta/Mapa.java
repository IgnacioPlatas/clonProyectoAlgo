package org.ayed.gta;

import org.ayed.tda.grafo.Grafo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mapa {
    private char[][] grid;
    private Grafo grafo;
    private int filas;
    private int columnas;

    public  Mapa(String ruta) throws IOException{
        cargarMapa(ruta);
        construirGrafo();
    }

    private void cargarMapa(String ruta) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader(ruta));

        String linea;
        int contadorFilas = 0;

        linea = br.readLine();
        columnas = linea.length();

        filas = 1;
        while ((linea = br.readLine()) != null){
            filas++;
        }
        br.close();


        grid = new char[filas][columnas];
        br = new BufferedReader(new FileReader(ruta));
        for (int i = 0; i < filas; i++){
            grid[i] = br.readLine().toCharArray();
        }
        br.close();
    }

    private void construirGrafo(){
        grafo = new Grafo();

        for(int i = 0; i < filas; i++){
            for(int j = 0; j < columnas; j++){
                if (esTransitable(grid[i][j])){
                    String nodoActual = id(i, j);
                    grafo.agregarVertice(nodoActual);

                    agregoSiEsTransitable(i, j, i+1, j);
                    agregoSiEsTransitable(i, j, i-1, j);
                    agregoSiEsTransitable(i, j, i, j+1);
                    agregoSiEsTransitable(i, j, i, j-1);
                }
            }
        }
    }

    private void agregoSiEsTransitable(int i1, int j1, int i2, int j2){
        if (!fueraDeRango(i2, j2) && esTransitable(grid[i2][j2])){
            grafo.agregarArista(id(i1, j1), id(i2,j2), costo(grid[i2][j2]));
        }
    }

    private boolean fueraDeRango(int f, int c){
        return f < 0 || f >= filas || c < 0 || c >= columnas;
    }

    private boolean esTransitable(char c){
        return c == 'B' || c == 'R' || c == 'A' || c == 'V' || c == 'M';
    }

    private int costo(char c) {
        switch (c) {
            case 'R':
                return 5;
            default:
                return 1;
        }
    }

    private String id(int f, int c){
        return f + "," + c;
    }

    public Grafo getGrafo(){
        return grafo;
    }

    public char[][] getGrid(){
        return grid;
    }

}
