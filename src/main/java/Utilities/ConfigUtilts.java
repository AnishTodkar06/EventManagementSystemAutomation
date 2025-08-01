package Utilities;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigUtilts {

    private static Properties prop = new Properties();

    public static String getProperty(String key) {
        try {
            FileInputStream file = new FileInputStream("src/test/resources/TestData.properties");
            prop.load(file);
        } catch (IOException e) {
            System.out.println("Unable to load test data: " + e.getMessage());
        }
        return prop.getProperty(key);
    }
}
