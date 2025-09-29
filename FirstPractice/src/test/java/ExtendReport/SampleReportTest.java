package ExtendReport;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class SampleReportTest {

	@Test
	public void createContactTest() {
		
		//Spark report Config
		ExtentSparkReporter  spark	= new ExtentSparkReporter("./AdvanceReport/report.html");
		spark.config().setDocumentTitle("CRM Test Suite Result");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);
		
		//add Env Information & Create Test
		ExtentReports report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("OS", "Windows-10");
		report.setSystemInfo("BROWSER", "CHROME-100");
		ExtentTest test= report.createTest("createContactTest");
		
		
		
		test.log(Status.INFO,"Login to App");
		test.log(Status.INFO,"Navigate to contact Page");
		test.log(Status.INFO,"Create Contact");
		if ("HDFC".equals("HFDC")) {
			test.log(Status.PASS,"Contact is Created");
		}
		else {
			test.log(Status.FAIL,"Contact is Not Created");
		}
		report.flush();
		System.out.println("Login into App");
	}
}
