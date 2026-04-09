package funcionalidad;

public class Ship extends Vehicle {
    private String name;

    public Ship( double cargoCapacity, String name){
        super(cargoCapacity);
        this.name = name;
    }

}
