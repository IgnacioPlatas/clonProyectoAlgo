package org.ayed.gta;

import org.ayed.tda.vector.Vector;

public class Concesionario {
    private Vector<Vehiculo> inventario;

    public Concesionario(){
        inventario = new Vector<Vehiculo>();
        cargarInventario();
    }

    private void cargarInventario(){
        inventario.agregar(new Vehiculo("Peugeot 306", TipoVehiculo.AUTO, 2000, 50));
        inventario.agregar(new Vehiculo("Peugeot 307", TipoVehiculo.AUTO, 2500, 55));
        inventario.agregar(new Vehiculo("Peugeot 308", TipoVehiculo.AUTO, 3000, 60));

        inventario.agregar(new Vehiculo("Lamborghini Temerario", TipoVehiculo.AUTO, 60000, 70));
        inventario.agregar(new Vehiculo("Lamborghini Diablo", TipoVehiculo.AUTO, 30000, 40));
        inventario.agregar(new Vehiculo("Lamborghini Revuelto", TipoVehiculo.AUTO, 70000, 80));
        inventario.agregar(new Vehiculo("Lamborghini Urus", TipoVehiculo.AUTO, 50000, 60));
        inventario.agregar(new Vehiculo("Lamborghini Aventador", TipoVehiculo.AUTO, 40000, 50));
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

    }
}
