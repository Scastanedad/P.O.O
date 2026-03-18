public class Estudiante {
    private String nombre;
    private int edad;

    public Estudiante(String nombre, int edad){
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre(){ return this.nombre;}
    public int getEdad(){ return this.edad;}

    public void setNombre( String nombre){
        if ( nombre != null && !nombre.isEmpty() ){
            this.nombre = nombre;
        } else{
            System.out.println("Nombre Invalido");
        }
    }

    public void setEdad( int edad){
        if ( edad > 0){
            this.edad = edad;
        }
    }

    public void mostrarInfo(){
        System.out.println("Nombre: "+ nombre+ " | Edad: "+ edad + " años");
    }
}
