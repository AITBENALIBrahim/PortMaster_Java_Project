import java.util.ArrayList;

public class Warehouse<T> {
    ArrayList<T> shipments = new ArrayList<>();

    public void addShipment(T cargo){
        shipments.add(cargo);
    }

    public void allShipments(){
        if(!shipments.isEmpty()){
            for(T cargo : shipments){
                System.out.println("             All shipments:           ");
                System.out.println(" id | weight | status | insurance fees");
                System.out.println(cargo);
            }
        }
        else {
            System.out.println("Warehouse is empty!");
        }
    }
}
