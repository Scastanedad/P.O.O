public class Main {
    public static void main (String[] args){
        Salon s1 = new Salon("10°A");
        s1.agregarEstudiante(new Estudiante("Samuel", 18));
        s1.agregarEstudiante(new Estudiante("Luciana", 12));
        s1.agregarEstudiante(new Estudiante("Isabella", 18));

        s1.mostrarEstudiantes();
        s1.totalEstudiantes();


    }
}
