package org.ayed.gta;

import org.ayed.tda.vector.Vector;

public class Concesionario {
    private Vector<Vehiculo> inventario;

    public Concesionario(){
        inventario = new Vector<Vehiculo>();
        cargarInventario();
    }

    private void cargarInventario(){
        inventario.agregar(new Auto("Peugeot 306", 2000, 50));
        inventario.agregar(new Auto("Peugeot 307", 2500, 55));
        inventario.agregar(new Auto("Peugeot 308", 3000, 60));

        inventario.agregar(new Auto("Lamborghini Temerario",6000, 70));
        inventario.agregar(new Auto("Lamborghini Diablo", 3000, 40));
        inventario.agregar(new Auto("Lamborghini Revuelto",7000, 80));
        inventario.agregar(new Auto("Lamborghini Urus",5000, 60));
        inventario.agregar(new Auto("Lamborghini Aventador",4000, 50));

        inventario.agregar(new Moto("Oppressor MK II",2000, 30));
        inventario.agregar(new Moto("Bati 801",1500, 20));
        inventario.agregar(new Moto("Hakuchou Drag",2100, 30));
        inventario.agregar(new Moto("Shotaro",2500, 40));
        inventario.agregar(new Moto("Nagasaki Shinobi",1600, 25));
    }


    public Vector<Vehiculo> buscarVehiculoPorNombre(String nombre){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        nombre = nombre.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            if (transporte.getNombre().toLowerCase().contains(nombre)){
                encontrados.agregar(transporte);
            }
        }
        return encontrados;
    }

    public Vector<Vehiculo> buscarVehiculoPorMarca(String nombre){
        Vector<Vehiculo> encontrados = new Vector<Vehiculo>();

        nombre = nombre.toLowerCase();

        for (int i = 0; i < inventario.tamanio(); i++){
            Vehiculo transporte = inventario.dato(i);
            String marca = transporte.getNombre().split(" ")[0];
            if (marca.toLowerCase().contains(nombre)){
                encontrados.agregar(transporte);
            }
        }
        return encontrados;
    }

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

    public void mostrarInventario(){
        for (int i = 0; i < inventario.tamanio(); i++){
            System.out.println(inventario.dato(i));
        }
    }
}
