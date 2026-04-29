package net.salesianos.ejercicio2;

public class Asistente {
    private String dni;
    private String nombre;
    private String grupo;

    // Constructor
    public Asistente(String dni, String nombre, String grupo) {
        this.dni = dni;
        this.nombre = nombre;
        this.grupo = grupo;
    }

    // Getters y setters
    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public String getGrupo() { return grupo; }

    public void setDni(String dni) { this.dni = dni; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setGrupo(String grupo) { this.grupo = grupo; }

    // Mostrar datos
    @Override
    public String toString() {
        return dni + " - " + nombre + " - " + grupo;
    }

    // Un asistente es igual si tiene el mismo DNI
    @Override
    public int hashCode() {
        return dni.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Asistente)) return false;
        Asistente a = (Asistente) obj;
        return this.dni.equals(a.dni);
    }
}

