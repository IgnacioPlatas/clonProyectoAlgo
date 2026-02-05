package org.ayed;


import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import org.ayed.gta.*;
import org.ayed.tda.vector.Vector;

import java.io.*;

public class Main extends Application {

    private Garaje garaje;
    private Vehiculo vehiculoSeleccionado;
    private String nombreJugador;
    private int dia = 1;
    private int dineroMision = 0;
    private Label dineroMisiones;
    private Label creditosMisiones;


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
     * @return La escena que contiene el menu principal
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

    private void abrirMenu(Stage stage) {
        Scene menu = crearMenu(stage);
        stage.setScene(menu);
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
            garaje.setCreditos(10000);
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
        VBox root = new VBox(20);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(20));
        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #12001f, #050008);"
        );

        Label titulo = new Label("GARAJE");
        titulo.setStyle(
                "-fx-font-size: 28px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #ff0055;" +
                        "-fx-effect: dropshadow(gaussian, #ff0055, 15, 0.3, 0, 0);"
        );

        creditosMisiones = new Label("Créditos: $" + garaje.getCreditos());
        creditosMisiones.setStyle(
                "-fx-text-fill: #00e5ff;" +
                        "-fx-font-size: 16px;"
        );

        dineroMisiones = new Label("Dinero: $" + garaje.getDinero());
        dineroMisiones.setStyle("-fx-text-fill: #00e5ff;");

        Label etiquetaDia = new Label("Día: " + dia);
        etiquetaDia.setStyle("-fx-text-fill: #00e5ff;");

        HBox barraInfo = new HBox(40, creditosMisiones, dineroMisiones, etiquetaDia);
        barraInfo.setAlignment(Pos.CENTER);
        barraInfo.setStyle(
                "-fx-background-color: #0a0014;" +
                        "-fx-padding: 10;" +
                        "-fx-border-color: #ff0055;" +
                        "-fx-border-width: 0 0 2 0;"
        );

        ListView<String> vehiculos = new ListView<>();
        vehiculos.setPrefHeight(160);
        vehiculos.setStyle(
                "-fx-background-color: #081018;" +
                        "-fx-control-inner-background: #081018;" +
                        "-fx-text-fill: #00e5ff;"
        );

        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++) {
            vehiculos.getItems().add(garaje.getVehiculos().dato(i).toString());
        }

        Button jugar = new Button("▶ JUGAR MISIÓN");
        Button comprarEspacio = new Button("COMPRAR ESPACIO");
        Button buscarVehiculo = new Button("🔍 BUSCAR VEHÍCULO");
        Button guardarPartida = new Button("💾 GUARDAR PARTIDA");
        Button volverAlMenuPrincipal = new Button("⏮ VOLVER");

        Button[] botones = { jugar, comprarEspacio, buscarVehiculo, guardarPartida, volverAlMenuPrincipal };

        for (Button b : botones) {
            b.setPrefWidth(230);
            b.setStyle(
                    "-fx-background-color: #ff0055;" +
                            "-fx-text-fill: black;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 20;" +
                            "-fx-effect: dropshadow(gaussian, #ff0055, 10, 0.7, 0, 0);"
            );
        }

        VBox panelBotones = new VBox(12, jugar, comprarEspacio, buscarVehiculo, guardarPartida, volverAlMenuPrincipal);
        panelBotones.setAlignment(Pos.CENTER);

        comprarEspacio.setOnAction(e -> ventanaComprarEspacio(stage, vehiculos));

        jugar.setOnAction(e -> {
            int index = vehiculos.getSelectionModel().getSelectedIndex();
            if (index == -1) {
                new Alert(Alert.AlertType.ERROR, "Seleccioná un vehículo", ButtonType.OK).showAndWait();
            } else {
                vehiculoSeleccionado = garaje.getVehiculos().dato(index);
                dificultadMision(stage, dineroMisiones);
            }
        });

        buscarVehiculo.setOnAction(e -> {
            Concesionario concesionario = new Concesionario();
            ventanaBuscarVehiculo(stage, concesionario, vehiculos, dineroMisiones);
        });

        volverAlMenuPrincipal.setOnAction(e -> {
            Scene menu = crearMenu(stage);
            stage.setScene(menu);
        });

        guardarPartida.setOnAction(e -> guardarPartida(stage));

        root.getChildren().addAll(titulo, barraInfo, vehiculos, panelBotones);
        stage.setScene(new Scene(root, 750, 520));
    }

    private void ventanaComprarEspacio(Stage stage, ListView<String> vehiculos) {
        // Este método es para que el jugador pueda comprar espacio en el garaje
        TextInputDialog cantidadEspaciosDialog = new TextInputDialog();
        cantidadEspaciosDialog.setTitle("Comprar Espacio");
        cantidadEspaciosDialog.setHeaderText("No tienes espacio suficiente en el garaje. ¿Cuántos espacios deseas comprar?");
        cantidadEspaciosDialog.showAndWait().ifPresent(cantidad -> {
            try {
                int espacios = Integer.parseInt(cantidad);
                if (espacios > 0) {
                    // Verificar si tiene suficiente dinero para comprar los espacios
                    int costoTotal = espacios * Garaje.COSTO_POR_ESPACIO;

                    if (garaje.getCreditos() >= costoTotal) {
                        garaje.setCreditos(garaje.getCreditos() - costoTotal);
                        garaje.comprarEspacios(espacios);
                        new Alert(Alert.AlertType.INFORMATION, "Espacios comprados exitosamente.", ButtonType.OK).showAndWait();
                        moverVehiculosDeEsperaAlGaraje();
                        actualizarListaVehiculosEnGaraje(vehiculos);
                        creditosMisiones.setText("Créditos: $" + garaje.getCreditos());
                    } else {
                        new Alert(Alert.AlertType.ERROR, "No tienes suficientes créditos para comprar los espacios.", ButtonType.OK).showAndWait();
                    }
                } else {
                    new Alert(Alert.AlertType.ERROR, "Debes ingresar un número positivo de espacios.", ButtonType.OK).showAndWait();
                }
            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Por favor ingresa un número válido.", ButtonType.OK).showAndWait();
            }
        });
    }
    private void moverVehiculosDeEsperaAlGaraje(){
        if (garaje.getZonaEspera().tamanio() > 0) {
            // Iteramos sobre la cola de vehículos en espera
            while (!garaje.getZonaEspera().vacio()) {
                Vehiculo vehiculoEnEspera = garaje.getZonaEspera().eliminar();  // Eliminamos el vehículo de la cola de espera
                garaje.agregarVehiculo(vehiculoEnEspera);  // Moverlo al garaje
            }
        }
    }

    private void ventanaBuscarVehiculo(Stage stage, Concesionario concesionario, ListView<String> vehiculos, Label dineroMisiones){
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Buscar Vehículo");
        dialog.setHeaderText("INGRESE EL NOMBRE O LA MARCA DEL VEHÍCULO");
        dialog.showAndWait().ifPresent(busqueda -> {
            String busquedaLower = busqueda.toLowerCase();
            Vector<Vehiculo> encontradosPorMarca = new Vector<>();

            for (int i = 0; i < concesionario.getVehiculos().tamanio(); i++){
                Vehiculo v = concesionario.getVehiculos().dato(i);
                String nombreVehiculo = v.getNombre().toLowerCase();
                String[] nombreDividido = nombreVehiculo.split(" ");
                String marca = nombreDividido[0];

                if (marca.toLowerCase().contains(busquedaLower)) {
                    encontradosPorMarca.agregar(v);
                }
            }

            StringBuilder sb = new StringBuilder();

            if (encontradosPorMarca.tamanio() > 0) {
                sb.append("Vehículos encontrados por marca:\n");
                for (int i = 0; i < encontradosPorMarca.tamanio(); i++) {
                    Vehiculo v = encontradosPorMarca.dato(i);
                    sb.append(v.getNombre())
                            .append(" - Precio: $")
                            .append(v.getPrecio())
                            .append("\n");
                }
            }

            if (sb.length() > 0) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Resultados de Búsqueda");
                alert.setHeaderText(null);
                alert.setContentText(sb.toString());
                alert.showAndWait();
            } else {
                new Alert(Alert.AlertType.WARNING, "No se encontraron vehículos con esa marca o nombre.", ButtonType.OK).showAndWait();
            }

            if (encontradosPorMarca.tamanio() > 0) {
                TextInputDialog compraDialog = new TextInputDialog();
                compraDialog.setTitle("Comprar Vehículo");
                compraDialog.setHeaderText("Dinero disponible: $" + garaje.getDinero() + "\n" +"Ingresa el nombre del vehículo que deseas comprar:");
                compraDialog.showAndWait().ifPresent(nombre -> {
                    if (nombre != null && !nombre.isEmpty()) {
                        Vehiculo vehiculoComprado = null;

                        for (int i = 0; i < concesionario.getVehiculos().tamanio(); i++) {
                            Vehiculo v = concesionario.getVehiculos().dato(i);
                            if (v.getNombre().equalsIgnoreCase(nombre) && vehiculoComprado == null) {
                                vehiculoComprado = v;
                            }
                        }

                        if (vehiculoComprado != null) {
                            if (garaje.getDinero() >= vehiculoComprado.getPrecio()) {
                                Vehiculo vehiculoParaGaraje;
                                if (vehiculoComprado instanceof Auto) {
                                    vehiculoParaGaraje = new Auto(
                                            vehiculoComprado.getNombre(),
                                            vehiculoComprado.getPrecio(),
                                            vehiculoComprado.getCapacidadNafta()
                                    );
                                } else if (vehiculoComprado instanceof Moto) {
                                    Moto motoDelConcesionario = (Moto) vehiculoComprado;
                                    vehiculoParaGaraje = new Moto(
                                            motoDelConcesionario.getNombre(),
                                            motoDelConcesionario.getPrecio(),
                                            motoDelConcesionario.getCapacidadNafta(),
                                            motoDelConcesionario.getCantRuedas()
                                    );
                                } else if (vehiculoComprado instanceof Exotico) {
                                    Exotico exoticoDelConcesionario = (Exotico) vehiculoComprado;
                                    vehiculoParaGaraje = new Exotico(
                                            exoticoDelConcesionario.getNombre(),
                                            exoticoDelConcesionario.getPrecio(),
                                            exoticoDelConcesionario.getCapacidadNafta(),
                                            exoticoDelConcesionario.getCantRuedas()
                                    );
                                } else {

                                    vehiculoParaGaraje = new Auto(
                                            vehiculoComprado.getNombre(),
                                            vehiculoComprado.getPrecio(),
                                            vehiculoComprado.getCapacidadNafta()
                                    );
                                }
                                garaje.agregarVehiculo(vehiculoParaGaraje);

                                garaje.setDinero(garaje.getDinero() - vehiculoComprado.getPrecio());
                                dineroMisiones.setText("Dinero: " + garaje.getDinero());
                                vehiculoSeleccionado = vehiculoComprado;
                                new Alert(Alert.AlertType.INFORMATION, "¡Vehículo comprado con éxito!", ButtonType.OK).showAndWait();
                                actualizarListaVehiculosEnGaraje(vehiculos);

                            } else {
                                new Alert(Alert.AlertType.WARNING,
                                        "No tenés dinero suficiente para comprar este vehículo.\n" +
                                                "Precio: $" + vehiculoComprado.getPrecio() + "\n" +
                                                "Dinero disponible: $" + garaje.getDinero(),
                                        ButtonType.OK).showAndWait();
                            }
                        } else {
                            new Alert(Alert.AlertType.ERROR,
                                    "No se encontró un vehículo con ese nombre.",
                                    ButtonType.OK).showAndWait();
                        }
                    }
                });
            }
        });
    }

    public void actualizarListaVehiculosEnGaraje(ListView<String> listView){
        listView.getItems().clear();
        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++) {
            listView.getItems().add(garaje.getVehiculos().dato(i).toString());  // Agregar cada vehículo
        }
    }

    /**
     * Metodo que le pide al jugador el nombre, el tipo, el precio, la capacidad de nafta del vehiculo.
     * @param stage Ventana para agregar un vehiculo
     */
    private void ventanaAgregarVehiculo(Stage stage) {
        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Agregar Vehículo");
        dialog.setHeaderText("INGRESE LOS DATOS DEL VEHÍCULO");

        DialogPane pane = dialog.getDialogPane();
        pane.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #12001f, #050008);"
        );

        Label header = new Label("INGRESE LOS DATOS DEL VEHÍCULO");
        header.setStyle(
                "-fx-text-fill: #ff0055;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-effect: dropshadow(gaussian, #ff0055, 10, 0.2, 0, 0);"
        );
        dialog.setHeaderText(null);
        pane.setHeader(header);

        TextField nombreVehiculo = new TextField();
        nombreVehiculo.setPromptText("Nombre del vehículo");

        TextField tipoVehiculo = new TextField();
        tipoVehiculo.setPromptText("Tipo (AUTO, MOTO)");

        TextField precioVehiculo = new TextField();
        precioVehiculo.setPromptText("Precio");

        TextField capacidadNaftaVehiculo = new TextField();
        capacidadNaftaVehiculo.setPromptText("Capacidad de nafta");

        TextField[] campos = {
                nombreVehiculo, tipoVehiculo, precioVehiculo, capacidadNaftaVehiculo
        };

        for (TextField tf : campos) {
            tf.setStyle(
                    "-fx-background-color: #081018;" +
                            "-fx-text-fill: #00e5ff;" +
                            "-fx-prompt-text-fill: #5fdfff;" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: #ff0055;" +
                            "-fx-border-radius: 10;"
            );
        }

        Label lNombre = new Label("Nombre:");
        Label lTipo = new Label("Tipo:");
        Label lPrecio = new Label("Precio:");
        Label lCapacidad = new Label("Capacidad de nafta:");

        Label[] labels = {lNombre, lTipo, lPrecio, lCapacidad};

        for (Label l : labels) {
            l.setStyle("-fx-text-fill: #00e5ff;");
        }

        VBox vBox = new VBox(10,
                lNombre, nombreVehiculo,
                lTipo, tipoVehiculo,
                lPrecio, precioVehiculo,
                lCapacidad, capacidadNaftaVehiculo
        );
        vBox.setPadding(new Insets(15));

        pane.setContent(vBox);

        ButtonType agregarBoton = new ButtonType("AGREGAR", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelarBoton = new ButtonType("CANCELAR", ButtonBar.ButtonData.CANCEL_CLOSE);
        pane.getButtonTypes().setAll(agregarBoton, cancelarBoton);

        Button btnAgregar = (Button) pane.lookupButton(agregarBoton);
        Button btnCancelar = (Button) pane.lookupButton(cancelarBoton);

        btnAgregar.setStyle(
                "-fx-background-color: #ff0055;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 15;" +
                        "-fx-effect: dropshadow(gaussian, #ff0055, 10, 0.7, 0, 0);"
        );

        btnCancelar.setStyle(
                "-fx-background-color: #081018;" +
                        "-fx-text-fill: #00e5ff;" +
                        "-fx-background-radius: 15;" +
                        "-fx-border-color: #00e5ff;"
        );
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
                        garaje.setDinero(dineroMision);
                        Vehiculo v = null;

                        switch (tipo) {
                            case "AUTO":
                                v = new Auto(nombre, precio, capacidadNafta);
                                break;
                            case "MOTO":
                                v = new Moto(nombre, precio, capacidadNafta, 2);
                                break;
                            case "EXOTICO":
                                new Alert(Alert.AlertType.ERROR,
                                        "No se pueden comprar vehículos EXÓTICOS.\nSolo se consiguen como recompensa especial.",
                                        ButtonType.OK).showAndWait();
                                valido = false;
                                break;
                            default:
                                valido = false;
                        }

                        if (valido) {
                            garaje.agregarVehiculo(v);
                            new Alert(Alert.AlertType.INFORMATION, "Vehículo agregado correctamente.", ButtonType.OK).showAndWait();
                            abrirGaraje(stage);
                        } else {
                            new Alert(Alert.AlertType.ERROR, "Tipo incorrecto", ButtonType.OK).showAndWait();
                        }
                    } else {
                        new Alert(Alert.AlertType.ERROR, "No tienes suficiente dinero", ButtonType.OK).showAndWait();
                    }

                } catch (NumberFormatException e) {
                    new Alert(Alert.AlertType.ERROR, "Ingresaste datos inválidos", ButtonType.OK).showAndWait();
                }
            }
        });
    }
    /**
     Metodo que le pide al jugador que elija entre dificultad facil, moderada o dificl. Tambien puede volver al Garaje.
     * @param stage Ventana donde se muestra la dificultad de la mision para elegir
     */

    private void dificultadMision(Stage stage, Label dineroMisiones) {

        Label titulo = new Label("SELECCIONAR NIVEL");
        titulo.setStyle(
                "-fx-font-family: 'Arial Black';" +
                        "-fx-font-size: 32px;" +
                        "-fx-text-fill: #00fbff;" +
                        "-fx-effect: dropshadow(gaussian, #00fbff, 20, 0.5, 0, 0);" +
                        "-fx-text-transform: uppercase;"
        );

        Button facil = new Button("FÁCIL");
        Button moderada = new Button("MODERADA");
        Button dificil = new Button("DIFÍCIL");
        Button volverAlGaraje = new Button("VOLVER");

        facil.setOnAction(e -> iniciarJuego(stage, "FACIL", dineroMisiones));
        moderada.setOnAction(e -> iniciarJuego(stage, "MODERADA", dineroMisiones));
        dificil.setOnAction(e -> iniciarJuego(stage, "DIFICIL", dineroMisiones));
        volverAlGaraje.setOnAction(e -> abrirGaraje(stage));


        String estiloBoton =
                "-fx-background-color: #fcee0a;" +
                        "-fx-text-fill: black;" +
                        "-fx-font-weight: bold;" +
                        "-fx-font-family: 'Courier New';" +
                        "-fx-background-radius: 0;" +
                        "-fx-border-color: black;" +
                        "-fx-border-width: 2;" +
                        "-fx-cursor: hand;";

        Button[] botones = { facil, moderada, dificil, volverAlGaraje };

        for (Button b : botones) {
            b.setPrefWidth(250);
            b.setStyle(estiloBoton);

            b.setOnMouseEntered(e -> b.setStyle(estiloBoton + "-fx-background-color: #ff0055; -fx-text-fill: white;"));
            b.setOnMouseExited(e -> b.setStyle(estiloBoton));
        }


        volverAlGaraje.setStyle(estiloBoton + "-fx-background-color: #333333; -fx-text-fill: #ff0055; -fx-border-color: #ff0055;");

        VBox root = new VBox(25);
        root.setAlignment(Pos.CENTER);

        root.setStyle(
                "-fx-background-color: radial-gradient(center 50% 50%, radius 100%, #1a1a2e, #0f0f1b);" +
                        "-fx-border-color: #00fbff;" +
                        "-fx-border-width: 5;" +
                        "-fx-border-insets: 10;"
        );

        root.getChildren().addAll(titulo, facil, moderada, dificil, volverAlGaraje);

        Scene escena = new Scene(root, 600, 500);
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

            switch (dificultad) {
                case "FACIL":
                    mapa = new Mapa("mapa.txt");
                    tiempoLimite = 1000;
                    recompensaDinero = 1000;
                    recompensaCreditos = 100;
                    break;
                case "MODERADA":
                    mapa = new Mapa("mapa2.txt");
                    tiempoLimite = 500;
                    recompensaDinero = 2500;
                    recompensaCreditos = 200;
                    break;
                case "DIFICIL":
                    mapa = new Mapa("mapa3.txt");
                    tiempoLimite = 250;
                    recompensaDinero = 7500;
                    recompensaCreditos = 500;
                    break;
                default:
                    throw new IllegalArgumentException("Dificultad no valida");
            }
            Vehiculo vehiculo = vehiculoSeleccionado;
            boolean permitido = true;
            if (dificultad.equals("DIFICIL") && !(vehiculo instanceof Moto)) {
                new Alert(Alert.AlertType.ERROR,
                        "En dificultad DIFÍCIL solo se puede jugar con MOTO",
                        ButtonType.OK).showAndWait();
                abrirGaraje(stage);
                permitido = false;
            }

            if (permitido) {
                vehiculo.cargarNaftaCompleta();
                RelojJuego reloj = new RelojJuego(tiempoLimite);
                MapaFX mapaFX = new MapaFX(mapa);
                Label etiquetaDia = new Label("Día: " + dia);
                etiquetaDia.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");
                Label creditosMisiones = new Label("Créditos: $" + garaje.getCreditos());
                creditosMisiones.setStyle("-fx-text-fill: white;");
                JugadorFX jugador = new JugadorFX(
                        mapa,
                        vehiculo,
                        mapaFX,
                        reloj,
                        garaje,
                        recompensaDinero,
                        recompensaCreditos,
                        () -> abrirGaraje(stage),
                        () -> abrirMenu(stage),
                        new JugadorFX.MiConsumer<Boolean>() {
                            @Override
                            public void accept(Boolean gano) {
                                finalizarMision(stage, dineroMisiones, creditosMisiones, etiquetaDia, gano, recompensaDinero, recompensaCreditos);
                            }
                        }
                );

                jugador.getLabelNafta().setStyle("-fx-text-fill: white;");
                jugador.getLabelTiempo().setStyle("-fx-text-fill: white;");
                StackPane mapaStack = new StackPane();
                mapaStack.getChildren().addAll(mapaFX, jugador);
                mapaFX.prefWidthProperty().bind(mapaStack.widthProperty());
                mapaFX.prefHeightProperty().bind(mapaStack.heightProperty());
                Button btnSalir = new Button("Salir");
                btnSalir.setOnAction(e -> abrirGaraje(stage));
                Button btnCargarNafta = new Button("⛽ Cargar nafta");

                btnCargarNafta.setOnAction(e -> {
                    if (vehiculo.getNivelNafta() == vehiculo.getCapacidadNafta()) {
                        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
                        alerta.setTitle("Tanque lleno");
                        alerta.setHeaderText(null);
                        alerta.setContentText("⛽ El tanque ya está lleno, no podés cargar más nafta.");
                        alerta.showAndWait();
                    } else if (garaje.getCreditos() <= 0) {
                        Alert alerta = new Alert(Alert.AlertType.WARNING);
                        alerta.setTitle("Sin créditos");
                        alerta.setHeaderText(null);
                        alerta.setContentText("💸 No tenés créditos para cargar nafta.");
                        alerta.showAndWait();

                    } else {
                        int costo = vehiculo.cargarNafta(5);
                        garaje.setCreditos(garaje.getCreditos() - costo);
                        jugador.getLabelNafta().setText(
                                "⛽ Nafta: " + vehiculo.getNivelNafta() + "/" + vehiculo.getCapacidadNafta()
                        );
                        creditosMisiones.setText("Créditos: $" + garaje.getCreditos());
                    }
                    jugador.requestFocus();
                });

                VBox hud = new VBox(10);
                hud.setPrefWidth(220);
                hud.setStyle("-fx-background-color: #333333; -fx-padding: 10;");
                hud.getChildren().addAll(etiquetaDia, jugador.getLabelNafta(), jugador.getLabelTiempo(), creditosMisiones, btnCargarNafta,btnSalir);
                HBox root = new HBox();
                root.getChildren().addAll(mapaStack, hud);
                HBox.setHgrow(mapaStack, Priority.ALWAYS);
                mapaStack.prefHeightProperty().bind(root.heightProperty());
                Scene escena = new Scene(root, 1000, 600);
                stage.setScene(escena);

                jugador.requestFocus();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void finalizarMision(Stage stage,
                                 Label dineroMisiones,
                                 Label creditosMisiones,
                                 Label etiquetaDia,
                                 boolean gano,
                                 int recompensaDinero,
                                 int recompensaCreditos) {

        dia++;

        int dinero = garaje.getDinero();
        int creditos = garaje.getCreditos();

        if (gano) {
            dinero += recompensaDinero;
            creditos += recompensaCreditos;
        } else {
            int penalizacion = recompensaCreditos / 2;
            creditos -= penalizacion;
        }
        int costoMantenimiento = garaje.obtenerCostoMantenimiento();
        creditos -= costoMantenimiento;

        if (creditos < 0) creditos = 0;

        garaje.setDinero(dinero);
        garaje.setCreditos(creditos);
        dineroMision = dinero;
        dineroMisiones.setText("Dinero: " + dinero);
        creditosMisiones.setText("Créditos: " + creditos);

        sumarDia(etiquetaDia);

        if (creditos == 0) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Game Over");
            alerta.setHeaderText("Te quedaste sin créditos");
            alerta.setContentText("La partida será eliminada.");
            alerta.showAndWait();

            borrarArchivoPartida();
            stage.setScene(crearMenu(stage));
        } else {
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
                writer.write("Dinero =" + garaje.getDinero());
                writer.newLine();
                writer.write("Espacios =" + garaje.getEspacios());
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

                                case "Dinero":
                                    garaje.setDinero(Integer.parseInt(partes[1].trim()));
                                    break;

                                case "Espacios":
                                    garaje.setEspacios(Integer.parseInt(partes[1].trim()));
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