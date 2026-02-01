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
    private int recompensaDinero;
    private int recompensaCreditos;
    private Runnable volverAGaraje;
    private boolean ganoVehiculoExotico = false;
    private Garaje garaje;
    private Lista<Coordenada> recompensasTomadas = new Lista<>();
    private boolean ganoEnRosa = false;
    private int bonusCreditos = 0;

    public JugadorFX(Mapa mapa, Vehiculo vehiculo, MapaFX mapaFX,
                     RelojJuego reloj, Garaje garaje,
                     int recompensaDinero, int recompensaCreditos, Runnable volverAGaraje) {

        this.mapa = mapa;
        this.vehiculo = vehiculo;
        this.mapaFX = mapaFX;
        this.reloj = reloj;
        this.garaje = garaje;
        this.recompensaDinero = recompensaDinero;
        this.recompensaCreditos = recompensaCreditos;
        this.volverAGaraje = volverAGaraje;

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
        return vehiculo.getIcono();
    }

    private void crearHUD() {
        labelNafta = new Label();
        labelTiempo = new Label();

        labelNafta.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");
        labelTiempo.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");

        labelNafta.setLayoutX(10);
        labelNafta.setLayoutY(10);
        labelTiempo.setLayoutX(10);
        labelTiempo.setLayoutY(30);

        getChildren().addAll(labelNafta, labelTiempo);
        actualizarHUD();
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
        if (terminado) return;

        int nuevaFila = fila;
        int nuevaCol = columna;

        switch (e.getCode()) {
            case W: nuevaFila--; break;
            case S: nuevaFila++; break;
            case A: nuevaCol--; break;
            case D: nuevaCol++; break;
        }

        if (!puedeMoverse(nuevaFila, nuevaCol)) return;

        vehiculo.consumirNaftaPorMovimiento();
        vehiculo.sumarKilometro();

        char celdaActual = mapa.getCelda(nuevaFila, nuevaCol);
        double tiempoMovimiento = (celdaActual == 'T') ? 5 : 1;
        reloj.avanzar(tiempoMovimiento);

        Coordenada pos = new Coordenada(nuevaFila, nuevaCol);
        boolean yaTomada = false;
        for (int i = 0; i < recompensasTomadas.tamanio(); i++) {
            if (recompensasTomadas.dato(i).equals(pos)) yaTomada = true;
        }

        if (!yaTomada && celdaActual == 'R') {
            recompensasTomadas.agregar(pos);
        }

        fila = nuevaFila;
        columna = nuevaCol;
        dibujarJugador();
        if (mapa.getCelda(fila, columna) == 'R') {
            ganoEnRosa = true;
        }

        gps.moverA(new Coordenada(fila, columna));
        Lista<Coordenada> ruta = gps.getRutaOptima("dijkstra", null);
        mapaFX.mostrarRuta(ruta);

        if (vehiculo.getNivelNafta() <= 0) {
            perderJuego("Te quedaste sin nafta 😢");
        } else if (reloj.tiempoAgotado()) {
            perderJuego("Se acabó el tiempo ⏱");
        } else if (celdaActual == 'D') {
            terminarJuego();
        }

        actualizarHUD();
    }
    private void darRecompensaRosa() {
        int chance = (int) (Math.random() * 100);

        if (chance < 85) {
            bonusCreditos = 500 + (int)(Math.random() * 500);
            garaje.setCreditos(garaje.getCreditos() + bonusCreditos);
        } else {
            Vehiculo exotico = crearExoticoAleatorio();
            garaje.agregarVehiculo(exotico);
            ganoVehiculoExotico = true;
        }
    }
    private Vehiculo crearExoticoAleatorio() {
        int r = (int)(Math.random() * 3);
        Vehiculo exotico;
        switch (r) {
            case 0:
                exotico = new Exotico("Ferrari", 0, 70, 4);
                break;
            case 1:
                exotico = new Exotico("Lamborghini", 0, 80, 4);
                break;
            default:
                exotico = new Exotico("Bugatti", 0, 100, 4);
                break;
        }
        return exotico;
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
            garaje.setCreditos(garaje.getCreditos() + recompensaCreditos);
            if (ganoEnRosa) {
                darRecompensaRosa();
            }
        }

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText(
                        "¡Llegaste al destino!" +
                        "\nDinero ganado: $" + recompensaDinero +
                        "\nCréditos ganados: " + recompensaCreditos +
                        (bonusCreditos > 0 ? "\nBonus rosa: +" + bonusCreditos + " créditos" : "")
                        + (ganoVehiculoExotico ? "\n¡Ganaste un vehículo exótico rosa!" : "")
        );
        alert.showAndWait();

        volverAGaraje.run();
    }

    private void perderJuego(String mensaje) {
        terminado = true;

        if (garaje != null) {
            int penalizacion = recompensaCreditos;

            int nuevosCreditos = garaje.getCreditos() - penalizacion;

            if (nuevosCreditos < 0) {
                nuevosCreditos = 0;
            }

            garaje.setCreditos(nuevosCreditos);
        }

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText(
                mensaje +
                        "\nPerdiste " + recompensaCreditos + " créditos"
        );
        alert.showAndWait();

        volverAGaraje.run();
    }

        private boolean puedeMoverse ( int f, int c){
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

