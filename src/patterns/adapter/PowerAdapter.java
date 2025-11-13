package patterns.adapter;

public class PowerAdapter implements Charger{

    private PowerSocket powerSocket;

    public PowerAdapter(PowerSocket powerSocket){
        this.powerSocket = powerSocket;
    }

    @Override
    public int charge() {
        return powerSocket.out()/44;
    }
}
