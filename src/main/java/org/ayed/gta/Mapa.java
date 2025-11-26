package org.ayed.gta;

import org.ayed.tda.grafo.Grafo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Mapa {
    private char[][] grid;
    private Grafo<String> grafo;
    private int filas;
    private int columnas;

    public Mapa(String ruta) throws IOException{
        cargarMapa(ruta);
        construirGrafo();
    }

    private void cargarMapa(String ruta) throws IOException{
        BufferedReader br = new BufferedReader(new FileReader(ruta));

        String linea = br.readLine();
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
        grafo = new Grafo<>();

        for(int i = 0; i < filas; i++){
            for(int j = 0; j < columnas; j++){
                if (esTransitable(grid[i][j])){
                    grafo.agregarVertice(id(i, j));
                }
            }
        }

        for (int i = 0; i < filas; i++){
            for (int j = 0; j < columnas; j++){
                if (esTransitable(grid[i][j])){
                    agregoSiEsTransitable(i, j, i+1, j);
                    agregoSiEsTransitable(i, j, i, j+1);
                }
            }
        }
    }

    private void agregoSiEsTransitable(int i1, int j1, int i2, int j2){
        if (!fueraDeRango(i2, j2)){
            if (esTransitable(grid[i2][j2])){
                String a = id(i1, j1);
                String b = id(i2, j2);

                int costoAB = costo(grid[i2][j2]);
                int costoBA = costo(grid[i1][j1]);

                grafo.agregarArista(a, b, costoAB);
                grafo.agregarArista(b, a, costoBA);
            }
        }
    }

    public void limpiarRecompensa(Coordenada c){
        int x = c.getX();
        int y = c.getY();
        char[][] g = grid;

        if (g[x][y] == 'M'){
            g[x][y] = 'B';
        }
    }

    private boolean fueraDeRango(int f, int c){
        return f < 0 || f >= filas || c < 0 || c >= columnas;
    }

    private boolean esTransitable(char c){
        return c == 'B' || c == 'R' || c == 'A' || c == 'V' || c == 'M';
    }

    private int costo(char c) {
        return (c == 'R') ? 5 : 1;
    }

    private String id(int f, int c){
        return f + "," + c;
    }

    public Grafo<String> getGrafo(){
        return grafo;
    }

    public char[][] getGrid(){
        return grid;
    }

}
