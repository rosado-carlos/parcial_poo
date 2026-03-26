package MID_TERM;

public class Sculture extends Piece implements RealCost{
    private String material;
    private double weight;
    public Sculture(int id, String name, String autor, int creation_year, double maintenance_base_cost, String material, double weight) {
        super(id, name, autor, creation_year, maintenance_base_cost);
        this.material = material;
        this.weight = weight;
    }
    @Override
    public double calculateRealMaintenanceCost() {
        return maintenance_base_cost+weight*100.0;
    }

    public void isValidWwight(){
        if (maintenance_base_cost > 0.0){
            System.out.println("Yes. Weight: " + this.weight);
        } else
            throw new IllegalArgumentException("Invalid weight. Weight: " + this.weight);
    }

    @Override
    public String toString() {
        return "The Sculture called " + this.name + " identified by " + this.id + " has the next characteristics:" +
                "\nAutor: " + this.autor +
                "\nCreation Year: " + this.creation_year +
                "\nMaterial: " + this.material +
                "\nWeight: " + this.weight +
                "\nMaintenance Cost: " + calculateRealMaintenanceCost();
    }
}