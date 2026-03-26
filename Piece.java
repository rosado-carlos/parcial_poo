package MID_TERM;

public abstract class Piece {
    protected double maintenance_base_cost;
    protected int id;
    protected String name;
    protected String autor;
    protected int creation_year;

    public Piece(int id, String name, String autor, int creation_year, double maintenance_base_cost) {
        this.id = id;
        this.name = name;
        this.autor = autor;
        this.creation_year = creation_year;
        this.maintenance_base_cost = maintenance_base_cost;
    }

    public int getId() {
        return id;
    }

    public double isValidCost(double maintenance_base_cost) throws InvalidCost {
        if (maintenance_base_cost > 0.0) {
            System.out.println("Yes. Maintenance Cost: " + maintenance_base_cost);
        } else
            throw new InvalidCost("Invalid maintenance cost. Maintenance Cost: " + maintenance_base_cost);
        return maintenance_base_cost;
    }
}
