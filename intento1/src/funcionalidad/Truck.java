package funcionalidad;

public class Truck extends Vehicle{
    private String licensePlate;
    public Truck(double cargoCapacity, String licensePlate){
        super(cargoCapacity);
        this.licensePlate = licensePlate;
    }
}
