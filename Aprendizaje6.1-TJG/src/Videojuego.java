public class Videojuego extends Producto{
    private String genero;
    private String plataforma;

    public Videojuego(String nombre, double precio, String genero, String plataforma ){
        super(nombre, precio);
        this.genero = genero;
        this.plataforma = plataforma;
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println(" Genero: "+ genero+ " | Plataforma: "+ plataforma);
    }
}
