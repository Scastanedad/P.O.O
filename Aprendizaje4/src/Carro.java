public class Carro extends Vehiculo{
    private int numeroPuertas;

    public Carro(String marca, int velocidadMaxima, int numeroPuertas){
        super(marca,velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
    }
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Numero puertas: " + this.numeroPuertas);
    }
}
