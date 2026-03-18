public class Main {
    public static void main ( String[] args){
        Biblioteca bib = new Biblioteca("Biblioteca Central");

    // Agregar libros
        bib.agregarLibro(new Libro("Cien años de soledad", "García Márquez"));
        bib.agregarLibro(new Libro("El principito", "Saint-Exupéry"));
        bib.agregarLibro(new Libro("1984", "Orwell"));

    // Crear usuarios
        Usuario u1 = new Usuario("Samuel", 1);
        Usuario u2 = new Usuario("Luciana", 2);

    // Prestar libros
        bib.prestarLibro(u1, "1984", "15/03/2026");
        bib.prestarLibro(u2, "El principito", "15/03/2026");

    // Mostrar disponibles
        bib.mostrarLibrosDisponibles();

    // Mostrar préstamos
        bib.mostrarPrestamos();
    }
}
