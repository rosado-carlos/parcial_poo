package MID_TERM;

import POO_WORKSHOP.ENUMERATIONS.StatusVehicle;

public class Interactiva extends Piece implements RealCost{
    private int complexity_level;
    public Interactiva(int id, String name, String autor, int creation_year, double maintenance_base_cost, int complex_level) {
        super(id, name, autor, creation_year, maintenance_base_cost);
        this.complexity_level = complex_level;
    }

    @Override
    public double calculateRealMaintenanceCost() {
        return maintenance_base_cost+complexity_level*1000.0;
    }

    @Override
    public String toString() {
        return "The Interactive Piece called " + this.name + " identified by " + this.id + " has the next characteristics:" +
                "\nAutor: " + this.autor +
                "\nCreation Year: " + this.creation_year +
                "\nComplexity_level: " + this.complexity_level +
                "\nMaintenance Cost: " + calculateRealMaintenanceCost();
    }
}
