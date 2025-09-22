package com.comcast.crm.BaseClass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import com.comcast.crm.ObjectRepositoryUtility.Homepage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.WebdriverUtility.WebDriverUtility;
import com.comcast.crm.genericUtility.ExcelUtility;
import com.comcast.crm.genericUtility.FileUtility;

public class BasesClass {

	public WebDriver driver = null;
	public static WebDriver sdriver = null;
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public WebDriverUtility wlib = new WebDriverUtility();

	@BeforeSuite(groups = { "smoke", "regression" })
	public void ConfigBS() {
		System.out.println("DataBase Connection is Set");
	}

	//@Parameters("Browser")
	@BeforeClass(groups = { "smoke", "regression" })
	public void ConfigBC() throws Throwable {
		
		String BROWSER = flib.getDataFromPropertiesFile("browser");
		if (BROWSER.equals("chrome")) {
			ChromeOptions opt = new ChromeOptions();
			opt.addArguments("--disable-notifications");
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new EdgeDriver();
		}
		sdriver=driver;
		driver.manage().window().maximize();
		wlib.waitForpageToload(driver);
	}

	@BeforeMethod(groups = { "smoke", "regression" })
	public void ConfigBM() throws Throwable {
		String URL = flib.getDataFromPropertiesFile("url");
		String UN = flib.getDataFromPropertiesFile("un");
		String PW = flib.getDataFromPropertiesFile("pw");

		wlib.waitForpageToload(driver);
		driver.get(URL);
		LoginPage lp = new LoginPage(driver);
		lp.LoginToApp(UN, PW);

	}

	@AfterMethod(groups = { "smoke", "regression" })
	public void ConfigAM() throws Throwable {
		Homepage hp = new Homepage(driver);
		hp.logOut(driver);
	}

	@AfterClass(groups = { "smoke", "regression" })
	public void ConfigAC() throws Throwable {
		System.out.println("After Class Executed");
		driver.quit();
	}

	@AfterSuite(groups = { "smoke", "regression" })
	public void ConfigAS() throws Throwable {
		System.out.println("DataBase connection Revoked, Status Updated");
	}

}
