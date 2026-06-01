public class ElectronicsCargo extends Cargo implements Trackable {

    private final double insuranceFees;

    ElectronicsCargo(ShipmentStatus status, String id, double weight, double insuranceFees){
        super(status, id, weight);
        this.insuranceFees = insuranceFees;
    }

    @Override
    public double calculateCost(){
        return this.weight * 15 + this.insuranceFees;
    }

    @Override
    public void trackShipment(){

    }

    @Override
    public String toString(){
        return this.id + " | " + this.weight + " | " + this.status + " | " + this.insuranceFees;
    }
}
