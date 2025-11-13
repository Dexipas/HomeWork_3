package patterns.adapter;

public class PhoneCharger implements Charger{
    private int volt = 5;

    @Override
    public int charge() {
        return volt;
    }
}
