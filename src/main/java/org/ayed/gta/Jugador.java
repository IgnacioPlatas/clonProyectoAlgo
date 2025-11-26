package org.ayed.gta;

public class Jugador {
    private Coordenada posicion;
    private Vehiculo vehiculo;
    private Mapa mapa;
    private Gps gps;
    private Wasd wasd;

    public Jugador(Coordenada inicio, Vehiculo v, Mapa m, Wasd w){
        this.posicion = inicio;
        this.vehiculo = v;
        this.mapa = m;
        this.wasd = w;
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
        if (celda != 'B' && celda != 'R' && celda != 'A' && celda != 'V' && celda != 'M'){
            System.out.println("Movimiento invalido, hay un edificio");
            return false;
        }

        int costo = (celda == 'R') ? 5 : 1;

        if (celda == 'M') costo *= 5;

        wasd.mover(tecla, vehiculo, costo);

        if (vehiculo.getNivelNafta() <= 0) return false;

        posicion = nueva;

        gps.moverA(posicion);

        if (gps.llegoAlDestino()){
            System.out.println("LLegaste al destino");
        }

        return true;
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
}
