package homework_javaPatterns.singleton.configurationManager;

public class Main {
    static void main(String[] args) {
        ConfigurationManager manager = ConfigurationManager.getInstance();

        System.out.println(manager.getProperties("file.path"));
        System.out.println(manager.getProperties("log.level"));
        manager.setProperties("log.level", "DEBUG");
        System.out.println(manager.getProperties("log.level"));
    }
}