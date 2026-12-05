package machinecoding.loggersystem;

public class DebugLogger extends Logger {
    public static final int DEBUG = 2;

    public DebugLogger(Logger nextLogger) {
        super(nextLogger, DEBUG);
    }

    @Override
    public void print(String message) {
        System.out.println("debug : " + message);
    }
}
