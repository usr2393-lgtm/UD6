package net.salesianos.ejercicio3;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class App3 {
    public static void main(String[] args) {

        ArrayList<Videojuego> lista = new ArrayList<>(); // Lista de videojuegos

        try {
            // Leer CSV completo
            List<String> lineas = Files.readAllLines(Path.of("videojuegos.csv"));

            // Saltar cabecera
            for (int i = 1; i < lineas.size(); i++) {
                String[] campos = lineas.get(i).split(","); // Separar por comas
                String titulo = campos[0];
                String genero = campos[1];
                int horas = Integer.parseInt(campos[2]);

                lista.add(new Videojuego(titulo, genero, horas)); // Añadir a la lista
            }

            int total = lista.size(); // Total juegos
            int sumaHoras = 0;        // Suma de horas
            Videojuego max = lista.get(0); // Más jugado

            // Recorrer lista
            for (Videojuego v : lista) {
                sumaHoras += v.getHorasJugadas();
                if (v.getHorasJugadas() > max.getHorasJugadas()) max = v;
            }

            double media = (double) sumaHoras / total; // Media

            // Crear resumen
            String resumen =
                "Total videojuegos: " + total + "\n" +
                "Total horas: " + sumaHoras + "\n" +
                "Media horas: " + media + "\n" +
                "Más jugado: " + max.getTitulo();

            // Guardar resumen
            Files.writeString(Path.of("resumen_videojuegos.txt"), resumen);

            // Añadir log sin borrar
            Files.writeString(
                Path.of("log_videojuegos.txt"),
                "Ejecución correcta\n",
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
            );

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage()); // Error lectura/escritura
        }
    }
}

