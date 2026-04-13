package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigFile {
    public Properties fetchProperty() {
        try {
            String filePath = System.getProperty("user.dir") + "/src/test/resources/config.properties";
            FileInputStream fileInputStream = new FileInputStream(filePath);

            Properties properties = new Properties();
            properties.load(fileInputStream);
            return properties;
        } catch (FileNotFoundException e) {
            System.out.println("No such file found");
        } catch (IOException e) {
            System.out.println("Error loading properties");
        }
        return null;
    }
}

