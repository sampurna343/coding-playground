package machinecoding.loggersystem;

public class ErrorLogger extends Logger {
    public static final int ERROR = 3;

    public ErrorLogger(Logger nextLogger) {
        super(nextLogger, ERROR);
    }

    @Override
    public void print(String message) {
        System.out.println("error : " + message);
    }
}
