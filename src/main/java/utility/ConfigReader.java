package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	

	
	 private static Properties properties = new Properties();

	    static {
	        try {
	        	
	            String filePath = System.getProperty("user.dir") + "/config.properties";
	            FileInputStream fis = new FileInputStream(filePath);
	            properties.load(fis);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // Method to get property by key
	    public static String getConfig(String key) {
	        return properties.getProperty(key);
	    }



}
