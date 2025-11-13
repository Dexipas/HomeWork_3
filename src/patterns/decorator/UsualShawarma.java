package patterns.decorator;

public class UsualShawarma implements Shawarma {

    @Override
    public String getDescription() {
        return "Обычная шаурма";
    }

    @Override
    public double getCost() {
        return 200.0;
    }
}
