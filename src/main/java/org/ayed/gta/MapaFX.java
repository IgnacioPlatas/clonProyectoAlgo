package org.ayed.gta;

import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.ayed.gta.Mapa;

public class MapaFX extends GridPane {

    private Mapa mapa;
    private Rectangle[][] celdas;
    private static final int TAM = 30;

    public MapaFX(Mapa mapa) {
        this.mapa = mapa;
        dibujar();
    }

    private void dibujar() {
        char[][] grid = mapa.getGrid();
        int filas = grid.length;
        int columnas = grid[0].length;

        celdas = new Rectangle[filas][columnas];

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Rectangle r = new Rectangle(TAM, TAM);
                r.setStroke(Color.BLACK);

                char tipo = grid[i][j];

                switch (tipo) {
                    case 'B':
                        r.setFill(Color.LIGHTGRAY);
                        break;
                    case 'R':
                        r.setFill(Color.DARKGRAY);
                        break;
                    case 'A':
                        r.setFill(Color.GREEN);
                        break;
                    case 'V':
                        r.setFill(Color.BLUE);
                        break;
                    case 'M':
                        r.setFill(Color.GOLD);
                        break;
                    default:
                        r.setFill(Color.BLACK);
                        break;
                }

                celdas[i][j] = r;
                this.add(r, j, i); // columna, fila
            }
        }
    }

    public void actualizar() {
        char[][] grid = mapa.getGrid();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                char tipo = grid[i][j];

                switch (tipo) {
                    case 'B':
                        celdas[i][j].setFill(Color.LIGHTGRAY);
                        break;
                    case 'R':
                        celdas[i][j].setFill(Color.DARKGRAY);
                        break;
                    case 'A':
                        celdas[i][j].setFill(Color.GREEN);
                        break;
                    case 'V':
                        celdas[i][j].setFill(Color.BLUE);
                        break;
                    case 'M':
                        celdas[i][j].setFill(Color.GOLD);
                        break;
                    default:
                        celdas[i][j].setFill(Color.BLACK);
                        break;
                }
            }
        }
    }
}