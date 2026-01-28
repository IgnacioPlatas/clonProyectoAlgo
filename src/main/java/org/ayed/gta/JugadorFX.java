package org.ayed.gta;

import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.application.Platform;

public class JugadorFX extends Pane {

    private Mapa mapa;
    private Vehiculo vehiculo;

    private int fila;
    private int columna;

    private final int TAM = 40;

    private Label jugador;

    private boolean terminado = false; //para frenar el juego

    public JugadorFX(Mapa mapa, Vehiculo vehiculo) {
        this.mapa = mapa;
        this.vehiculo = vehiculo;

        buscarSalida();

        setPrefSize(mapa.getColumnas() * TAM, mapa.getFilas() * TAM);

        crearJugador();
        dibujarJugador();

        setFocusTraversable(true);
        setOnKeyPressed(this::mover);
    }

    private void buscarSalida() {
        for (int f = 0; f < mapa.getFilas(); f++) {
            for (int c = 0; c < mapa.getColumnas(); c++) {
                if (mapa.getCelda(f, c) == 'S') {
                    fila = f;
                    columna = c;
                }
            }
        }
    }

    private void crearJugador() {
        jugador = new Label(obtenerIconoVehiculo());
        jugador.setStyle("-fx-font-size: 28px;");
        getChildren().add(jugador);
    }

    private String obtenerIconoVehiculo() {
        String icono = "🚗";

        if (vehiculo instanceof Moto) {
            icono = "🏍️";
        } else if (vehiculo instanceof Exotico) {
            icono = "🏎️";
        }

        return icono;
    }

    private void dibujarJugador() {
        jugador.setLayoutX(columna * TAM + 5);
        jugador.setLayoutY(fila * TAM + 5);
    }

    public void setPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
        dibujarJugador();
    }

    private void mover(KeyEvent e) {

        boolean puedeMover = true;

        if (terminado) {
            puedeMover = false;
        }

        if (puedeMover) {
            int nuevaFila = fila;
            int nuevaCol = columna;

            switch (e.getCode()) {
                case W: nuevaFila--; break;
                case S: nuevaFila++; break;
                case A: nuevaCol--; break;
                case D: nuevaCol++; break;
            }

            if (puedeMoverse(nuevaFila, nuevaCol)) {
                fila = nuevaFila;
                columna = nuevaCol;
                dibujarJugador();

                if (mapa.getCelda(fila, columna) == 'D') {
                    terminarJuego();
                }
            }
        }
    }

    private void terminarJuego() {
        terminado = true;

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText("¡Llegaste al destino!");

        alert.showAndWait();

        Platform.exit(); //cierra el juego
    }

    private boolean puedeMoverse(int f, int c) {
        boolean sePuede = true;

        if (f < 0 || f >= mapa.getFilas() || c < 0 || c >= mapa.getColumnas()) {
            sePuede = false;
        } else {
            char celda = mapa.getCelda(f, c);
            if (celda == 'E') {
                sePuede = false;
            }
        }

        return sePuede;
    }
}
