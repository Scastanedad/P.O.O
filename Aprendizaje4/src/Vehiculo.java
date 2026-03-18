public class Vehiculo {
    private String marca;
    private int velocidadMaxima;

    public Vehiculo(String marca, int velocidadMaxima){
        this.marca = marca;
        this.velocidadMaxima = velocidadMaxima;
    }

    public void mostrarInfo(){
        System.out.println("Marca Vehiculo: " + this.marca);
        System.out.println("Velocidad Maxima: "+ this.velocidadMaxima);

    }
}
