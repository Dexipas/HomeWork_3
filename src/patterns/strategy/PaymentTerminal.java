package patterns.strategy;

public class PaymentTerminal {
    private PayStrategy payStrategy;
    private double account;

    public PaymentTerminal(PayStrategy payStrategy){
        this.payStrategy = payStrategy;
    }

    public void pay(double amount){
        payStrategy.pay(amount);
        account+=amount;
    }

    public void setPayStrategy(PayStrategy payStrategy) {
        this.payStrategy = payStrategy;
    }

    public double getAccount() {
        return account;
    }
}
