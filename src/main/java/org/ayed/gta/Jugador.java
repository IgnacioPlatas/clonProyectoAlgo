package org.ayed.gta;

import org.ayed.tda.lista.Lista;
import org.ayed.tda.grafo.Heuristica;

public class Jugador {
    private Coordenada posicion;
    private Vehiculo vehiculo;
    private Mapa mapa;
    private Gps gps;
    private Wasd wasd;
    private RelojJuego relojJuego;
    private int creditosColeccionados = 0;
    private boolean coleccionoVehiculoExotico = false;

    public Jugador(Coordenada inicio, Vehiculo v, Mapa m, Wasd w, RelojJuego r) {
        this.posicion = inicio;
        this.vehiculo = v;
        this.mapa = m;
        this.wasd = w;
        this.relojJuego = r;
        this.gps = new Gps(inicio, m.getGrafo());
    }

    public Coordenada getPosicion() {
        return posicion;
    }

    public void setDestino(Coordenada d) {
        gps.setDestino(d);
    }

    public boolean intentarMoverJugador(char tecla) {
        boolean movimientoRealizado = false;
        Coordenada nueva = calcularNuevaCoordenada(tecla);

        if (nueva != null) {
            int x = nueva.getX();
            int y = nueva.getY();
            char[][] grid = mapa.getGrid();

            boolean dentroDeMapa = (x >= 0 && x < grid.length && y >= 0 && y < grid[0].length);
            if (dentroDeMapa) {
                char celda = grid[x][y];
                if (esCeldaTransitable(celda)) {
                    int costo = obtenerCosto(celda, posicion, nueva);

                    // Procesa el movimiento
                    wasd.procesarMovimiento(vehiculo, costo);

                    posicion = nueva;
                    gps.moverA(nueva);

                    detectarRecompensa(celda);

                    if (gps.llegoAlDestino()) {
                        System.out.println("¡Llegaste al destino de la misión!");
                    }

                    movimientoRealizado = true;
                } else {
                    System.out.println("Movimiento inválido: terreno no transitable");
                }
            } else {
                System.out.println("Movimiento inválido: fuera del mapa");
            }
        } else {
            System.out.println("Movimiento inválido: tecla no reconocida");
        }

        return movimientoRealizado;
    }

    private int obtenerCosto(char celda, Coordenada desde, Coordenada hasta) {
        int costo = (celda == 'R') ? 5 : 1;
        if (mapa.getGrafo().hayCongestion(desde, hasta)) {
            System.out.println("Hay tráfico, costo aumentado");
            costo *= 5;
        }
        return costo;
    }

    private boolean esCeldaTransitable(char celda) {
        return (celda == 'B' || celda == 'R' || celda == 'A' || celda == 'V' || celda == 'M');
    }

    private Coordenada calcularNuevaCoordenada(char tecla) {
        Coordenada resultado = null;
        int x = posicion.getX();
        int y = posicion.getY();

        switch (Character.toUpperCase(tecla)) {
            case 'W': resultado = new Coordenada(x - 1, y); break;
            case 'S': resultado = new Coordenada(x + 1, y); break;
            case 'A': resultado = new Coordenada(x, y - 1); break;
            case 'D': resultado = new Coordenada(x, y + 1); break;
        }

        return resultado;
    }

    public void detectarRecompensa(char celda) {
        if (celda == 'M') {
            double prob = Math.random();
            if (prob < 0.95) {
                creditosColeccionados += 10;
                System.out.println("Coleccionaste 10 créditos");
            } else {
                coleccionoVehiculoExotico = true;
                System.out.println("Coleccionaste un vehículo exótico!!!");
            }
            mapa.limpiarRecompensa(posicion);
        }
    }

    public void aplicarRecompensasDeMision(Mision mision) {
        System.out.println("Misión completada, coleccionaste:");
        System.out.println("Ganaste $" + mision.getRecompensaDinero());
        System.out.println("Ganaste " + mision.getRecompensaCreditos() + " créditos");
        System.out.println("Coleccionaste " + creditosColeccionados + " créditos en la misión");

        if (coleccionoVehiculoExotico) {
            System.out.println("Ganaste un vehículo exótico");
        }

        creditosColeccionados = 0;
        coleccionoVehiculoExotico = false;
    }

    public void mostrarRutaOptima(String algoritmo, Heuristica<String> heuristica) {
        Lista<Coordenada> ruta = gps.getRutaOptima(algoritmo, heuristica);
        System.out.println("Ruta Óptima (" + algoritmo + "): ");
        for (int i = 0; i < ruta.tamanio(); i++) {
            System.out.println(" -> " + ruta.dato(i));
        }
    }
}
