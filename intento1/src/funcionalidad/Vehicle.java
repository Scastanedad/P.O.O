package funcionalidad;

import java.util.ArrayList;

public abstract class Vehicle {
    protected double cargoCapacity;
    protected ArrayList<Shipping> shippings;

    public  Vehicle(double cargoCapacity){
        this.cargoCapacity = cargoCapacity;
        this.shippings = new ArrayList<>();
    }

    protected Vehicle() {
    }
}
