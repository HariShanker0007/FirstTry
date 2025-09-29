package practiceDDT;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Enter {
public static void main(String[] args) throws Throwable {
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//	driver.get("https://demowebshop.tricentis.com/");
//	WebElement se = driver.findElement(By.id("small-searchterms"));
//	TakesScreenshot ts = (TakesScreenshot)driver;
//	File tem = se.getScreenshotAs(OutputType.FILE);
//	File per= new File("C://Users//Lenovo-QSP//eclipse-AdvanceSelenium//Test//ScreenShots/searchthf1.jpeg");
//	FileHandler.copy(tem, per);
	driver.get("https://amazon.in/");
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("iphone",Keys.ENTER);
	Thread.sleep(2000);
	List<WebElement> btn = driver.findElements(By.xpath("//button[.='Add to cart']"));
	System.out.println(btn.size());
	for (WebElement b : btn) {
		b.click();
		
	}
	}
}
