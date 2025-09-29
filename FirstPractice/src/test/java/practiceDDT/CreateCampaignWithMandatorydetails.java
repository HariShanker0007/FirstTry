package practiceDDT;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CreateCampaignWithMandatorydetails {
public static void main(String[] args) throws Throwable {
FileInputStream fis = new FileInputStream("./src\\test\\resources\\CommonData.properties");
	Properties prop = new Properties();
	prop.load(fis);	
	String BROWSER = prop.getProperty("browser");
	String URL = prop.getProperty("url");
	String UN = prop.getProperty("un");
	String PW = prop.getProperty("pw");
	
	Random ran= new Random();
	int ranInt = ran.nextInt(2000);
	
	FileInputStream fis1 = new FileInputStream("./src\\test\\resources\\Book1.xlsx");
	Workbook wb = WorkbookFactory.create(fis1);
	Sheet sh = wb.getSheet("Sheet1");
	String row1 = sh.getRow(1).getCell(0).getStringCellValue();
	String row2 = sh.getRow(1).getCell(1).getStringCellValue();
	
	WebDriver driver= null;
	
	if(BROWSER.equals("chrome")) {
		driver = new ChromeDriver();
	}
	else if(BROWSER.equals("edge")) {
		driver = new EdgeDriver();
	}
	else {
		driver = new FirefoxDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	driver.get(URL);
	
	driver.findElement(By.id("username")).sendKeys(UN);
	driver.findElement(By.id("inputPassword")).sendKeys(PW);
	driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	
	driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	
	driver.findElement(By.name("campaignName")).sendKeys(row1+ ranInt);
	 WebElement targetSize = driver.findElement(By.name("targetSize"));
	 targetSize.clear();
	 targetSize.sendKeys(row2);
	 
	driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	System.out.println("Created Successfully");
	System.out.println("Pushed Successfully");
	System.out.println("Pushed to Master");
	
	
}
}
