package org.ayed.gta;

import java.util.Scanner;

public class Menu {

    private Garaje garaje;
    private Scanner sc;


    public Menu(Garaje garaje) {
        this.garaje = garaje;
        this.sc = new Scanner(System.in);
    }

    /**
     * Muestra el menú y permite al usuario interactuar con el garaje.
     */
    public void mostrar() {
        int opcion = -1;
        while (opcion != 0) {
            System.out.println("\n--- MENÚ GARAGE ---");
            System.out.println("1. Agregar vehículo");
            System.out.println("2. Eliminar vehículo");
            System.out.println("3. Mostrar vehículos");
            System.out.println("4. Mejorar garaje");
            System.out.println("5. Agregar créditos");
            System.out.println("6. Valor total del garaje");
            System.out.println("7. Costo de mantenimiento diario");
            System.out.println("8. Guardar garaje en archivo");
            System.out.println("9. Cargar garaje desde archivo");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción(1 al 0): ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    agregarVehiculo();
                    break;
                case 2:
                    eliminarVehiculo();
                    break;
                case 3:
                    mostrarVehiculos();
                    break;
                case 4:
                    mejorarGaraje();
                    break;
                case 5:
                    agregarCreditos();
                    break;
                case 6:
                    System.out.println("Valor total del garaje: $" + garaje.obtenerValorTotal());
                    break;
                case 7:
                    System.out.println("Costo diario de mantenimiento: $" + garaje.obtenerCostoMantenimiento());
                    break;
                case 8:
                    ManejoArchivo.guardarGaraje(garaje);
                    System.out.println("Garaje guardado correctamente.");
                    break;
                case 9:
                    garaje = ManejoArchivo.cargarGaraje();
                    System.out.println("Garaje cargado correctamente.");
                    break;
                case 0:
                    System.out.println("Saliendo del menú...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }

    private void agregarVehiculo() {
        System.out.print("Nombre del vehículo: ");
        String nombre = sc.nextLine();

        System.out.print("Tipo (AUTO/MOTO/EXOTICO): ");
        String tipo = sc.nextLine().toUpperCase();

        System.out.print("Precio: ");
        int precio = Integer.parseInt(sc.nextLine());

        System.out.print("Capacidad de nafta en litros: ");
        int capacidadNafta = Integer.parseInt(sc.nextLine());

        Vehiculo v = null;

        switch (tipo) {
            case "AUTO":
                v = new Auto(nombre, precio, capacidadNafta);
                break;

            case "MOTO":
                System.out.print("Cantidad de ruedas: ");
                int rueda = Integer.parseInt(sc.nextLine());
                v = new Moto(nombre, precio, capacidadNafta, rueda);
                break;

            case "EXOTICO":
                System.out.print("Cantidad de ruedas: ");
                int ruedas = Integer.parseInt(sc.nextLine());
                v = new Exotico(nombre, precio, capacidadNafta, ruedas);
                break;

            default:
                System.out.println("Tipo inválido. Debe ser AUTO, MOTO o EXOTICO.");
                return;
        }

        try {
            garaje.agregarVehiculo(v);
            System.out.println("Vehículo agregado correctamente.");
        } catch (ExcepcionGaraje e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void eliminarVehiculo() {
        System.out.print("Nombre del vehículo a eliminar: ");
        String nombre = sc.nextLine();
        try {
            garaje.eliminarVehiculo(nombre);
            System.out.println("Vehículo eliminado correctamente.");
        } catch (ExcepcionGaraje e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void mostrarVehiculos() {
        System.out.println("--- VEHÍCULOS EN EL GARAGE ---");
        for (int i = 0; i < garaje.getVehiculos().tamanio(); i++) {
            System.out.println(garaje.getVehiculos().dato(i));
        }
    }

    private void mejorarGaraje() {
        try {
            garaje.mejorarGaraje();
            System.out.println("Garaje mejorado correctamente.");
        } catch (ExcepcionGaraje e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void agregarCreditos() {
        System.out.print("Cantidad de créditos a agregar: ");
        int c = Integer.parseInt(sc.nextLine());
        try {
            garaje.agregarCreditos(c);
            System.out.println("Créditos agregados correctamente.");
        } catch (ExcepcionGaraje e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
