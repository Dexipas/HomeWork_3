package patterns.strategy;

public class MIRStrategy implements PayStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Перевод через карту МИР на сумму: "+amount+" руб.");
    }
}
