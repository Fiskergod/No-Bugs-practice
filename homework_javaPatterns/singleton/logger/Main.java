package homework_javaPatterns.singleton.logger;

public class Main {
    static void main(String[] args) {
        Logger logger = Logger.getInstance();

        logger.info("Приложение обновлено.");
        logger.warning("Необходимо обновить приложение.");
        logger.error("Ошибка приложения.");
    }
}