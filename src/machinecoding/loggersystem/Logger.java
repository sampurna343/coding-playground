package machinecoding.loggersystem;

public abstract class Logger {
    Logger nextLogger;
    int level;

    public Logger(Logger nextLogger, int level) {
        this.level = level;
        this.nextLogger = nextLogger;
    }

    public void log(int level, String message) {
        if (level <= this.level) {
            print(message);
            if (nextLogger != null) {
                nextLogger.log(level, message);
            }
        }
    }

    public abstract void print(String message);
}
