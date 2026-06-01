public class FoodCargo extends Cargo implements Trackable {

    FoodCargo(ShipmentStatus status, String id, double weight){
        super(status, id, weight);
    }

    @Override
    public double calculateCost(){
        return this.weight * 10;
    }

    @Override
    public void trackShipment(){

    }

    @Override
    public String toString(){
        return this.id + " | " + this.weight + " | " + this.status;
    }
}
