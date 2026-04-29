package net.salesianos.ejercicio1;

import java.util.*;

public class App {
    public static void main(String[] args) {

        Queue<Reparacion> cola = new LinkedList<>(); // Cola de reparaciones
        Stack<Reparacion> pila = new Stack<>();      // Historial en pila

        // Añadir reparaciones
        cola.add(new Reparacion("R001", "Ana", "Cambio de pantalla", false));
        cola.add(new Reparacion("R002", "Luis", "Batería dañada", true));
        cola.add(new Reparacion("R003", "Marta", "Teclado roto", false));
        cola.add(new Reparacion("R004", "Pedro", "Puerto de carga", true));

        // Mostrar cola completa
        System.out.println("Reparaciones pendientes:");
        for (Reparacion r : cola) System.out.println(r);

        // Ver primera sin eliminar
        System.out.println("\nPrimera reparación:");
        System.out.println(cola.peek());

        // Atender dos reparaciones (poll elimina)
        Reparacion r1 = cola.poll();
        Reparacion r2 = cola.poll();

        // Guardarlas en la pila
        pila.push(r1);
        pila.push(r2);

        // Última atendida (peek no elimina)
        System.out.println("\nÚltima atendida:");
        System.out.println(pila.peek());

        // Extraer del historial
        System.out.println("\nExtrayendo del historial:");
        System.out.println(pila.pop());

        // Mostrar estado final
        System.out.println("\nPendientes: " + cola.size());
        System.out.println("¿Cola vacía? " + cola.isEmpty());
    }
}

