package utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader 
{
	Properties properties;
	
	private static final String CONFIG_FILE_PATH=".\\src\\test\\resources\\config.properties";
	
	public ConfigReader()
	{
		properties = new Properties();
		
		try {
			FileInputStream fis = new FileInputStream(CONFIG_FILE_PATH);
			try {
				properties.load(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) 
		{
			e.printStackTrace();
		    throw new RuntimeException("Failed to load the config.properties file");
		}
	}
	
	
	public String getProperty(String key)
	{
		return properties.getProperty(key);
	}
	
	public int getIntProperty(String key)
	{
		return Integer.parseInt(properties.getProperty(key));
	}
	
	

}
