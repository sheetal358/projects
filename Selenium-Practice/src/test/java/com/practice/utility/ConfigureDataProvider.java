package com.practice.utility;

import java.io.*;
import java.util.Properties;

public class ConfigureDataProvider {
	static Properties properties;
	
	public ConfigureDataProvider() {  //CONSTRUCTOR
		File src = new File("./Configuration/config.properties");
		
		try {
			FileInputStream fi = new FileInputStream(src);
			properties = new Properties();
			properties.load(fi);
		}
		catch(Exception e) {
			System.out.println("not able to load configure file : "+e.getMessage());		
		}
	}
	
	public static String getBrowser() {
		try {
			try {
				return properties.getProperty("browser");
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	
	public String getUrl() {
		return properties.getProperty("testUrl");
	}
}
