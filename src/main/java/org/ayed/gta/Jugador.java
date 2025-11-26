package org.ayed.gta;

import org.ayed.tda.lista.Lista;

public class Jugador {
    private Coordenada posicion;
    private Vehiculo vehiculo;
    private Mapa mapa;
    private Gps gps;
    private Wasd wasd;
    private RelojJuego relojJuego;
    private int creditosColeccionados = 0;
    private boolean coleccionoVehiculoExotico = false;

    public Jugador(Coordenada inicio, Vehiculo v, Mapa m, Wasd w, RelojJuego r){
        this.posicion = inicio;
        this.vehiculo = v;
        this.mapa = m;
        this.wasd = w;
        this.relojJuego = r;
        this.gps = new Gps(inicio, m.getGrafo());
    }

    public Coordenada getPosicion(){
        return posicion;
    }

    public void setDestino(Coordenada d){
        gps.setDestino(d);
    }

    public boolean intentarMoverJugador(char tecla){
        Coordenada nueva = calcularNuevaCoordenada(tecla);
        if (nueva == null) return false;

        int x = nueva.getX();
        int y = nueva.getY();

        char[][] grid = mapa.getGrid();

        if (x < 0 || x >= grid.length || y < 0 || y >= grid[0].length){
            System.out.println("Movimiento invalido, te fuiste fuera del mapa");
            return false;
        }

        char celda = grid[x][y];
        if (!esCeldaTransitable(celda)){
            System.out.println("Movimiento invalido, terreno no transitable");
            return false;
        }

        int costo = obtenerCosto(celda, posicion, nueva);

        wasd.mover(tecla, vehiculo, costo);

        if (vehiculo.getNivelNafta() <= 0){
            System.out.println("Te quedaste sin nafta");
            return false;
        }

        posicion = nueva;

        gps.moverA(nueva);

        detectarRecompensa(celda);

        if (gps.llegoAlDestino()){
            System.out.println("LLegaste al destino de la mision!!!");
        }

        return true;
    }

    private int obtenerCosto(char celda, Coordenada desde, Coordenada hasta){
        int costo = (celda == 'R') ? 5 : 1;

        if (mapa.getGrafo().hayCongestion(desde, hasta)){
            System.out.println("Hay trafico, costo aumentado");
            costo *= 5;
        }
        return costo;
    }

    private boolean esCeldaTransitable(char celda){
        return (celda == 'B' || celda == 'R' || celda == 'A' || celda == 'V' || celda == 'M');
    }

    private Coordenada calcularNuevaCoordenada(char tecla){
        int x = posicion.getX();
        int y = posicion.getY();

        switch (Character.toUpperCase(tecla)){
            case 'W': return new Coordenada(x - 1, y);
            case 'S': return new Coordenada(x + 1, y);
            case 'A': return new Coordenada(x, y - 1);
            case 'D': return new Coordenada(x, y + 1);
        }
        return null;
    }

    public void detectarRecompensa(char celda){
        if (celda == 'M') {
            double prob = Math.random();

            if (prob < 0.95) {
                creditosColeccionados += 10;
                System.out.println("Coleccionaste 10 créditos");
            } else {
                coleccionoVehiculoExotico = true;
                System.out.println("Coleccionaste un vehiculo exotico!!!");
            }

            mapa.limpiarRecompensa(posicion);
        }
    }

    public void aplicarRecompensasDeMision(Mision mision){
        System.out.println("Mision completada, coleccionaste:");
        System.out.println("Ganaste $" + mision.getRecompensaDinero());
        System.out.println("Ganaste " + mision.getRecompensaCreditos() + "creditos");
        System.out.println("Coleccionaste " + creditosColeccionados + "creditos en la mision");

        if (coleccionoVehiculoExotico){
            System.out.println("Ganaste un vehiculo exotico");
        }

        creditosColeccionados = 0;
        coleccionoVehiculoExotico = false;
    }

    public void mostrarRutaOptima(){
        Lista<Coordenada> ruta = gps.getRutaOptimaDijkstra();
        System.out.println("Ruta Optima: ");
        for (int i = 0; i < ruta.tamanio(); i++){
            System.out.println(" -> " + ruta.dato(i));
        }
    }
}
