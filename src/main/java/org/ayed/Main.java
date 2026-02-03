package org.ayed;


import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.ayed.gta.*;

import java.io.*;

public class Main extends Application {

    private Garaje garaje;
    private Vehiculo vehiculoSeleccionado;
    private String nombreJugador;
    private int dia = 1;
    private int dineroMision = 0;


    /**
     * Metodo principal que se ejecuta al correr el programa. Muestra la ventana principal del juego.
     * @param stage Ventana principal
     */
    @Override
    public void start(Stage stage) {
        Scene menu = crearMenu(stage);
        stage.setTitle("GTA MISIONES");
        stage.setScene(menu);
        stage.show();
    }

    /**
     * Metodo que hace que el jugador elija entre si inicar una nueva partida, cargar una partida o salir del juego.
     * @param stage Venatana del Menu
     * @return La escena que contiene todo el menu principal
     */

    private Scene crearMenu(Stage stage) {
        Label titulo = new Label("GTA MISIONES");

        Button botonNueva = new Button("Nueva Partida");
        Button botonCargar = new Button("Cargar Partida");
        Button botonSalir = new Button("Salir");

        botonNueva.setOnAction(e -> iniciarPartidaNueva(stage));

        botonCargar.setOnAction(e -> cargarPartida(stage));

        botonSalir.setOnAction(e -> Platform.exit());

        titulo.setStyle(
                "-fx-font-size: 40px;" +
                        "-fx-text-fill: #ff3b6f;" +
                        "-fx-font-weight: bold;"
        );


        String estiloBoton =
                "-fx-font-size: 18px;" +
                        "-fx-background-color: #0f172a;" +
                        "-fx-text-fill: white;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 30 10 30;" +
                        "-fx-border-color: #ff3b6f;" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-width: 2;";


        String estiloHover =
                "-fx-font-size: 18px;" +
                        "-fx-background-color: #ff3b6f;" +
                        "-fx-text-fill: black;" +
                        "-fx-background-radius: 20;" +
                        "-fx-padding: 10 30 10 30;" +
                        "-fx-border-color: white;" +
                        "-fx-border-radius: 20;" +
                        "-fx-border-width: 2;";

        botonNueva.setStyle(estiloBoton);
        botonCargar.setStyle(estiloBoton);
        botonSalir.setStyle(estiloBoton);

        botonNueva.setOnMouseEntered(e -> botonNueva.setStyle(estiloHover));
        botonNueva.setOnMouseExited(e -> botonNueva.setStyle(estiloBoton));

        botonCargar.setOnMouseEntered(e -> botonCargar.setStyle(estiloHover));
        botonCargar.setOnMouseExited(e -> botonCargar.setStyle(estiloBoton));

        botonSalir.setOnMouseEntered(e -> botonSalir.setStyle(estiloHover));
        botonSalir.setOnMouseExited(e -> botonSalir.setStyle(estiloBoton));

        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);


        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #050014, #0b0020, #12002e);"
        );

        ImageView gif = null;
        try {
            gif = new ImageView(new Image(new FileInputStream("gta.gif")));
            gif.setFitWidth(320);
            gif.setPreserveRatio(true);
            gif.setOpacity(0.9);
        } catch (FileNotFoundException e) {
            System.out.println("No se encontró gta.gif");
        }

        root.getChildren().add(titulo);

        if (gif != null) {
            root.getChildren().add(gif);
        }

        root.getChildren().addAll(botonNueva, botonCargar, botonSalir);

        return new Scene(root, 650, 500);
    }


    /**
     * Metodo que solicita el nombre del jugador y muestra los vehiculos que tiene en la partida.
     * @param stage Ventana del garaje despues de iniciar una partida
     */
    private void iniciarPartidaNueva(Stage stage) {
        dia = 1;
        dineroMision = 0;

        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Nuevo Jugador");
        dialog.setHeaderText("Ingresa tu nombre: ");
        dialog.showAndWait().ifPresent(nombre -> {
            nombreJugador = nombre;
            garaje = new Garaje();
            garaje.setCreditos(500);
            garaje.agregarVehiculo(new Exotico("Lambo", 1000, 50, 4));
            garaje.agregarVehiculo(new Moto("Yamaha", 500, 30, 2));

            abrirGaraje(stage);
        });
    }

    /**
     * Metodo que muestra informacion del garaje, de los creditos, el dinero ganado en misiones y del dia en que esta.
     * Ademas puede agregar vehiculos, jugar las misiones con el vehiculo seleccionado, guardar la partida y poder volver al menu principal.
     * @param stage Ventana del garaje
     */
    private void abrirGaraje(Stage stage) {
        VBox root = new VBox(10);
        root.setAlignment(Pos.CENTER);

        Label titulo = new Label("GARAJE");
        Label creditos = new Label("Créditos: $" + garaje.getCreditos());
        Label dineroMisiones = new Label("Dinero: " + dineroMision);
        Label etiquetaDia = new Label("Dia: " + dia);

        ListView<String> vehiculos = new ListView<>();
        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++){
            vehiculos.getItems().add(garaje.getVehiculos().dato(i).toString());
        }

        Button jugar = new Button("Jugar misión");
        Button agregarVehiculo = new Button("Agregar Vehiculo");
        Button volverAlMenuPrincipal = new Button("Volver Al Menu Principal");
        Button guardarPartida = new Button("Guardar Partida");

        agregarVehiculo.setOnAction(e -> ventanaAgregarVehiculo(stage));
        jugar.setOnAction(e -> {
            int index = vehiculos.getSelectionModel().getSelectedIndex();

            if (index == -1) {
                new Alert(Alert.AlertType.ERROR, "Seleccioná un vehículo", ButtonType.OK).showAndWait();
            } else {
                vehiculoSeleccionado = garaje.getVehiculos().dato(index);
                dificultadMision(stage, dineroMisiones);
            }
        });
        volverAlMenuPrincipal.setOnAction(e -> {
            Scene menu = crearMenu(stage);
            stage.setScene(menu);
        });

        guardarPartida.setOnAction(e -> guardarPartida(stage));

        root.getChildren().addAll(titulo, creditos, dineroMisiones, etiquetaDia, vehiculos, jugar, agregarVehiculo, volverAlMenuPrincipal, guardarPartida);
        stage.setScene(new Scene(root, 600, 400));
    }

    /**
     * Metodo que le pide al jugador el nombre, el tipo, el precio, la capacidad de nafta del vehiculo.
     * @param stage Ventana para agregar un vehiculo
     */
    private void ventanaAgregarVehiculo(Stage stage){
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Agregar Vehiculo");
        dialog.setHeaderText("Ingrese los datos del vehiculo: ");

        TextField nombreVehiculo = new TextField();
        nombreVehiculo.setPromptText("Nombre del vehiculo");

        TextField tipoVehiculo = new TextField();
        tipoVehiculo.setPromptText("Tipo del vehiculo (AUTO, MOTO, EXOTICO)");

        TextField precioVehiculo = new TextField();
        precioVehiculo.setPromptText("Precio");

        TextField capacidadNaftaVehiculo = new TextField();
        capacidadNaftaVehiculo.setPromptText("Capacidad de nafta ");

        VBox vBox = new VBox(10, new Label("Nombre: "), nombreVehiculo, new Label("Tipo:"), tipoVehiculo, new Label("Precio:"), precioVehiculo, new Label("Capacidad de Nafta:"), capacidadNaftaVehiculo);
        dialog.getDialogPane().setContent(vBox);

        ButtonType agregarBoton = new ButtonType("Agregar", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelarBoton = new ButtonType("Cancelar", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().setAll(agregarBoton, cancelarBoton);

        dialog.showAndWait().ifPresent(response -> {
            if (response == agregarBoton) {
                boolean valido = true;
                try {
                    String nombre = nombreVehiculo.getText();
                    String tipo = tipoVehiculo.getText().toUpperCase();
                    int precio = Integer.parseInt(precioVehiculo.getText());
                    int capacidadNafta = Integer.parseInt(capacidadNaftaVehiculo.getText());


                    if (dineroMision >= precio) {
                        dineroMision -= precio;
                        Vehiculo v = null;

                        // Crear el vehículo según el tipo
                        switch (tipo) {
                            case "AUTO":
                                v = new Auto(nombre, precio, capacidadNafta);
                                break;
                            case "MOTO":
                                v = new Moto(nombre, precio, capacidadNafta, 2); // Por defecto 2 ruedas
                                break;
                            case "EXOTICO":
                                v = new Exotico(nombre, precio, capacidadNafta, 4); // Por defecto 4 ruedas
                                break;
                            default:
                                valido = false;
                                break;
                        }
                        if (valido) {

                            garaje.agregarVehiculo(v);
                            garaje.setCreditos(garaje.getCreditos() - precio);
                            new Alert(Alert.AlertType.INFORMATION, "Vehículo agregado correctamente.", ButtonType.OK).showAndWait();
                            abrirGaraje(stage);
                        } else {
                            new Alert(Alert.AlertType.ERROR, "Tipo incorrecto, tiene que ser AUTO, MOTO O EXOTICO", ButtonType.OK).showAndWait();
                        }
                    } else {
                        new Alert(Alert.AlertType.ERROR, "No tienes suficientes creditos", ButtonType.OK).showAndWait();
                    }
                } catch (NumberFormatException e) {
                    new Alert(Alert.AlertType.ERROR, "Ingresaste datos invalidos", ButtonType.OK).showAndWait();
                }
            }
        });
    }

    /**
     * Metodo que le pide al jugador que elija entre dificultad facil, moderada o dificl. Tambien puede volver al Garaje.
     * @param stage Ventana donde se muestra la dificultad de la mision para elegir
     */
    private void dificultadMision(Stage stage, Label dineroMisiones){
        Label titulo = new Label("Dificultad de la Mision");
        Button facil = new Button("Mision Facil");
        Button moderada = new Button("Mision moderada");
        Button dificil = new Button("Mision dificil");
        Button volverAlGaraje = new Button("Volver al Garaje");

        facil.setOnAction(e -> iniciarJuego(stage, "FACIL", dineroMisiones));
        moderada.setOnAction(e -> iniciarJuego(stage, "MODERADA", dineroMisiones));
        dificil.setOnAction(e -> iniciarJuego(stage, "DIFICIL", dineroMisiones));
        volverAlGaraje.setOnAction(e -> abrirGaraje(stage));

        VBox root = new VBox(20, titulo, facil, moderada, dificil, volverAlGaraje);
        root.setAlignment(Pos.CENTER);
        Scene escena = new Scene(root, 600, 400);
        stage.setScene(escena);
    }

    /**
     * Metodo que inicia la partida segun la dificultad que se eligio.
     * @param stage Ventana donde se muestra el juego
     * @param dificultad La dificultad de la mision que va a jugar.
     */
    private void iniciarJuego(Stage stage, String dificultad, Label dineroMisiones) {
        try {
            Mapa mapa;
            int tiempoLimite;
            int recompensaDinero;
            int recompensaCreditos;

            switch (dificultad){
                case "FACIL":
                    mapa = new Mapa("mapa.txt");
                    tiempoLimite = 1000;
                    recompensaDinero = 1000;
                    recompensaCreditos = 10;
                    break;
                case "MODERADA":
                    mapa = new Mapa("mapa2.txt");
                    tiempoLimite = 500;
                    recompensaDinero = 2500;
                    recompensaCreditos = 20;
                    break;
                case "DIFICIL":
                    mapa = new Mapa("mapa3.txt");
                    tiempoLimite = 250;
                    recompensaDinero = 7500;
                    recompensaCreditos = 50;
                    break;
                default:
                    throw new IllegalArgumentException("Dificultad no valida");
            }

            Vehiculo vehiculo = vehiculoSeleccionado;

            boolean permitido = true;

            if (dificultad.equals("DIFICIL")) {
                if (!(vehiculo instanceof Moto)) {
                    new Alert(Alert.AlertType.ERROR,
                            "En dificultad DIFÍCIL solo se puede jugar con MOTO",
                            ButtonType.OK).showAndWait();
                    abrirGaraje(stage);
                    permitido = false;
                }
            }

            if (permitido) {
                vehiculo.cargarNaftaCompleta();

                RelojJuego reloj = new RelojJuego(tiempoLimite);

                MapaFX mapaFX = new MapaFX(mapa);
                JugadorFX jugador = new JugadorFX(
                        mapa,
                        vehiculo,
                        mapaFX,
                        reloj,
                        garaje,
                        recompensaDinero,
                        recompensaCreditos,
                        () -> finalizarMision(stage, dineroMisiones, recompensaDinero)
                );


                Pane mapaPane = new Pane();
                mapaPane.getChildren().addAll(mapaFX, jugador);

                VBox hud = new VBox(20);
                hud.setPrefWidth(150);
                hud.setStyle("-fx-background-color: #333333; -fx-padding: 10;");

                Button btnSalir = new Button("Salir");
                btnSalir.setOnAction(e -> Platform.exit());

                Label etiquetaDia = new Label("Dia: " + dia);


                hud.getChildren().addAll(
                        etiquetaDia,
                        jugador.getLabelNafta(),
                        jugador.getLabelTiempo(),
                        btnSalir
                );

                HBox root = new HBox();
                root.getChildren().addAll(mapaPane, hud);

                Scene escena = new Scene(root, 1000, 600);
                stage.setScene(escena);
                jugador.requestFocus();

            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void finalizarMision(Stage stage, Label dineroMisiones, int recompensaDinero){
        dia++;
        dineroMision += recompensaDinero;
        dineroMisiones.setText("Dinero: " + dineroMision);

        int costoMantenimiento = garaje.obtenerCostoMantenimiento();
        int creditosDespuesMantenimiento = garaje.getCreditos() - costoMantenimiento;

        if (creditosDespuesMantenimiento <= 0){
            Alert alerta = new Alert(Alert.AlertType.ERROR, "Perdiste la partida, te quedaste sin creditos", ButtonType.OK);
            alerta.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK){
                    borrarArchivoPartida();
                    Scene menu = crearMenu(stage);
                    stage.setScene(menu);
                }
            });
        } else {
            garaje.setCreditos(creditosDespuesMantenimiento);
            abrirGaraje(stage);
        }
    }

    private void borrarArchivoPartida(){
        if (nombreJugador != null && !nombreJugador.isEmpty()){
            File archivo = new File(nombreJugador + "_partida.txt");
            if (archivo.exists()){
                boolean borrado = archivo.delete();
                if (borrado) {
                    System.out.println("El archivo de la partida se borro exitosamente.");
                } else {
                    System.out.println("No se pudo borrar el archivo de la partida.");
                }
            }
        }
    }

    /**
     * Metodo que aumenta el vlor de la variable dia.
     * @param etiquetaDia Etiqueta que muestra el dia actual del juego.
     */
    private void sumarDia(Label etiquetaDia){
        etiquetaDia.setText("Dia : " + dia);
    }

    /**
     * Metodo que guarda la partida en un archivo de texto, que incluye el nombre del jugador, los creditos, el dia y los vehiculos que tiene.
     * @param stage Ventana para guardar partida
     */
    private void guardarPartida(Stage stage){
        if (nombreJugador == null || nombreJugador.isEmpty()){
            new Alert(Alert.AlertType.ERROR, "Debes ingresar un nombre", ButtonType.OK).showAndWait();
        } else {
            File archivo = new File(nombreJugador + "_partida.txt");
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
                writer.write("Creditos =" + garaje.getCreditos());
                writer.newLine();
                writer.write("Dia = " + dia);
                writer.newLine();
                writer.write("DineroMision =" + dineroMision);
                writer.newLine();

                for (int i = 0; i < garaje.getVehiculos().tamanio(); i++){
                    Vehiculo v = garaje.getVehiculos().dato(i);
                    String tipo = v.getClass().getSimpleName().toUpperCase();
                    writer.write("Vehiculo =" + tipo + "," + v.getNombre() + "," + v.getPrecio() + "," + v.getCapacidadNafta() + "," + v.getNafta() + "," + v.getKilometraje());
                    writer.newLine();
                }
                new Alert(Alert.AlertType.INFORMATION, "Partida guardada", ButtonType.OK).showAndWait();
            } catch (IOException e){
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Error al guardar partida", ButtonType.OK).showAndWait();
            }
        }
    }

    /**
     * Metodo que solicita el nombre del jugador y permite cargar su partida guardada desde un archivo de texto.
     * @param stage Ventana que manda al garaje una vez cargada la aprtida
     */
    private void cargarPartida(Stage stage) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Cargar Partida");
        dialog.setHeaderText("Ingresa tu nombre: ");
        dialog.showAndWait().ifPresent(nombre -> {
            nombreJugador = nombre;
            File archivo = new File(nombreJugador + "_partida.txt");
            if (archivo.exists()){
                try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
                    garaje = new Garaje();
                    String linea;

                    while ((linea = br.readLine()) != null) {
                        String[] partes = linea.split("=");

                        if (partes.length == 2){
                            String tipoLinea = partes[0].trim();

                            switch (tipoLinea) {
                                case "Creditos":
                                    garaje.setCreditos(Integer.parseInt(partes[1].trim()));
                                    break;

                                case "Dia":
                                    dia = Integer.parseInt(partes[1].trim());
                                    break;

                                case "DineroMision":
                                    dineroMision = Integer.parseInt(partes[1].trim());
                                    break;

                                case "Vehiculo":
                                    String[] datos = partes[1].split(",");
                                    if (datos.length == 6){
                                        try {
                                            TipoVehiculo tipo = TipoVehiculo.valueOf(datos[0].toUpperCase());
                                            String nombreV = datos[1];
                                            int precio = Integer.parseInt(datos[2]);
                                            int capacidad = Integer.parseInt(datos[3]);
                                            int nafta = Integer.parseInt(datos[4]);
                                            int km = Integer.parseInt(datos[5]);

                                            Vehiculo v;

                                            switch (tipo){
                                                case EXOTICO:
                                                    v = new Exotico(nombreV, precio, capacidad, 4);
                                                    break;
                                                case MOTO:
                                                    v = new Moto(nombreV, precio, capacidad, 2);
                                                    break;
                                                case AUTO:
                                                    v = new Auto(nombreV, precio, capacidad);
                                                    break;
                                                default:
                                                    throw new IllegalArgumentException("Tipo incorrecto de vehiculo: " + tipo);

                                            }

                                            if (v != null) {
                                                v.cargarNafta(nafta);
                                                v.setKilometraje(km);
                                                garaje.agregarVehiculo(v);
                                            }

                                        } catch (NumberFormatException e) {
                                            new Alert(Alert.AlertType.ERROR, "Datos de vehículo inválidos", ButtonType.OK).showAndWait();
                                        }
                                    } else {
                                        new Alert(Alert.AlertType.ERROR, "Formato incorrecto de datos del vehículo", ButtonType.OK).showAndWait();
                                    }
                                    break;

                                default:
                                    break;
                            }
                        } else {
                            new Alert(Alert.AlertType.ERROR, "Formato incorrecto en la línea del archivo de partida", ButtonType.OK).showAndWait();
                        }
                    }

                    abrirGaraje(stage);

                } catch (Exception e) {
                    e.printStackTrace();
                    new Alert(Alert.AlertType.ERROR, "Error al cargar la partida", ButtonType.OK).showAndWait();
                }
            } else {
                new Alert(Alert.AlertType.ERROR, "No se encontró la partida del jugador: " + nombreJugador, ButtonType.OK).showAndWait();
            }
        });
    }

    public static void main(String[] args) {
        launch();
    }
}