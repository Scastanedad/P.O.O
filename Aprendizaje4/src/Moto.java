public class Moto extends Vehiculo{
    private boolean tieneSideCar;

    public Moto(String marca, int velocidadMaxima, boolean tieneSideCar){
        super(marca,velocidadMaxima);
        this.tieneSideCar = tieneSideCar;
    }

    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Tiene side car: "+ this.tieneSideCar);
    }
}
