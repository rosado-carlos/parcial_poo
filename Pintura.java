package MID_TERM;

import java.io.Serializable;

public class Pintura extends Piece implements RealCost {
    private String tecnique;
    private double area;
    public Pintura(int id, String name, String autor, int creation_year, String tecnica, double area, double maintenance_base_cost) {
        super(id, name, autor, creation_year,  maintenance_base_cost);
        this.tecnique = tecnica;
        this.area = area;
    }
    @Override
    public double calculateRealMaintenanceCost() {
        return maintenance_base_cost+area*1000.0;
    }

    @Override
    public String toString() {
        return "The Pintura called " + this.name + " identified by " + this.id + " has the next characteristics:" +
                "\nAutor: " + this.autor +
                "\nCreation Year: " + this.creation_year +
                "\nTecnique: " + this.tecnique +
                "\nArea: " + this.area +
                "\nMaintenance Cost: " + calculateRealMaintenanceCost();
    }


}
