package machinecoding.loggersystem;

public class Main {
    public static void main(String[] args) {
        Logger errorLogger = new ErrorLogger(null);
        Logger debugLogger = new DebugLogger(errorLogger);
        Logger infoLogger = new InfoLogger(debugLogger);

        Logger logger = infoLogger;

        logger.log(InfoLogger.INFO,"OK");
        logger.log(DebugLogger.DEBUG,"OK");
        logger.log(ErrorLogger.ERROR,"OK");
    }
}
