package org.ayed;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.ayed.gta.*;

public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Cargar mapa desde archivo
        Mapa mapa = new Mapa("mapa.txt");

        // Crear vehículo (por ahora fijo)
        Vehiculo vehiculo = new Exotico("Lambo", 1000, 50, 4);
        // o:
        // Vehiculo vehiculo = new Moto("Yamaha", 500, 30, 2);
        // Vehiculo vehiculo = new Auto("Fiat", 300, 20, 4);

        // Crear vista del mapa
        MapaFX mapaFX = new MapaFX(mapa);

        // Crear jugador
        JugadorFX jugadorFX = new JugadorFX(mapa, vehiculo);

        // Contenedor raíz (superpone mapa y jugador)
        Pane root = new Pane();
        root.getChildren().addAll(mapaFX, jugadorFX);

        // Escena
        Scene scene = new Scene(root);

        stage.setScene(scene);
        stage.setTitle("GTA 2D");
        stage.sizeToScene();
        stage.show();

        // Para que el jugador reciba las teclas
        jugadorFX.requestFocus();
    }

    public static void main(String[] args) {
        launch();
    }
}

