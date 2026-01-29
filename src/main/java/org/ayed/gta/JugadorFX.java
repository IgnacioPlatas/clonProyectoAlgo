package org.ayed.gta;

import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.application.Platform;
import org.ayed.tda.lista.Lista;

public class JugadorFX extends Pane {

    private Mapa mapa;
    private MapaFX mapaFX;
    private Vehiculo vehiculo;
    private RelojJuego reloj;
    private Gps gps;
    private Coordenada destino;
    private int fila;
    private int columna;
    private final int TAM = 40;
    private Label jugador;
    private boolean terminado = false;
    private Label labelNafta;
    private Label labelTiempo;
    private int creditosGanados = 0;
    private boolean ganoVehiculoExotico = false;
    private Garaje garaje;
    private Lista<Coordenada> recompensasTomadas = new Lista<>();

    public JugadorFX(Mapa mapa, Vehiculo vehiculo, MapaFX mapaFX, RelojJuego reloj, Garaje garaje) {
        this.mapa = mapa;
        this.vehiculo = vehiculo;
        this.mapaFX = mapaFX;
        this.reloj = reloj;
        this.garaje = garaje;

        buscarSalida();
        destino = buscarDestino();
        gps = new Gps(new Coordenada(fila, columna), mapa.getGrafo());
        gps.setDestino(destino);
        Lista<Coordenada> rutaInicial = gps.getRutaOptima("dijkstra", null);
        mapaFX.mostrarRuta(rutaInicial);

        setPrefSize(mapa.getColumnas() * TAM, mapa.getFilas() * TAM);

        crearJugador();
        crearHUD();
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

    private Coordenada buscarDestino() {
        Coordenada destino = null;

        for (int f = 0; f < mapa.getFilas(); f++) {
            for (int c = 0; c < mapa.getColumnas(); c++) {
                if (mapa.getCelda(f, c) == 'D') {
                    destino = new Coordenada(f, c);
                }
            }
        }

        return destino;
    }

    private void crearJugador() {
        jugador = new Label(obtenerIconoVehiculo());
        jugador.setStyle("-fx-font-size: 28px;");
        getChildren().add(jugador);
    }

    private String obtenerIconoVehiculo() {
        String icono = "🚗"; // valor por defecto

        if (vehiculo instanceof Moto) {
            icono = "🏍️";
        } else if (vehiculo instanceof Exotico) {
            icono = "🏎️";
        }

        return icono;
    }

    private void crearHUD() {
        labelNafta = new Label("⛽ Nafta: " + vehiculo.getNivelNafta() + "/" + vehiculo.getCapacidadNafta());
        labelTiempo = new Label("⏱ Tiempo: " + reloj.getMinutos() + "/" + reloj.getLimiteTiempo());
        labelNafta.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");
        labelTiempo.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");
        labelNafta.setLayoutX(10);
        labelNafta.setLayoutY(10);
        labelTiempo.setLayoutX(10);
        labelTiempo.setLayoutY(30);
        getChildren().addAll(labelNafta, labelTiempo);
    }

    private void actualizarHUD() {
        labelNafta.setText("⛽ Nafta: " + vehiculo.getNivelNafta() + "/" + vehiculo.getCapacidadNafta());
        labelTiempo.setText("⏱ Tiempo: " + (int) reloj.getMinutos() + "/" + (int) reloj.getLimiteTiempo());
    }

    private void dibujarJugador() {
        jugador.setLayoutX(columna * TAM + 5);
        jugador.setLayoutY(fila * TAM + 5);
    }

    private void mover(KeyEvent e) {
        if (!terminado) {

            int nuevaFila = fila;
            int nuevaCol = columna;

            // switch "viejo"
            switch (e.getCode()) {
                case W: nuevaFila--; break;
                case S: nuevaFila++; break;
                case A: nuevaCol--; break;
                case D: nuevaCol++; break;
            }

            if (puedeMoverse(nuevaFila, nuevaCol)) {

                // ⛽ nafta y km
                vehiculo.consumirNaftaPorMovimiento();
                vehiculo.sumarKilometro();

                // ⏱ tiempo según congestión
                char celdaActual = mapa.getGrid()[nuevaFila][nuevaCol];
                double tiempoMovimiento = (celdaActual == 'T') ? 5 : 1;
                reloj.avanzar(tiempoMovimiento);

                // 💰 recompensas
                Coordenada pos = new Coordenada(nuevaFila, nuevaCol);
                boolean yaTomada = false;
                for (int i = 0; i < recompensasTomadas.tamanio(); i++) {
                    yaTomada = yaTomada || recompensasTomadas.dato(i).equals(pos);
                }

                if (!yaTomada && celdaActual == 'R') {
                    creditosGanados += 100;
                    recompensasTomadas.agregar(pos);

                    if (!ganoVehiculoExotico && (fila + columna) % 7 == 0) {
                        ganoVehiculoExotico = true;
                    }
                }

                // actualizar posición
                fila = nuevaFila;
                columna = nuevaCol;
                dibujarJugador();
                gps.moverA(new Coordenada(fila, columna));
                Lista<Coordenada> ruta = gps.getRutaOptima("dijkstra", null);
                mapaFX.mostrarRuta(ruta);

                // fin de juego
                if (vehiculo.getNivelNafta() <= 0) {
                    perderJuego("Te quedaste sin nafta 😢");
                } else if (reloj.tiempoAgotado()) {
                    perderJuego("Se acabó el tiempo ⏱");
                } else if (celdaActual == 'D') {
                    terminarJuego();
                }

                actualizarHUD();
            }
        }
    }
    public Label getLabelNafta() {
        return labelNafta;
    }

    public Label getLabelTiempo() {
        return labelTiempo;
    }

    private void terminarJuego() {
        terminado = true;

        if (garaje != null) {
            garaje.setCreditos(garaje.getCreditos() + creditosGanados);
            if (ganoVehiculoExotico) {
                garaje.agregarVehiculo(new Exotico("Exotico Recompensa", 0, 50, 4));
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText("¡Llegaste al destino!\nCréditos ganados: " + creditosGanados +
                (ganoVehiculoExotico ? "\n¡Obtuviste un vehículo exótico!" : ""));
        alert.showAndWait();
        Platform.exit();
    }

    private void perderJuego(String mensaje) {
        terminado = true;
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
        Platform.exit();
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
