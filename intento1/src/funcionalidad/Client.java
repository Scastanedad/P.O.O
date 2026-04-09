package funcionalidad;

import java.util.ArrayList;

public class Client {
    private  String name;
    private int id;
    private String address;
    private String email;
    private ArrayList<Shipping> shippings;

    public Client( int id, String name, String address, String email ){
        this.id = id;
        this.name = name;
        this.address = address;
        this.email = email;
        this.shippings = new ArrayList<>();
    }

    public int getId(){return this.id;}

    public void makeShipping(){
        shippings.add(new Shipping());
    }
}
