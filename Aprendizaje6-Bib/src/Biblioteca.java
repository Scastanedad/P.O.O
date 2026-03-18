import java.util.ArrayList;

public class Biblioteca {
    private String nombre;
    private ArrayList<Libro> libros;
    private ArrayList<Prestamo> prestamos;

    public Biblioteca(String nombre){
        this.nombre = nombre;
        this.libros = new ArrayList<>();
        this.prestamos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro){
        libros.add(libro);
    }

    public void prestarLibro( Usuario u, String tituloLibro, String fecha ){
        for ( Libro l : libros ){
            if (l.getTitulo().equals(tituloLibro)){
                if (l.getDisponible()){
                prestamos.add( new Prestamo( l, u, fecha));
                l.setDisponible(false);
                System.out.println("Prestamo realizado");
                } else {
                    System.out.println("El libro "+l.getTitulo()+"no esta disponible");
                }
                return;

            }
            //Encontramos el libro, sea que este disponible o no ya termino el proceso

        }
        System.out.println("El libro no existe/ no esta en la biblioteca");
    }

    public void mostrarPrestamos(){
        System.out.println("=== "+nombre+" ===");
        System.out.println("Prestamos: ");
        for( Prestamo p: prestamos){
            p.mostrarPrestamo();
        }
    }

    public void mostrarLibrosDisponibles(){
        System.out.println("Libros disponibles: ");
        for ( Libro l : libros){
            if(l.getDisponible()){
                System.out.println(l.getTitulo()+" - "+ l.getAutor());
            }
        }
    }


}
