package com.qa.api.manager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

import org.testng.annotations.Test;

public class ConfigManager {
	private static Properties properties = new Properties();

	static {
		InputStream input = ConfigManager.class.getClassLoader().
				getResourceAsStream("config/config.properties");
		System.out.println("Config loaded: " + (input != null)); 
		if (input != null) {
			try {
				properties.load(input);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}

	}
	public static String get(String key) {
		return properties.getProperty(key);
	}
	
	public static void set(String key,String value) {
		properties.setProperty(key, value);
	}
	//@Test
	public void print() {
		System.out.println("token is "+ConfigManager.get("gorest_bearertoken"));
	}
	

}
