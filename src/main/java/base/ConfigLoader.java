package base;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigLoader {

    private static Properties prop;

    public static Properties loadConfig() {
        try {
            prop = new Properties();
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"/src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            System.out.println("Config file not found");
        }
        return prop;
    }

	public static String getProperty(String key) {
		if (prop ==  null) {
			loadConfig();
		}
		return prop.getProperty(key);
	}
}
