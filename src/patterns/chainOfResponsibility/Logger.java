package patterns.chainOfResponsibility;

public abstract class Logger {
    protected Logger next;
    public void setNext(Logger next){
        this.next = next;
    }

    public void messageHandler(String message, String logLevel){

    }
}
