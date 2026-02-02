package com.datadrivenframeworkl;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {
	
	public static String readDataFromProperty(String filepath,String key) throws IOException
	{
		FileInputStream file = new FileInputStream(filepath);
		Properties p = new Properties();
		p.load(file);
		return p.getProperty(key);
	}

}
