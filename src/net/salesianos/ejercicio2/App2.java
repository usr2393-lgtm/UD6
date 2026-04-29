package net.salesianos.ejercicio2;

import java.util.*;

public class App2 {
    public static void main(String[] args) {

        HashSet<Asistente> asistentes = new HashSet<>(); // Set sin duplicados
        int intentos = 0; // Contador de intentos

        // Añadir asistentes
        intentos++; asistentes.add(new Asistente("111A", "Elena", "DAM1"));
        intentos++; asistentes.add(new Asistente("222B", "Hugo", "DAM1"));
        intentos++; asistentes.add(new Asistente("333C", "Sara", "DAW1"));
        intentos++; asistentes.add(new Asistente("111A", "Elena repetida", "DAM2")); // Duplicado
        intentos++; asistentes.add(new Asistente("444D", "Marcos", "DAW1"));
        intentos++; asistentes.add(new Asistente("555E", "Lucía", "DAM1"));

        // Mostrar set
        System.out.println("Asistentes:");
        for (Asistente a : asistentes) System.out.println(a);

        // Intentos vs reales
        System.out.println("\nIntentos: " + intentos);
        System.out.println("Reales: " + asistentes.size());

        // Explicación: HashSet evita duplicados usando equals() y hashCode()

        HashMap<String, Integer> grupos = new HashMap<>(); // Mapa grupo → cantidad

        // Contar asistentes por grupo
        for (Asistente a : asistentes) {
            grupos.put(a.getGrupo(), grupos.getOrDefault(a.getGrupo(), 0) + 1);
        }

        // Mostrar mapa
        System.out.println("\nMapa de grupos:");
        System.out.println(grupos);

        // Mostrar DAM1
        System.out.println("\nDAM1 tiene: " + grupos.get("DAM1"));

        // Comprobar ASIR1
        System.out.println("¿Existe ASIR1? " + grupos.containsKey("ASIR1"));

        // Eliminar ASIR1 si existe
        grupos.remove("ASIR1");

        // Mostrar claves
        System.out.println("\nClaves del mapa:");
        System.out.println(grupos.keySet());
    }
}
