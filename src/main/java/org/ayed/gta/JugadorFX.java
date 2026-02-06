package org.ayed.gta;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.application.Platform;
import javafx.scene.layout.VBox;
import org.ayed.tda.lista.Lista;
import javafx.scene.control.Button;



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
    private Label labelCreditos;
    private int recompensaDinero;
    private int recompensaCreditos;
    private Runnable volverAGaraje;
    private Runnable volverAMenu;
    private boolean ganoVehiculoExotico = false;
    private Garaje garaje;
    private Lista<Coordenada> recompensasTomadas = new Lista<>();
    private boolean ganoEnRosa = false;
    private int bonusCreditos = 0;
    private Label iconoJugador;
    public interface MiConsumer<T> {
        void accept(T t);
    }
    private MiConsumer<Boolean> finMision;

    /**
     * Constructor de la clase JugadorFX
     * @param mapa El mapa sobre el que se va a mover el jugador, que contiene la informacion sobre el entorno del juego.
     * @param vehiculo El vehiculo que controla el jugador.
     * @param mapaFX El objeto encargado de representar graficamente el mapa y las rutas en la interfaz.
     * @param reloj El reloj del juego que gestiona el paso del tiempo durante la mision.
     * @param garaje El garaje donde el jugador puede agregar vehiculos.
     * @param recompensaDinero La cantidad de dinero que el jugador ganara al completar la mision.
     * @param recompensaCreditos  La cantidad de creditos que el jugador ganara al completar la mision.
     * @param volverAGaraje Funcion que define la accion de volver al garaje.
     * @param volverAMenu Funcion que define la acción de volver al menu principal.
     * @param finMision Funcion que define lo que ocurre cuando la misión ha finalizado.
     */
    public JugadorFX(Mapa mapa, Vehiculo vehiculo, MapaFX mapaFX, RelojJuego reloj, Garaje garaje,
                     int recompensaDinero, int recompensaCreditos, Runnable volverAGaraje,
                     Runnable volverAMenu, MiConsumer<Boolean> finMision) {

        this.mapa = mapa;
        this.vehiculo = vehiculo;
        this.iconoJugador = new Label(obtenerIconoVehiculo());
        this.mapaFX = mapaFX;
        this.reloj = reloj;
        this.garaje = garaje;
        this.recompensaDinero = recompensaDinero;
        this.recompensaCreditos = recompensaCreditos;
        this.volverAGaraje = volverAGaraje;
        this.volverAMenu = volverAMenu;
        this.finMision = finMision;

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

    /**
     * Busca la posición de la salida en el mapa, recorriendo las celdas.
     */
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

    /**
     * Busca la posición del destino en el mapa.
     * @return La coordenada del destino
     */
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

    /**
     * Crea y agrega al Jugador en la interfaz grafica con el icono del vehiculo.
     */
    private void crearJugador() {
        jugador = new Label(obtenerIconoVehiculo());
        jugador.setStyle("-fx-font-size: 28px;");
        getChildren().add(jugador);
    }

    /**
     * Obtiene el icono correspondiente al vehículo del jugador.
     * @return El icono del vehículo del jugador.
     */
    private String obtenerIconoVehiculo() {
        return vehiculo.getIcono();
    }

    /**
     * Crea el HUD, que muestra informacion como el nivel de nafta y el tiempo restante.
     * @return Un contenedor VBox que contiene los elementos gráficos del HUD.
     */
    private VBox crearHUD() {
        labelNafta = new Label();
        labelTiempo = new Label();
        labelNafta.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");
        labelTiempo.setStyle("-fx-font-size: 16px; -fx-text-fill: white; -fx-font-weight: bold;");
        Button btnCargarNafta = new Button("⛽ Cargar nafta");
        btnCargarNafta.setOnAction(e -> {
            vehiculo.cargarNafta(5);
        });
        VBox indicadores = new VBox(10);
        indicadores.setPadding(new Insets(20));
        indicadores.setAlignment(Pos.TOP_CENTER);
        indicadores.getChildren().addAll(labelNafta, labelTiempo, btnCargarNafta);
        actualizarHUD();
        return indicadores;
    }

    /**
     * Actualiza los valores mostrados en el HUD, como la nafta y el tiempo en el reloj.
     */
    private void actualizarHUD() {
        labelNafta.setText("⛽ Nafta: " + vehiculo.getNivelNafta() + "/" + vehiculo.getCapacidadNafta());
        labelTiempo.setText("⏱ Tiempo: " + (int) reloj.getMinutos() + "/" + (int) reloj.getLimiteTiempo());
    }

    /**
     * Dibuja al jugador en la interfaz gráfica en la posición correspondiente.
     */
    private void dibujarJugador() {
        jugador.setLayoutX(columna * TAM + 5);
        jugador.setLayoutY(fila * TAM + 5);
    }

    /**
     * Mueve al jugador en la dirección indicada por la tecla presionada.
     * Aca por cada movimiento el jugador consume nafta, avanza el tiempo y se actualiza la posicion dle jugador.
     * @param e Evento que presionada la tecla determina la dirección en la que se mueve el jugador.
     */
    private void mover(KeyEvent e) {
        if (!terminado) {
            int nuevaFila = fila;
            int nuevaCol = columna;

            switch (e.getCode()) {
                case W:
                    nuevaFila--;
                    break;
                case S:
                    nuevaFila++;
                    break;
                case A:
                    nuevaCol--;
                    break;
                case D:
                    nuevaCol++;
                    break;
            }

            if (puedeMoverse(nuevaFila, nuevaCol)) {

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
            } else {

                System.out.println("Movimiento inválido");
            }
        }
    }

    /**
     * Metodo que le da al jugador una recompensa extra. Esta puede ser creditos o un vehiculo exotico.
     */
    private void darRecompensaRosa() {
        int chance = (int) (Math.random() * 100);
        if (chance < 85) {
            bonusCreditos = 500 + (int) (Math.random() * 500);
            garaje.setCreditos(garaje.getCreditos() + bonusCreditos);
            actualizarHUD();
        } else {
            Vehiculo exotico = crearExoticoAleatorio();
            garaje.agregarVehiculo(exotico);
            ganoVehiculoExotico = true;
        }
    }

    /**
     * Crea un vehículo exótico aleatorio.
     * @return Un vehiculo exotico
     */
    private Vehiculo crearExoticoAleatorio() {
        int r = (int)(Math.random() * 3);
        Vehiculo exotico;
        switch (r) {
            case 0: exotico = new Exotico("Ferrari", 0, 70, 4);break;
            case 1: exotico = new Exotico("BMW", 0, 80, 4); break;
            default: exotico = new Exotico("Bugatti", 0, 100, 4); break;
        }
        return exotico;
    }

    /**
     * Obtiene la etiqueta que muestra el nivel de nafta del jugador.
     * @return La etiqueta label que muestra el nivel de nafta del jugador.
     */
    public Label getLabelNafta() { return labelNafta; }

    /**
     * Obtiene la etiqueta que muestra el tiempo restante
     * @return La etiqueta label que muestra el tiempo restante en la misión.
     */
    public Label getLabelTiempo() { return labelTiempo; }

    /**
     * Finaliza el juego cuando el jugador llega al destino y le muestra un mensaje con lo que gano.
     */
    private void terminarJuego() {
        terminado = true;

        if (ganoEnRosa) darRecompensaRosa();

        finMision.accept(true);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText(
                "¡Llegaste al destino!" +
                        "\nDinero ganado: $" + recompensaDinero +
                        "\nCréditos ganados: " + recompensaCreditos +
                        (bonusCreditos > 0 ? "\nBonus rosa: +" + bonusCreditos + " créditos" : "") +
                        (ganoVehiculoExotico ? "\n¡Ganaste un vehículo exótico rosa!" : "")
        );
        alert.showAndWait();
    }

    /**
     * Finaliza el juego cuando el jugador pierde.
     * @param mensaje El mensaje que se mostrará en la alerta para indicar que el jugador perdió.
     */
    private void perderJuego(String mensaje) {
        terminado = true;
        finMision.accept(false);
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fin del juego");
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }

    /**
     * Verifica si el jugador puede moverse a la posición en el mapa.
     * @param f La fila a la que se desea mover el jugador.
     * @param c La columna a la que se desea mover el jugador.
     * @return True si el jugador puede moverse a la celda indicada, sino false.
     */
    private boolean puedeMoverse ( int f, int c){
        boolean sePuede = true;
        if (f < 0 || f >= mapa.getFilas() || c < 0 || c >= mapa.getColumnas()) {
            sePuede = false;
        } else { char celda = mapa.getCelda(f, c);
            if (celda == 'E') {
                sePuede = false;
            }
        }
        return sePuede; }
}
