public class Curso {
    private String titulo;
    private int duracionHoras;

    public Curso(String titulo, int duracionHoras){
        this.titulo = titulo;
        this.duracionHoras = duracionHoras;
    }

    public String getTitulo(){return this.titulo;}
    public int getDuracionHoras(){return this.duracionHoras;}

    public void setTitulo(String titulo){
        if( titulo != null && !titulo.isEmpty()){
            this.titulo = titulo;
        }else {
            System.out.println("Titulo invalido");
        }
    }

    public void setDuracionHoras( int duracionHoras){
        if (duracionHoras >0){
            this.duracionHoras = duracionHoras;
        } else{
            System.out.println("Duracioln invalida");
        }
    }
}
