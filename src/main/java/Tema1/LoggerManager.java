package Tema1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.logging.*;

public class LoggerManager {
    private static Logger logger;

    static {
        try {
            logger = Logger.getLogger(LoggerManager.class.getName());
            logger.setUseParentHandlers(false);

            Files.createDirectories(Paths.get("logs"));

            FileHandler fileHandler = new FileHandler("logs/app.log", true);
            fileHandler.setFormatter(new SimpleFormatter());

            logger.addHandler(fileHandler);

            logger.setLevel(Level.INFO);
            fileHandler.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void log(String message) {
        logger.info(message);
        for (Handler handler : logger.getHandlers()) {
            handler.flush();
        }
    }
}
