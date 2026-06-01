public abstract class Cargo {
    protected ShipmentStatus status;
    protected String id;
    protected double weight;

    Cargo(ShipmentStatus status, String id, double weight){
        this.status = status;
        this.id = id;
        this.weight = weight;
    }

    public abstract double calculateCost();
}
