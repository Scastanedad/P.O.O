import java.util.ArrayList;

public class Salon {
    //Para declarar un arraylist debemos poner dentro de <> el tipo de dato que contendra, y despues el nombre.
    private String nombre;
    private ArrayList<Estudiante> estudiantes;

    public Salon(String nombre){
        //Inicializamos la lista de estudiantes vacia
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante e){
        estudiantes.add(e);
    }

    public void mostrarEstudiantes(){
        //Un ciclo que nos permite recorrer uno a uno los objetos de una lista dinamica
        for (Estudiante e : estudiantes){
            e.mostrarInfo();
        }
    }

    public void totalEstudiantes(){
        System.out.println("El salon "+nombre+" tiene "+ estudiantes.size()+ " estudiantes");
    }
}
