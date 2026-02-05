package org.ayed.gta;

import org.ayed.tda.vector.Vector;
import org.ayed.tda.lista.Lista;
import org.ayed.tda.lista.Cola;

public class Garaje {

    public static final int COSTO_POR_ESPACIO = 50;
    private static final int COSTO_POR_LITRO = 1;

    private Lista<Vehiculo> vehiculos;
    private Cola<Vehiculo> espera;
    private int creditos;
    private int capacidadMaxima;
    private int dinero;

    /**
     * Constructor de garaje con capacidad inicial de 5 vehículos y 0 créditos.
     */
    public Garaje() {
        this.capacidadMaxima = 5;
        this.creditos = 0;
        this.vehiculos = new Lista<>();
        this.espera = new Cola<>();

    }

    /**
     * Agrega un vehículo al garaje si hay espacio disponible.
     *
     * @param vehiculo 		Vehículo a agregar.
     * @throws ExcepcionGaraje si el garaje está lleno.
     */
    public void agregarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new ExcepcionGaraje("No se puede agregar un vehículo nulo.");
        }
        if (vehiculos.tamanio() < capacidadMaxima) {
            vehiculos.agregar(vehiculo);
        } else {

            espera.agregar(vehiculo);
        }
    }

    /**
     * Elimina un vehículo activo por nombre exacto. No toca la zona de espera.
     */
    public void eliminarVehiculo(String nombre) {
        if (nombre == null) throw new ExcepcionGaraje("Nombre inválido.");
        boolean encontrado = false;
        for (int i = 0; i < vehiculos.tamanio() && !encontrado; i++) {
            Vehiculo v = vehiculos.dato(i);
            if (v != null && nombre.equals(v.getNombre())) {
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

    public void comprarEspacios(int espacios) {
        if (espacios <= 0) throw new ExcepcionGaraje("La cantidad de espacios debe ser positiva.");
        int costo = espacios * COSTO_POR_ESPACIO;
        if (creditos < costo) {
            throw new ExcepcionGaraje("Créditos insuficientes. Requiere: " + costo + ", disponibles: " + creditos);
        }
        creditos -= costo;
        setEspacios(capacidadMaxima + espacios);


        moverVehiculosDeEsperaAlGaraje();
    }

    /**
     * Carga todos los tanques de todos los vehículos del garaje hasta su capacidad máxima.
     * Cada litro cuesta $1.
     *
     * @return costo total de cargar todos los tanques.
     */
    public int cargarTanquesMasivo() {
        int costoTotal = 0;

        for (int i = 0; i < vehiculos.tamanio(); i++) {
            Vehiculo v = vehiculos.dato(i);

            if (v != null) {
                int costo = v.cargarNaftaCompleta();
                costoTotal += costo;
            }
        }

        return costoTotal;
    }

    public void mejorarGaraje() {
        comprarEspacios(1);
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
     * Devuelve una lista NUEVA con los vehículos activos del tipo indicado.
     */
    public Lista<Vehiculo> obtenerPorTipo(TipoVehiculo tipo) {
        Lista<Vehiculo> res = new Lista<>();
        for (int i = 0; i < vehiculos.tamanio(); i++) {
            Vehiculo v = vehiculos.dato(i);
            if (v != null && v.getTipo() == tipo) {
                res.agregar(v);
            }
        }
        return res;
    }
    /**
     * Devuelve los vehículos.
     * 
     * @return vehiculos	Vehículos a devolver.
     */
    public Lista<Vehiculo> getVehiculos() {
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

    public Cola<Vehiculo> getZonaEspera() { return espera; }

    public void moverVehiculosDeEsperaAlGaraje() {
        // Verificamos si hay vehículos en espera y los agregamos al garaje si hay espacio disponible
        while (vehiculos.tamanio() < capacidadMaxima && !espera.vacio()) {
            Vehiculo siguiente = espera.eliminar();  // Sacamos un vehículo de la cola de espera
            vehiculos.agregar(siguiente);  // Lo agregamos al garaje
        }
    }

    public int getEspacios(){
        return capacidadMaxima;
    }
    public void setEspacios(int espacios){
        if (espacios < 0){
            throw new ExcepcionGaraje("El numero de espacios no puede ser negativo");
        }
        this.capacidadMaxima = espacios;
    }


    public int ocupados() { return vehiculos.tamanio(); }
    public int vehiculosEnEspera() { return espera.tamanio(); }
    public boolean hayLugar() { return vehiculos.tamanio() < capacidadMaxima; }

    public int getDinero() {
    return this.dinero;
}

    public void setDinero(int dinero) {
    this.dinero = dinero;
}
}

