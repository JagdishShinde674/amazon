package utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LocatorReader {
	
	 private static Properties properties = new Properties();

	    static {
	        try {
	        	
	            String filePath = System.getProperty("user.dir") + "/locators.properties";
	            FileInputStream fis = new FileInputStream(filePath);
	            properties.load(fis);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    // Method to get property by key
	    public static String getLocator(String key) {
	        return properties.getProperty(key);
	    }

}
