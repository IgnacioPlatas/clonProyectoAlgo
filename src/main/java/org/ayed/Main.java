package org.ayed;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import org.ayed.gta.*;

import java.io.IOException;

public class Main extends Application {

    private Label errorLabel;
    private Garaje garaje;

    @Override
    public void start(Stage stage) throws Exception {

        garaje = new Garaje();

        Vehiculo vehiculo1 = new Exotico("Lambo", 1000, 50, 4);
        Vehiculo vehiculo2 = new Moto("Yamaha", 500, 30, 2);
        garaje.agregarVehiculo(vehiculo1);
        garaje.agregarVehiculo(vehiculo2);

        Scene menu = crearMenu(stage);
        stage.setTitle("GTA MISIONES");
        stage.setScene(menu);
        stage.show();
    }

    private Scene crearMenu(Stage stage) {
        Label titulo = new Label("GTA MISIONES");
        Button botonEmpezar = new Button("Empezar");
        Button botonCargarPartida = new Button("Cargar Partida");
        Button botonSalir = new Button("Salir");

        errorLabel = new Label();

        botonEmpezar.setOnAction(e -> {
            opcionesDelJuego(stage);
        });

        botonCargarPartida.setOnAction(e -> {
            System.out.println("Cargando Partida");
        });

        botonSalir.setOnAction(e -> stage.close());

        VBox diseño = new VBox(20, titulo, botonEmpezar, botonCargarPartida, botonSalir);
        diseño.setAlignment(Pos.CENTER);

        return new Scene(diseño, 600, 400);
    }

    private void opcionesDelJuego(Stage stage){
        Label titulo = new Label("Opciones de Juego");
        Button botonGaraje = new Button("Garaje");
        Button botonMisiones = new Button("Misiones");
        Button botonSalir = new Button("Salir");

        botonGaraje.setOnAction(e -> {
            abrirGaraje(stage);
        });

        botonMisiones.setOnAction(e -> {
            System.out.println("Abriendo Misiones");
        });

        botonSalir.setOnAction(e -> stage.close());

        VBox diseñoDeOpcionesJuego = new VBox(20, titulo, botonGaraje, botonMisiones, botonSalir);
        diseñoDeOpcionesJuego.setAlignment(Pos.CENTER);

        Scene escenaDeOpcionesJuego = new Scene(diseñoDeOpcionesJuego, 600, 400);
        stage.setScene(escenaDeOpcionesJuego);
    }

    private void abrirGaraje(Stage stage){
        VBox contenedorGarje = new VBox(10);
        Label tituloGaraje = new Label("Garaje");

        Label tituloVehiculos = new Label("Vehiculos en el garaje:");
        VBox listaVehiculos = new VBox(5);

        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++){
            Vehiculo vehiculo = garaje.getVehiculos().dato(i);
            Label informacionVehiculo = new Label(vehiculo.toString());
            listaVehiculos.getChildren().add(informacionVehiculo);
        }

        Label espacioDisponible = new Label("Espacio Disponible: " + (garaje.getCapacidadMaxima() - garaje.ocupados()) + "/" + garaje.getCapacidadMaxima());
        Label creditos = new Label("Creditos: $" + garaje.getCreditos());

        Button botonCargarNafta = new Button("Cargar Nafta");
        botonCargarNafta.setOnAction(e -> {
            if (!garaje.getVehiculos().vacio()){
                Vehiculo vehiculo = garaje.getVehiculos().dato(0);
                int costo = vehiculo.cargarNafta(10);
                if (costo > 0){
                    System.out.println("Cargaste nafta por $" + costo);
                } else {
                    System.out.println("No hay suficiente espacio en el tanque");
                }
            } else {
                System.out.println("No hay vehiculos en el garaje");
            }
        });

        Button botonComprarEspacios = new Button("Comprar Espacios");
        botonComprarEspacios.setOnAction(e -> {
            int precioEspacio = 500;
            if (garaje.getCreditos() >= precioEspacio){
                garaje.comprarEspacios(1);
                System.out.println("Compraste un espacio adicional por $" + precioEspacio);
            } else {
                System.out.println("No tienes suficientes creditos para comprar un espacio");
            }
        });

        Button botonComprarVehiculo = new Button("Comprar Vehiculo");
        botonComprarVehiculo.setOnAction(e -> {
            int precioVehiculo = 1000;
            if (garaje.getCreditos() >= precioVehiculo){
                Vehiculo nuevoVehiculo = new Exotico("Ferrari", precioVehiculo, 50, 4);
                garaje.agregarVehiculo(nuevoVehiculo);
                System.out.println("Compraste un nuevo vehiculo" + nuevoVehiculo.getNombre());
                listaVehiculos.getChildren().add(new Label(nuevoVehiculo.toString()));
            } else {
                System.out.println("No tienes suficientes creditos para comprar un vehiculo");
            }
        });

        Button botonSalir = new Button("Salir");
        botonSalir.setOnAction(e -> stage.setScene(crearMenu(stage)));

        contenedorGarje.getChildren().addAll(tituloGaraje, tituloVehiculos, listaVehiculos, espacioDisponible, creditos, botonCargarNafta, botonComprarEspacios, botonComprarVehiculo, botonSalir);
        contenedorGarje.setAlignment(Pos.CENTER);

        Scene escenaGaraje = new Scene(contenedorGarje, 600, 400);
        stage.setScene(escenaGaraje);
    }

    private Scene crearEscenaJuego(Stage stage) throws IOException {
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
        jugadorFX.requestFocus();

        return scene;
    }

    public static void main(String[] args) {
        launch();
    }
}

