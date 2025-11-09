package org.ayed.gta;

import org.ayed.tda.vector.Vector;

public class Garaje {
    private Vector<Vehiculo> vehiculos;
    private int capacidadMaxima;
    private int creditos;

    /**
     * Constructor de garaje con capacidad inicial de 5 vehículos y 0 créditos.
     */
    public Garaje() {
        this.capacidadMaxima = 5;
        this.creditos = 0;
        this.vehiculos = new Vector<Vehiculo>();
    }

    /**
     * Agrega un vehículo al garaje si hay espacio disponible.
     *
     * @param vehiculo 		Vehículo a agregar.
     * @throws ExcepcionGaraje si el garaje está lleno.
     */
    public void agregarVehiculo(Vehiculo vehiculo) {
        if (vehiculos.tamanio() >= capacidadMaxima) {
            if (creditos >= 50) {
                mejorarGaraje();
            } else {
                throw new ExcepcionGaraje("El garaje está lleno. Mejore el garaje para agregar más vehículos.");
            }
        }
        vehiculos.agregar(vehiculo);
    }

    /**
     * Elimina un vehículo del garaje por su nombre.
     *
     * @param nombre 		Nombre del vehículo a eliminar.
     * @throws ExcepcionGaraje si no existe un vehículo con ese nombre.
     */
    public void eliminarVehiculo(String nombre) {
        boolean encontrado = false;
        for (int i = 0; i < vehiculos.tamanio() && !encontrado; i++) {
            if (vehiculos.dato(i).getNombre().equals(nombre)) {
                vehiculos.eliminar(i);
                encontrado = true;
            }
        }
        if (!encontrado) {
            throw new ExcepcionGaraje("No existe un vehículo con el nombre: " + nombre);
        }
    }

    /**
     * Agrega créditos al garaje.
     *
     * @param creditos       Cantidad de créditos a agregar.
     * @throws ExcepcionGaraje si se intenta agregar una cantidad de créditos negativa.
     */
    public void agregarCreditos(int creditos) {
        if (creditos < 0) {
            throw new ExcepcionGaraje("No se pueden agregar créditos negativos.");
        }
        this.creditos += creditos;
    }

    /**
     * Mejora permanentemente el garaje agregando 1 espacio. El costo es de 50 créditos.
     *
     * @throws ExcepcionGaraje si no hay créditos suficientes.
     */
    public void mejorarGaraje() {
        if (creditos < 50) {
            throw new ExcepcionGaraje("No hay créditos suficientes para mejorar el garaje.");
        }
        creditos -= 50;
        capacidadMaxima++;
    }

    /**
     * Obtiene el valor total de todos los vehículos del garaje.
     *
     * @return total	Suma de los precios de todos los vehículos.
     */
    public int obtenerValorTotal() {
        int total = 0;
        for (int i = 0; i < vehiculos.tamanio(); i++) {
            total += vehiculos.dato(i).getPrecio();
        }
        return total;
    }

    /**
     * Obtiene el costo total de mantenimiento diario del garaje.
     *
     * @return total	Costo en pesos.
     */
    public int obtenerCostoMantenimiento() {
        int total = 0;
        for (int i = 0; i < vehiculos.tamanio(); i++) {
            total += vehiculos.dato(i).calcularCostoMantenimiento();
        }
        return total;
    }

    /**
     * Muestra todos los vehículos almacenados en el garaje.
     *
     * @return Cadena con la información de todos los vehículos. También puede devolver que el garaje está vacío.
     */
    public String mostrarVehiculos() {
        if (vehiculos.tamanio() == 0) {
            return "El garaje está vacío.";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vehiculos.tamanio(); i++) {
            sb.append(vehiculos.dato(i).toString()).append("\n");
        }
        return sb.toString();
    }
    
    /**
     * Devuelve los vehículos.
     * 
     * @return vehiculos	Vehículos a devolver.
     */
    public Vector<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    /**
     * Devuelve la capacidad maxima del garaje, el espacio disponible total.
     * 
     * @return capacidadMaxima	Capacidad total del espacio de garaje.
     */
    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    /**
     * Devuelve los créditos disponibles.
     * 
     * @return creditos		Créditos disponibles.
     */
    public int getCreditos() {
        return creditos;
    }

    /**
     * Setea la capacidad maxima del garaje.
     * 
     * @param capacidadMaxima	Nueva capacidad del garaje.
     */
    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    /**
     * Setea la cantidad de créditos.
     * 
     * @param creditos	Nueva cantidad de créditos.
     */
    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }
}
