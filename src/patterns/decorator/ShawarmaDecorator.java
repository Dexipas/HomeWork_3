package patterns.decorator;

public class ShawarmaDecorator implements Shawarma{

    Shawarma shawarma;
    private String description;
    private double cost;

    public ShawarmaDecorator(Shawarma shawarma, String description, double cost){
        this.shawarma = shawarma;
        this.description = description;
        this.cost = cost;
    }

    @Override
    public String getDescription() {
        return shawarma.getDescription() + " " + description;
    }

    @Override
    public double getCost() {
        return shawarma.getCost() + cost;
    }
}
