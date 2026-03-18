public class Main {
    public static void main (String[] args){
        Estudiante e1 = new Estudiante("Samuel", 20);
        Curso c1 = new Curso("POO", 40);
        Matricula m1 = new Matricula(e1,c1, "09/12/25");
        m1.mostrarMatricula();
    }
}
