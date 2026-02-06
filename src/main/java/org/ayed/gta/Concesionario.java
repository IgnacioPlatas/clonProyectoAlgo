package org.ayed.gta;

import javafx.scene.control.Label;
import org.ayed.tda.vector.Vector;

public class Concesionario {
    private Vector<Vehiculo> inventario;

    /**
     * Constructor
     */
    public Concesionario(){
        inventario = new Vector<Vehiculo>();
        cargarInventario();
    }

    /**
     * Carga el inventario con vehículos predeterminados (autos y motos).
     * Método privado utilizado en el constructor.
     */
    private void cargarInventario(){
        inventario.agregar(new Auto("Peugeot 306", 2000, 50));
        inventario.agregar(new Auto("Peugeot 307", 2500, 55));
        inventario.agregar(new Auto("Peugeot 308", 3000, 60));

        inventario.agregar(new Auto("Lamborghini Temerario",6000, 70));
        inventario.agregar(new Auto("Lamborghini Diablo", 3000, 40));
        inventario.agregar(new Auto("Lamborghini Revuelto",7000, 80));
        inventario.agregar(new Auto("Lamborghini Urus",5000, 60));
        inventario.agregar(new Auto("Lamborghini Aventador",4000, 50));

        inventario.agregar(new Moto("Oppressor MK II",2000, 30, 2));
        inventario.agregar(new Moto("Bati 801",1500, 20, 2));
        inventario.agregar(new Moto("Hakuchou Drag",2100, 30, 2));
        inventario.agregar(new Moto("Shotaro",2500, 40, 2));
        inventario.agregar(new Moto("Nagasaki Shinobi",1600, 25, 2));
    }

    /**
     * Devuelve el inventario completo de vehiculos.
     * @return Vector de vehiculos.
     */
    public Vector<Vehiculo> getVehiculos() {
        return this.inventario;
    }

    /**
     * Busca vehículos en el inventario cuyo nombre contenga la cadena indicada.
     *
     * @param nombreBuscado Subcadena a buscar en el nombre del vehículo.
     * @return Vector de vehículos encontrados que coinciden con la búsqueda.
     */
    public Vector<Vehiculo> buscarVehiculoPorNombre(String nombreBuscado){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        nombreBuscado = nombreBuscado.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            if (transporte.getNombre().toLowerCase().contains(nombreBuscado)){
                encontrados.agregar(transporte);
            }
        }

        return encontrados;
    }

    /**
     * Busca vehículos en el inventario cuya marca (primer palabra del nombre) coincida
     * con la cadena indicada.
     *
     * @param marcaBuscada Marca a buscar.
     * @return Vector de vehículos encontrados de la marca indicada.
     */
    public Vector<Vehiculo> buscarVehiculoPorMarca(String marcaBuscada){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        marcaBuscada = marcaBuscada.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            if (transporte.getMarca().toLowerCase().contains(marcaBuscada)) {
                encontrados.agregar(transporte);
            }
        }
        return encontrados;
    }


    /**
     * Permite comprar un vehículo por su nombre.
     * Verifica que exista en el inventario, que no sea exótico y que el jugador tenga suficiente dinero.
     * Si la compra es exitosa, agrega el vehículo al garaje del jugador y lo elimina del inventario.
     *
     * @param nombre Nombre exacto del vehículo a comprar.
     * @param garaje Garaje del jugador donde se agregará el vehículo comprado.
     * @param dineroJugador Cantidad de dinero disponible del jugador.
     * @return El vehículo comprado si la operación fue exitosa, o null si no se pudo comprar.
     */
    public Vehiculo comprarVehiculoPorNombre(String nombre, Garaje garaje, int dineroJugador){
        Vehiculo resultado = null;
        Vehiculo encontrado = null;
        int indice = -1;
        int i = 0;

        while (i < inventario.tamanio() && encontrado == null){
            Vehiculo transporte = inventario.dato(i);
            if (transporte.getNombre().equalsIgnoreCase(nombre)){
                encontrado = transporte;
                indice = i;
            }
            i++;
        }

        if (encontrado == null){
            System.out.println("No se encontró un vehiculo con ese nombre");
        }
        else if (encontrado.getTipo() == TipoVehiculo.EXOTICO){
            System.out.println("Este vehiculo es exótico y solo se consigue si completas misiones");
        }
        else if (dineroJugador < encontrado.getPrecio()){
            System.out.println("No tienes suficiente dinero para comprar el vehiculo");
        }
        else {
            int dineroRestante = dineroJugador - encontrado.getPrecio();
            garaje.setDinero(dineroRestante);

            this.getVehiculos().eliminar(indice);

            System.out.println("Compraste el vehículo: " + encontrado.getNombre());

            if (garaje.vehiculosEnEspera() < garaje.getCapacidadMaxima()){
                garaje.agregarVehiculo(encontrado);
            } else {
                garaje.getZonaEspera().agregar(encontrado);
            }

            resultado = encontrado;
        }

        return resultado;

    }

    /**
     * Muestra por consola todos los vehículos disponibles en el inventario del concesionario.
     */
    public void mostrarInventario(){
        System.out.println("INVENTARIO DEL CONCESIONARIO");
        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo vehiculo = inventario.dato(i);
            System.out.println(vehiculo.getNombre() + " - Precio: $" + vehiculo.getPrecio());
        }
    }
}
