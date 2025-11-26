package org.ayed.gta;
/**
 * Representa una coordenada en un plano bidimensional.
 */
public class Coordenada {
    private int x;
    private int y;

    /**
     * Crea una nueva coordenada.
     * 
     * @param x valor X de la coordenada.
     * @param y valor Y de la coordenada.
     */
    public Coordenada(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Devuelve la componente X.
     * 
     * @return X.
     */
    public int getX() {
        return x;
    }

    /**
     * Devuelve la componente Y.
     * 
     * @return Y.
     */
    public int getY() {
        return y;
    }

    /**
     * Calcula la distancia Manhattan entre esta coordenada y otra.
     * 
     * @param otra coordenada destino.
     * @return distancia Manhattan.
     */
    public int distanciaA(Coordenada otra) {
        return Math.abs(this.x - otra.x) + Math.abs(this.y - otra.y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
