package org.ayed.gta;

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
     * Busca vehículos en el inventario cuyo nombre contenga la cadena indicada.
     *
     * @param nombre Subcadena a buscar en el nombre del vehículo.
     * @return Vector de vehículos encontrados que coinciden con la búsqueda.
     */
    public Vector<Vehiculo> buscarVehiculoPorNombre(String nombre){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        nombre = nombre.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            if (transporte.getNombre().toLowerCase().contains(nombre)){
                encontrados.agregar(transporte);
            }
        }
        if (encontrados.tamanio() == 0) {
            System.out.println("No se encontraron vehículos con el nombre \"" + nombre + "\".");
        } else {
            System.out.println("Vehículos encontrados con el nombre \"" + nombre + "\":");
            for (int i = 0; i < encontrados.tamanio(); i++) {
                System.out.println(encontrados.dato(i).getNombre());
            }
        }
        return encontrados;
    }

    /**
     * Busca vehículos en el inventario cuya marca (primer palabra del nombre) coincida
     * con la cadena indicada.
     *
     * @param nombre Marca a buscar.
     * @return Vector de vehículos encontrados de la marca indicada.
     */
    public Vector<Vehiculo> buscarVehiculoPorMarca(String nombre){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        nombre = nombre.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            String[] partes = transporte.getNombre().split(" ");
            String marca = partes[0].toLowerCase();
            if (marca.contains(nombre)){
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
            return null;
        }

        if (encontrado.getTipo() == TipoVehiculo.EXOTICO){
            System.out.println("Este vehiculo es exótico y solo se consigue si completas misiones");
            return null;
        }

        if (dineroJugador < encontrado.getPrecio()){
            System.out.println("No tienes suficiente dinero para comprar el vehiculo");
            return null;
        }

        garaje.agregarVehiculo(encontrado);

        if (indice != -1){
            inventario.eliminar(indice);
        }

        System.out.println("Compraste el vehiculo: " + encontrado.getNombre());
        return encontrado;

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
