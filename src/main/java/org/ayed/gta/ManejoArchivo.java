package org.ayed.gta;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ManejoArchivo {
    /**
     * Guarda todos los vehículos de un garaje en el archivo datosVehiculo.csv.
     *
     * @param garaje 	Garaje que contiene los vehículos a guardar.
     */
    public static void guardarGaraje(Garaje garaje) {
        try (FileWriter fw = new FileWriter("datosVehiculo.csv", false);
             BufferedWriter bw = new BufferedWriter(fw)) {

            // Guardar capacidad máxima y créditos en la primera línea, con formato: CAPACIDAD_MÁXIMA, CRÉDITOS,
            bw.write(garaje.getCapacidadMaxima() + "," + garaje.getCreditos());
            bw.newLine();

            // Guardar cada vehículo en una línea, con formato: NOMBRE, PRECIO, TIPO, CANTIDAD_RUEDAS, CAPACIDAD_GASOLINA
            for (int i = 0; i < garaje.getVehiculos().tamanio(); i++) {
                Vehiculo v = garaje.getVehiculos().dato(i);
                String fila = v.getNombre() + "," + v.getPrecio() + "," + v.getTipo() + "," + v.getCantRuedas() + "," + v.getCapacidadNafta();
                bw.write(fila);
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    /**
     * Carga un garaje a partir del archivo datosVehiculo.csv.
     *
     * @return Garaje con los vehículos cargados.
     */
    public static Garaje cargarGaraje() {
        Garaje garaje = new Garaje();
        try (BufferedReader br = new BufferedReader(new FileReader("datosVehiculo.csv"))) {
            String linea = br.readLine();

            if (linea != null) {
                // Primera línea: capacidad máxima y créditos
                String[] datosCabecera = linea.split(",");
                int capacidad = Integer.parseInt(datosCabecera[0]);
                int creditos = Integer.parseInt(datosCabecera[1]);

                garaje.setCapacidadMaxima(capacidad);
                garaje.setCreditos(creditos);

                // Resto de líneas: vehículos. Nombre, Precio, Tipo, Cantidad de Ruedas y Capacidad de Nafta.
                while ((linea = br.readLine()) != null) {
                    String[] datos = linea.split(",");
                    if (datos.length == 5) {
                        String nombre = datos[0];
                        int precio = Integer.parseInt(datos[1]);
                        TipoVehiculo tipo = TipoVehiculo.valueOf(datos[2]);
                        int cantRuedas = Integer.parseInt(datos[3]);
                        int capacidadNafta = Integer.parseInt(datos[4]);

                        Vehiculo v = new Vehiculo(nombre, tipo, precio, capacidadNafta);
                        garaje.agregarVehiculo(v);
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Error al cargar el archivo: " + e.getMessage());
        }

        return garaje;
    }
}
