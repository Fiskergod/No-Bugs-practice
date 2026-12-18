package homework_javaPatterns.singleton.logger;

import java.time.LocalDateTime;

public class Logger {
    private static final Logger INSTANCE = new Logger();

    private Logger() {}

    public static Logger getInstance() {
        return INSTANCE;
    }

    public void info(String message) {
        log("INFO", message);
    }

    public void warning(String message) {
        log("WARNING", message);
    }

    public void error(String message) {
        log("ERROR", message);
    }

    private void log(String level, String message) {
        System.out.println(LocalDateTime.now() + " [" + level + "] " + message);
    }
}