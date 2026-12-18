package homework_javaPatterns.singleton.configurationManager;

import java.util.Properties;

public class ConfigurationManager {
    private static final ConfigurationManager INSTANCE = new ConfigurationManager();
    private final Properties properties = new Properties();

    private ConfigurationManager() {
        properties.setProperty("db.URL", "Path");
        properties.setProperty("user.name", "name");
        properties.setProperty("user.password", "password");
        properties.setProperty("file.path", "C:/programm files");
        properties.setProperty("log.level", "INFO");
        properties.setProperty("log.file", "app.log");
    }

    public static ConfigurationManager getInstance() {
        return INSTANCE;
    }

    public String getProperties(String key) {
        return properties.getProperty(key);
    }

    public void setProperties(String key, String value) {
        properties.setProperty(key, value);
    }
}