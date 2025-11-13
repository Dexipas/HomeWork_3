package patterns.strategy;

public class CashStrategy implements PayStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Перевод наличными на сумму: "+amount+" руб.");
    }
}
