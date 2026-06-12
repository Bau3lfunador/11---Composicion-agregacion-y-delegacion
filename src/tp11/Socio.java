package tp11;

import java.util.ArrayList;

public class Socio {
    private String nombre;
    private int numeroSocio;
    private ArrayList<Libro> librosPrestados;

    public Socio(String nombre, int numeroSocio) {
        this.nombre = nombre;
        this.numeroSocio = numeroSocio;
        librosPrestados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumeroSocio() {
        return numeroSocio;
    }

    public void retirarLibro(Libro libro) {
        librosPrestados.add(libro);
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }

    public void listarLibros() {
        System.out.println("Libros de " + nombre + ":");
        for (Libro l : librosPrestados) {
            System.out.println(l);
        }
    }
}