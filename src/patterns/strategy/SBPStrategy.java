package patterns.strategy;

public class SBPStrategy implements PayStrategy{
    @Override
    public void pay(double amount) {
        System.out.println("Перевод по СБП на сумму: "+amount+" руб.");
    }
}
