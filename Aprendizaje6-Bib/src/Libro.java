public class Libro {
    private String titulo;
    private String autor;
    private boolean disponible;

    public Libro(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }

    public String getTitulo(){ return this.titulo;}
    public String getAutor(){return this.autor;}
    public boolean getDisponible(){ return this.disponible;}

    public void setTitulo( String titulo){if ( titulo != null && !titulo.isEmpty()){this.titulo = titulo;}}
    public void setAutor( String autor){ if ( autor != null && !autor.isEmpty()){ this.autor = autor;}}
    public void setDisponible( boolean disponible){ this.disponible = disponible;}
}
