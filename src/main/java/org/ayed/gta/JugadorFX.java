package org.ayed.gta;

import javafx.scene.input.KeyCode;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class JugadorFX extends Pane {

    private Mapa mapa;
    private Vehiculo vehiculo;
    private RelojJuego reloj;

    private int fila = 0;
    private int columna = 0;

    private Rectangle jugador;
    private final int TAM = 40;

    public JugadorFX(Mapa mapa, Vehiculo vehiculo, RelojJuego reloj) {
        this.mapa = mapa;
        this.vehiculo = vehiculo;
        this.reloj = reloj;

        dibujarMapa();
        crearJugador();

        setFocusTraversable(true);
        setOnKeyPressed(e -> manejarTeclado(e.getCode()));
    }

    private void dibujarMapa() {
        char[][] grid = mapa.getGrid();

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                Rectangle celda = new Rectangle(TAM, TAM);
                celda.setX(j * TAM);
                celda.setY(i * TAM);

                switch (grid[i][j]) {
                    case 'B':
                        celda.setFill(Color.LIGHTGRAY);
                        break;
                    case 'R':
                        celda.setFill(Color.DARKGRAY);
                        break;
                    case 'M':
                        celda.setFill(Color.GOLD);
                        break;
                    default:
                        celda.setFill(Color.BLACK);
                        break;
                }

                getChildren().add(celda);
            }
        }
    }

    private void crearJugador() {
        jugador = new Rectangle(TAM - 10, TAM - 10);
        jugador.setFill(Color.RED);
        actualizarJugador();
        getChildren().add(jugador);
    }

    private void manejarTeclado(KeyCode code) {
        int nuevaFila = fila;
        int nuevaCol = columna;

        if (code == KeyCode.W) nuevaFila--;
        if (code == KeyCode.S) nuevaFila++;
        if (code == KeyCode.A) nuevaCol--;
        if (code == KeyCode.D) nuevaCol++;

        if (puedeMover(nuevaFila, nuevaCol)) {
            fila = nuevaFila;
            columna = nuevaCol;

            int costo = 1;
            Wasd wasd = new Wasd(reloj);
            wasd.procesarMovimiento(vehiculo, costo);

            actualizarJugador();
            System.out.println("Nafta: " + vehiculo.getNivelNafta() +
                    " Tiempo: " + reloj.getMinutos());
        }
    }

    private boolean puedeMover(int f, int c) {
        char[][] g = mapa.getGrid();
        if (f < 0 || f >= g.length || c < 0 || c >= g[0].length) return false;
        return g[f][c] != 'X';
    }

    private void actualizarJugador() {
        jugador.setX(columna * TAM + 5);
        jugador.setY(fila * TAM + 5);
    }
}
