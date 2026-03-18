public class Cliente {
    private String nombre;
    private String email;
    public Cliente(String nombre, String email){
        this.nombre = nombre;
        this.email = email;
    }

    public String getNombre(){ return this.nombre;}
    public String getEmail(){ return this.email;}
    public void setNombre( String nombre){ if (nombre != null && !nombre.isEmpty()){    this.nombre= nombre;}}
    public void setEmail( String email){ if( email != null && !email.isEmpty()){ this.email = email;}}
    public void mostrarInfo(){
        System.out.println("Nombre: "+nombre+" | Email: "+email);
    }

}
