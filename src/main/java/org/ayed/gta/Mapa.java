package org.ayed.gta;

import org.ayed.tda.grafo.Grafo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mapa {
    private char[][] grid;
    private Grafo grafo;
    private int filas;
    private int colas;

    public  Mapa(String ruta) throws IOException{
        cargarMapa(ruta);
        construirGrafo();
    }

    private void cargarMapa(String ruta) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader(ruta));

        String linea;
        int contadorFilas = 0;

        linea = br.readLine();
        colas = linea.length();

        filas = 1;
        while ((linea = br.readLine() != null)){
            filas++;
        }
        br.close();


        grid = new char[filas][colas];
        br = new BufferedReader(new FileReader(ruta));
        for (int i = 0; i < filas; i++){
            grid[i] = br.readLine().toCharArray();
        }
        br.close();
    }

    private void construirGrafo(){
        grafo = new Grafo();

        for(int i = 0; i < filas; i++){
            for(int j = 0; j < colas; j++){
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
        }
    }

}
