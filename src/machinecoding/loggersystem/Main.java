package machinecoding.loggersystem;

public class Main {
    public static void main(String[] args) {
        Logger infoLogger = new InfoLogger(null);
        Logger debugLogger = new DebugLogger(infoLogger);
        Logger errorLogger = new ErrorLogger(debugLogger);

        Logger logger = errorLogger;

        //logger.log(DebugLogger.DEBUG,"OK");
        //logger.log(ErrorLogger.ERROR,"OK");
        logger.log(InfoLogger.INFO,"OK");
    }
}
