package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
	
	private static Properties prop;
	
	static
	{
		prop = new Properties();
		FileInputStream fis;
		try {
			fis = new FileInputStream("src/test/resources/global.properties");
			prop.load(fis);
		} 
		catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static String getProperty(String key) {
        return prop.getProperty(key);
	}

}
