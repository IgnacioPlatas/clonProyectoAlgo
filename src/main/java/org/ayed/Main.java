package org.ayed;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import org.ayed.gta.*;


public class Main extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        // Crear mapa (tu clase)
        Mapa mapa = new Mapa("mapa.txt"); // ruta a tu archivo

        // Crear reloj (tu clase)
        RelojJuego reloj = new RelojJuego(100);

        // Vehículo elegido (por ahora fijo, después lo elegís con botones)
        Vehiculo vehiculo = new Exotico("Lambo", 1000, 50, 4);
        vehiculo.setVelocidadMaxima(5);
        vehiculo.cargarNaftaCompleta();

        JugadorFX jugadorFX = new JugadorFX(mapa, vehiculo, reloj);

        BorderPane root = new BorderPane();
        root.setCenter(jugadorFX);

        Scene scene = new Scene(root, 600, 600);
        stage.setScene(scene);
        stage.setTitle("GTA 2D");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
