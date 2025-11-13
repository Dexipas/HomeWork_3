package patterns.chainOfResponsibility;

public class ErrorLogger extends Logger{

    @Override
    public void messageHandler(String message, String logLevel) {

        LogLevel level = LogLevel.valueOf(logLevel);

        if(LogLevel.ERROR == level){
            System.out.println(level+": " + message);
        }
        else System.out.println("Вид сообщения не найден.");
    }
}
