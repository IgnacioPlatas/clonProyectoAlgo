package org.ayed.gta;

/**
 * Clase que administra las misiones disponibles en el juego.
 */
public class ManejadorMisiones {
    private Mision[] misiones;
    private int cantidad;

    /**
     * Crea un manejador de misiones con capacidad máxima.
     * 
     * @param capacidad máxima de misiones que puede contener.
     */
    public ManejadorMisiones(int capacidad) {
        misiones = new Mision[capacidad];
        cantidad = 0;
    }

    /**
     * Genera una misión aleatoria de la dificultad indicada y la agrega al manejador.
     * 
     * @param dificultad Dificultad de la misión a generar. Debe ser un valor del enum {@link Mision.Dificultad}
     * @param mapa Mapa sobre el cual generar la misión.
     * @throws ExcepcionMision si se supera la capacidad máxima.
     */
    public void generarMision(Mision.Dificultad dificultad, Mapa mapa) {
        if (cantidad >= misiones.length) {
            throw new ExcepcionMision("No se puede generar más misiones, capacidad llena.");
        }
        misiones[cantidad] = new Mision(dificultad, mapa);
        cantidad++;
    }

    /**
     * Devuelve la misión en la posición indicada.
     * 
     * @param indice índice de la misión.
     * @return Misión solicitada.
     * @throws ExcepcionMision si el índice es inválido.
     */
    public Mision getMision(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new ExcepcionMision("Índice de misión inválido.");
        }
        return misiones[indice];
    }

    /**
     * Devuelve la cantidad de misiones generadas hasta el momento.
     */
    public int getCantidadMisiones() {
        return cantidad;
    }

    /**
     * Asigna un vehículo a la misión indicada.
     * 
     * @param indice índice de la misión.
     * @param vehiculo vehículo a asignar.
     */
    public void asignarVehiculoAMision(int indice, Vehiculo vehiculo) {
        getMision(indice).asignarVehiculo(vehiculo);
    }

    /**
     * Devuelve todas las misiones generadas en formato de texto.
     */
    public String listarMisiones() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < cantidad; i++) {
            sb.append(i).append(": ").append(misiones[i]).append("\n\n");
        }
        return sb.toString();
    }
}
