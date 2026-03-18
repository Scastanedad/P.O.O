public class Prestamo {
    private Libro libro;
    private Usuario usuario;
    private String fecha;

    public Prestamo(Libro libro, Usuario usuario, String fecha){
        this.libro = libro;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    public void mostrarPrestamo(){
        System.out.println("Usuario:" + usuario.getNombre() + " | Libro: "+libro.getTitulo() + " | Fecha: "+fecha);
    }
}
