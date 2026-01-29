package org.ayed;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.layout.Pane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.ayed.gta.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class Main extends Application {

    private Garaje garaje;

    @Override
    public void start(Stage stage) {
        Scene menu = crearMenu(stage);
        stage.setTitle("GTA MISIONES");
        stage.setScene(menu);
        stage.show();
    }

    private Scene crearMenu(Stage stage) {
        Label titulo = new Label("GTA MISIONES");
        Button botonNueva = new Button("Nueva Partida");
        Button botonCargar = new Button("Cargar Partida");
        Button botonSalir = new Button("Salir");

        botonNueva.setOnAction(e -> iniciarPartidaNueva(stage));

        botonCargar.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.getExtensionFilters().add(
                    new FileChooser.ExtensionFilter("Archivos de partida", "*.txt")
            );

            File archivo = fileChooser.showOpenDialog(stage);
            if (archivo != null) {
                cargarPartida(stage, archivo);
            }
        });

        botonSalir.setOnAction(e -> stage.close());

        VBox root = new VBox(20, titulo, botonNueva, botonCargar, botonSalir);
        root.setAlignment(Pos.CENTER);
        return new Scene(root, 600, 400);
    }
    // PARTIDA NUEVA
    private void iniciarPartidaNueva(Stage stage) {
        garaje = new Garaje();
        garaje.setCreditos(500);

        garaje.agregarVehiculo(new Exotico("Lambo", 1000, 50, 4));
        garaje.agregarVehiculo(new Moto("Yamaha", 500, 30, 2));

        abrirGaraje(stage);
    }


    private void abrirGaraje(Stage stage) {
        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);

        Label titulo = new Label("GARAJE");
        Label creditos = new Label("Créditos: $" + garaje.getCreditos());

        ListView<String> vehiculos = new ListView<>();
        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++){
            vehiculos.getItems().add(garaje.getVehiculos().dato(i).toString());
        }

        Button jugar = new Button("Jugar misión");
        jugar.setOnAction(e -> dificultasMision(stage));

        root.getChildren().addAll(titulo, creditos, vehiculos, jugar);
        stage.setScene(new Scene(root, 600, 400));
    }

    private void dificultasMision(Stage stage){
        Label titulo = new Label("Dificultad de la Mision");
        Button facil = new Button("Mision Facil");
        Button moderada = new Button("Mision moderada");
        Button dificil = new Button("Mision dificil");

        facil.setOnAction(e -> iniciarJuego(stage, "FACIL"));
        moderada.setOnAction(e -> iniciarJuego(stage, "MODERADA"));
        dificil.setOnAction(e -> iniciarJuego(stage, "DIFICIL"));

        VBox root = new VBox(20, titulo, facil, moderada, dificil);
        root.setAlignment(Pos.CENTER);
        Scene escena = new Scene(root, 600, 400);
        stage.setScene(escena);
    }

    // JUEGO
    private void iniciarJuego(Stage stage, String dificultad) {
        try {
            Mapa mapa;
            switch (dificultad){
                case "FACIL":
                    mapa = new Mapa("mapa.txt");
                    break;
                case "MODERADA":
                    mapa = new Mapa("mapa.txt");
                    break;
                case "DIFICIL":
                    mapa = new Mapa("mapa.txt");
                    break;
                default:
                    throw new IllegalArgumentException("Dificultad no valida");
            }

            Vehiculo vehiculo = garaje.getVehiculos().dato(0);
            vehiculo.cargarNaftaCompleta();
            RelojJuego reloj = new RelojJuego(40);
            MapaFX mapaFX = new MapaFX(mapa);
            JugadorFX jugador = new JugadorFX(mapa, vehiculo, mapaFX, reloj, garaje);

            Pane mapaPane = new Pane();
            mapaPane.getChildren().addAll(mapaFX, jugador);

            VBox hud = new VBox(20);
            hud.setPrefWidth(150);
            hud.setStyle("-fx-background-color: #333333; -fx-padding: 10;");
            hud.getChildren().addAll(jugador.getLabelNafta(), jugador.getLabelTiempo());

            javafx.scene.layout.HBox root = new javafx.scene.layout.HBox();
            root.getChildren().addAll(mapaPane, hud);

            Scene escena = new Scene(root, 1000, 600);
            stage.setScene(escena);
            jugador.requestFocus();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // CARGAR PARTIDA
    private void cargarPartida(Stage stage, File archivo) {
        garaje = new Garaje();

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] partes = linea.split("=");

                switch (partes[0]) {
                    case "creditos":
                        garaje.setCreditos(Integer.parseInt(partes[1]));
                        break;

                    case "vehiculo":
                        String[] d = partes[1].split(",");

                        TipoVehiculo tipo = TipoVehiculo.valueOf(d[0]);
                        String nombre = d[1];
                        int precio = Integer.parseInt(d[2]);
                        int capacidad = Integer.parseInt(d[3]);
                        int nafta = Integer.parseInt(d[4]);
                        int km = Integer.parseInt(d[5]);

                        Vehiculo v;

                        if (tipo == TipoVehiculo.EXOTICO) {
                            v = new Exotico(nombre, precio, capacidad, 4);
                        }
                        else if (tipo == TipoVehiculo.MOTO) {
                            v = new Moto(nombre, precio, capacidad,2);
                        }
                        else {
                            v = new Auto(nombre, precio, capacidad);
                        }


                        v.cargarNafta(nafta);
                        v.setKilometraje(km);

                        garaje.agregarVehiculo(v);
                        break;
                }
            }

            abrirGaraje(stage);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}

