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

    /**
     * Constructor.
     * Crea un mapa a partir de un archivo de texto.
     * El archivo debe representar la grilla del mapa,
     * donde cada carácter indica el tipo de celda.
     *
     * @param ruta ruta del archivo de mapa
     * @throws IOException si el archivo no puede ser leído
     */
    public Mapa(String ruta) throws IOException{
        cargarMapa(ruta);
        generarElementosAleatorios();
        construirGrafo();
    }

    /**
     * Carga la grilla de caracteres desde un archivo de texto.
     * Cada línea representa una fila del mapa.
     *
     * @param ruta archivo desde donde se carga el mapa
     * @throws IOException si ocurre un error al leer el archivo
     */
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

    /**
     * Construye el grafo basado en la grilla cargada.
     * Se agregan vértices por cada celda transitable,
     * y aristas bidireccionales entre celdas vecinas transitables.
     */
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
    /**
     * Agrega una arista bidireccional entre dos celdas si ambas son transitables.
     *
     * @param i1 fila inicial
     * @param j1 columna inicial
     * @param i2 fila destino
     * @param j2 columna destino
     */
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

    /**
     * Limpia la recompensa de la celda si contiene una 'M'.
     * La celda se transforma en 'B' (bloque común).
     *
     * @param c coordenada donde se limpiará la recompensa
     */
    public void limpiarRecompensa(Coordenada c){
        int x = c.getX();
        int y = c.getY();
        char[][] g = grid;

        if (g[x][y] == 'M'){
            g[x][y] = 'B';
        }
    }

    /**
     * Determina si una celda está fuera del rango de la grilla.
     *
     * @param f fila
     * @param c columna
     * @return true si está fuera de la grilla, false si está dentro
     */
    private boolean fueraDeRango(int f, int c){
        return f < 0 || f >= filas || c < 0 || c >= columnas;
    }

    /**
     * Indica si un carácter del mapa representa una celda transitable.
     *
     * @param c carácter de la celda
     * @return true si es transitable, false si es un obstáculo
     */
    private boolean esTransitable(char c){
        return c == 'C' || c == 'T' || c == 'R' || c == 'S' || c == 'D';
    }

    /**
     * Devuelve el costo de transitar por una celda según su tipo.
     *
     * @param c carácter que representa el tipo de celda
     * @return costo entero del movimiento
     */
    private int costo(char c) {
        return (c == 'R') ? 5 : 1;
    }

    /**
     * Devuelve una representación en String para identificar una celda en el grafo.
     *
     * @param f fila
     * @param c columna
     * @return identificación en formato "fila,columna"
     */
    private String id(int f, int c){
        return f + "," + c;
    }

    /**
     * Devuelve el grafo construido a partir del mapa.
     *
     * @return grafo del mapa
     */
    public Grafo<String> getGrafo(){
        return grafo;
    }

    /**
     * Devuelve la grilla completa del mapa.
     *
     * @return matriz de caracteres que representa el mapa
     */
    public char[][] getGrid(){
        return grid;
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    private void generarElementosAleatorios() {

        // 1. Contar cuántas celdas 'C' hay
        int cant = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (grid[i][j] == 'C') {
                    cant++;
                }
            }
        }

        Coordenada[] libres = new Coordenada[cant];
        int k = 0;

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (grid[i][j] == 'C') {
                    libres[k] = new Coordenada(i, j);
                    k++;
                }
            }
        }


        int iSalida = (int)(Math.random() * cant);

        int iDestino;
        do {
            iDestino = (int)(Math.random() * cant);
        } while (iDestino == iSalida);

        int iRecompensa;
        do {
            iRecompensa = (int)(Math.random() * cant);
        } while (iRecompensa == iSalida || iRecompensa == iDestino);

        Coordenada salida = libres[iSalida];
        Coordenada destino = libres[iDestino];
        Coordenada recompensa = libres[iRecompensa];

        grid[salida.getX()][salida.getY()] = 'S';
        grid[destino.getX()][destino.getY()] = 'D';
        grid[recompensa.getX()][recompensa.getY()] = 'R';


        int cantidadTransito = cant / 6;

        int puestos = 0;
        while (puestos < cantidadTransito) {
            int iT = (int)(Math.random() * cant);
            Coordenada t = libres[iT];

            int x = t.getX();
            int y = t.getY();

            if (grid[x][y] == 'C') { // solo si sigue siendo calle
                grid[x][y] = 'T';
                puestos++;
            }
        }
    }
    public char getCelda(int fila, int columna) {
        if (fueraDeRango(fila, columna)) {
            throw new IndexOutOfBoundsException("Celda fuera del mapa");
        }
        return grid[fila][columna];
    }

    public void setCelda(int fila, int columna, char valor) {
        if (fueraDeRango(fila, columna)) {
            throw new IndexOutOfBoundsException("Celda fuera del mapa");
        }
        grid[fila][columna] = valor;
    }

}
