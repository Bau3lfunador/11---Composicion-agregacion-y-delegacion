package tp11;

public class Main {
    public static void main(String[] args) {

        Biblioteca biblioteca =
                new Biblioteca("Biblioteca Central", "Av. Siempre Viva 123");

        Libro l1 = new Libro("El Principito");
        Libro l2 = new Libro("Don Quijote");

        Socio s1 = new Socio("Juan", 1);

        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarSocio(s1);

        biblioteca.prestarLibro(l1, s1);

        biblioteca.listarLibrosDisponibles();
        biblioteca.listarLibrosPrestados();

        s1.listarLibros();
    }
}