package funcionalidad;

public class Plane  extends Vehicle{
    private String code;
    public Plane ( double cargoCapacity, String code){
        super(cargoCapacity);
        this.code = code;
    }
}
