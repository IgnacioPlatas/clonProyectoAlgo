package org.ayed.gta;

public class RelojJuego {
    private double minutos = 0;
    private double limiteTiempo;
    /**
     * Constructor
     *
     * @param limiteTiempo Minutos máximos permitidos para la misión.
     */
    public RelojJuego(double limiteTiempo) {
        this.minutos = 0.0;
        this.limiteTiempo = limiteTiempo;
    }

    /**
     * Avanza el reloj en un minuto (se usa cada vez que el jugador se mueve).
     * Si el tiempo llega o supera el límite, la misión debería considerarse fallida.
     */
    public void avanzarUnMinuto() {
        minutos++;
    }

    /**
     * Avanza el reloj una cantidad específica de minutos.
     *
     * @param cantidad Minutos a sumar.
     */
    public void avanzar(double cantidad) {
        if (cantidad > 0 && !tiempoAgotado()) {
            minutos += cantidad;
            if (minutos > limiteTiempo) {
                minutos = limiteTiempo;
            }
        }
    }

    /**
     * Reinicia el tiempo del reloj a cero.
     */
    public void reiniciar() {
        minutos = 0.0;
    }

    /**
     * Indica si el tiempo de la misión se ha agotado.
     *
     * @return true si el tiempo excede o alcanza el límite, false en caso contrario.
     */
    public boolean tiempoAgotado() {
        return minutos >= limiteTiempo;
    }

    /**
     * Devuelve los minutos transcurridos desde el inicio de la misión.
     *
     * @return Minutos actuales.
     */
    public double getMinutos() {
        return minutos;
    }

    /**
     * Devuelve el límite máximo de tiempo permitido.
     *
     * @return Límite de tiempo en minutos.
     */
    public double getLimiteTiempo() {
        return limiteTiempo;
    }

    /**
     * Cambia el límite de tiempo para la misión.
     *
     * @param limiteTiempo Nuevo límite de tiempo.
     */
    public void setLimiteTiempo(double limiteTiempo) {
        this.limiteTiempo = limiteTiempo;
    }
}



