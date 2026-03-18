public class Usuario {
    private String nombre;
    private int id;

    public Usuario( String nombre, int id){
        this.nombre = nombre;
        this.id = id;
    }

    public String getNombre(){ return this.nombre;}
    public int getId(){ return this.id;}
    public void setNombre( String nombre){ if ( nombre != null && !nombre.isEmpty() ){ this.nombre = nombre;}}
    public void setId( int id){ if(id >0){ this.id = id;}}

    public void mostrarInfo(){
        System.out.println("Usuario: "+ nombre);
        System.out.println("ID: "+ id);
    }
}
