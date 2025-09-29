package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class Sample1 {
public static void main(String[] args) throws Throwable {
	//Step 1: Get the java representation object of Physical File
	FileInputStream fis = new FileInputStream("./src\\test\\resources\\CommonData.txt");
	
	//step 2: Create object of properties file
	Properties prop = new Properties();
	
	//step 3: Load properties
	prop.load(fis);
	
	//Step 4 Get the properties
	String BROWSER = prop.getProperty("browser");
	String URL = prop.getProperty("url");
	String UN = prop.getProperty("un");
	String PW = prop.getProperty("pw");
	System.out.println(BROWSER);
	System.out.println(URL);
	System.out.println(UN);
	System.out.println(PW);
}
}
