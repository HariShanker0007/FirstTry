import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

	public class Readdata {
	    public static void main(String[] args) throws Exception {
//	        // Create JSON parser object
//	        JSONParser parser = new JSONParser();
//	        
//	        // Parse the JSON file and store it in an Object
//	        Object obj = parser.parse(new FileReader("./ConfigureAppData/commondata.json"));
//	        
//	        // Convert Object to JSONObject (Downcasting)
//	        JSONObject jobj = (JSONObject) obj;
//	        
//	        // Read the value associated with the key "browser"
//	        String data = (String) jobj.get("browser");
//	        
//	        // Print the retrieved data
//	        System.out.println(data);
	    	
	    	
	    	
	    	FileInputStream fis = new FileInputStream("C:\\Users\\Lenovo-QSP\\OneDrive\\Desktop\\instaData.xlsx");
			Workbook wb = WorkbookFactory.create(fis);
			 Sheet sh = wb.getSheet("Sheet1");
			 Row rr = sh.getRow(1);
			Cell ce = rr.getCell(3);
			DataFormatter df = new DataFormatter();
			String ghg = df.formatCellValue(ce);
			System.out.println(ghg);
	    }
	}
	
	

