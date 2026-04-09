package funcionalidad;

import java.util.ArrayList;

public class CargoLink {
    private ArrayList<Client> clients;
    private ArrayList<LogisticCenter> centers;
    private ArrayList<Vehicle> vehicles;

    public CargoLink(){
        this.clients = new ArrayList<>();
        this.centers = new ArrayList<>();
        this.vehicles = new ArrayList<>();
    }

    public void addClient(Client client){
        this.clients.add(client);
    }

    public void addLogisticsCenter(String name, String city, String country, float latitude, float longitude){
        this.centers.add(new LogisticCenter(name, city, country, latitude, longitude));

    }
    public void addVehicle(Vehicle vehicle){
        this.vehicles.add(vehicle);
    }

     public Client getClient(int id){
        for( Client c : clients){
            if (c.getId() == id ){
                return c;
            }
        }

         return null;
     }

}
