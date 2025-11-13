package patterns.decorator;

public class LebaneseShawarma implements Shawarma{

    @Override
    public String getDescription() {
        return "Шаурма по ливански";
    }

    @Override
    public double getCost() {
        return 250.0;
    }
}
