package util;

import domain.Entity;
import repository.IRepository;

import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import java.util.Properties;

public class Settings {
    private static final String SETTINGS_FILE = "settings.properties";
    private static Settings instance;
    private final Properties settings = new Properties();

    private Settings() {
        try(var input = new FileReader(SETTINGS_FILE)) {
            settings.load(input);
        } catch(IOException e) {
            throw new IllegalStateException("Nu se poate citi settings.properties", e);
        }
    }

    public static Settings getInstance() {
        if(Settings.instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    public String getRepositoryType() {
        return getRequired("repository_type").toLowerCase();
    }

    public String getMasiniFile() {
        return getRequired("masini_file");
    }

    public String getInchirieriFile() {
        return getRequired("inchirieri_file");
    }

    private String getRequired(String key) {
        String value = settings.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Lipseste setarea: " + key);
        }
        return value.trim();
    }
}
