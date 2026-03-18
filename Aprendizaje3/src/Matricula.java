public class Matricula {
    private Estudiante estudiante;
    private Curso curso;
    private String fecha;

    public  Matricula( Estudiante estudiante, Curso curso, String fecha){
        this.estudiante = estudiante;
        this.curso = curso;
        this.fecha = fecha;
    }

    public void mostrarMatricula(){
        System.out.println("=== Matricula ===");
        System.out.println("Estudiante: "+ estudiante.getNombre()+ "( "+estudiante.getEdad()+" años)");
        System.out.println("Curso: "+curso.getTitulo()+ " | "+curso.getDuracionHoras()+ " horas");
        System.out.println("Fecha: "+ fecha);
    }
}
