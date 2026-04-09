package funcionalidad;

import java.util.ArrayList;

public class LogisticCenter {
    private  String name;
    private String city;
    private String country;
    private float latitude;
    private float longitude;
    private ArrayList<Shipping> shippings;

    public LogisticCenter( String name, String city, String country, float latitude, float longitude){
        this.name = name;
        this.city = city;
        this.country = country;
        this.latitude = latitude;
        this.longitude = longitude;
        this.shippings = new ArrayList<>();
    }
}
