package org.ayed.gta;

import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.ayed.gta.Mapa;
import org.ayed.tda.lista.Lista;
import org.ayed.gta.Coordenada;

public class MapaFX extends Pane {

    private Mapa mapa;
    private int TAM = 40;

    public MapaFX(Mapa mapa) {
        this.mapa = mapa;
        dibujar();
    }

    private void dibujar() {
        for (int f = 0; f < mapa.getFilas(); f++) {
            for (int c = 0; c < mapa.getColumnas(); c++) {

                char celda = mapa.getCelda(f, c);

                Rectangle r = new Rectangle(c * TAM, f * TAM, TAM, TAM);

                switch (celda) {
                    case 'C': r.setFill(Color.LIGHTGRAY); break; // calle
                    case 'E': r.setFill(Color.BLACK); break;  // edificio
                    case 'T': r.setFill(Color.RED); break;    // tránsito
                    case 'R': r.setFill(Color.HOTPINK); break;      // recompensa
                    case 'S': r.setFill(Color.GREEN); break;     // salida
                    case 'D': r.setFill(Color.YELLOW); break;       // destino
                }

                r.setStroke(Color.BLACK);
                getChildren().add(r);
            }
        }
    }
    public void mostrarRuta(Lista<Coordenada> ruta) {
        getChildren().clear(); // borrar todo
        dibujar();             // volver a dibujar el mapa base

        if (ruta != null) {
            for (int i = 0; i < ruta.tamanio(); i++) {
                Coordenada c = ruta.dato(i);

                Rectangle r = new Rectangle(
                        c.getY() * TAM,
                        c.getX() * TAM,
                        TAM,
                        TAM
                );

                r.setFill(Color.LIGHTSKYBLUE);
                r.setOpacity(0.4);
                getChildren().add(r);
            }
        }
    }

    public int getTamCelda() {
        return TAM;
    }
}
