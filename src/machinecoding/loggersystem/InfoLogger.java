package machinecoding.loggersystem;

public class InfoLogger extends Logger {
    public static final int INFO = 1;

    public InfoLogger(Logger nextLogger) {
        super(nextLogger, INFO);
    }

    @Override
    public void print(String message) {
        System.out.println("info : " + message);
    }
}
