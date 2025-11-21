package org.ayed.gta;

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
        
    }

}
