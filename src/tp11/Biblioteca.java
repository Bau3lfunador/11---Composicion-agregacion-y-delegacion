package tp11;

import java.util.ArrayList;

public class Biblioteca {
    private String nombre;
    private String direccion;

    private ArrayList<Libro> librosDisponibles;
    private ArrayList<Libro> librosPrestados;
    private ArrayList<Socio> socios;

    public Biblioteca(String nombre, String direccion) {
        this.nombre = nombre;
        this.direccion = direccion;

        librosDisponibles = new ArrayList<>();
        librosPrestados = new ArrayList<>();
        socios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void agregarLibro(Libro libro) {
        librosDisponibles.add(libro);
    }

    public void borrarLibro(Libro libro) {
        librosDisponibles.remove(libro);
    }

    public void agregarSocio(Socio socio) {
        socios.add(socio);
    }

    public void borrarSocio(Socio socio) {
        socios.remove(socio);
    }

    public void prestarLibro(Libro libro, Socio socio) {
        if (librosDisponibles.contains(libro)) {
            librosDisponibles.remove(libro);
            librosPrestados.add(libro);
            socio.retirarLibro(libro);
        }
    }

    public void recibirLibro(Libro libro, Socio socio) {
        if (librosPrestados.contains(libro)) {
            librosPrestados.remove(libro);
            librosDisponibles.add(libro);
            socio.devolverLibro(libro);
        }
    }

    public void listarLibrosDisponibles() {
        System.out.println("Libros disponibles:");
        for (Libro l : librosDisponibles) {
            System.out.println(l);
        }
    }

    public void listarLibrosPrestados() {
        System.out.println("Libros prestados:");
        for (Libro l : librosPrestados) {
            System.out.println(l);
        }
    }
}