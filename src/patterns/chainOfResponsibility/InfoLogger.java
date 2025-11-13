package patterns.chainOfResponsibility;

public class InfoLogger extends Logger{

    @Override
    public void messageHandler(String message, String logLevel) {

        LogLevel level = LogLevel.valueOf(logLevel);

        if(LogLevel.INFO == level){
            System.out.println(level+": " + message);
        }
        else next.messageHandler(message,logLevel);
    }
}
