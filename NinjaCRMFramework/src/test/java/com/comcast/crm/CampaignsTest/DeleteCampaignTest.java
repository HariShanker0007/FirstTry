package com.comcast.crm.CampaignsTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.NewSessionPayload;
import org.testng.annotations.Test;

import com.comcast.crm.ObjectRepositoryUtility.DeleteCampaignPage;
import com.comcast.crm.ObjectRepositoryUtility.LoginPage;
import com.comcast.crm.genericUtility.ExcelUtility;
import com.comcast.crm.genericUtility.FileUtility;
import com.comcast.crm.genericUtility.JSONUtility;

import net.bytebuddy.asm.Advice.This;

public class DeleteCampaignTest{
	
	@Test
	public void deleteCampaign() {
		
		System.out.println("deleteCampaign");
//	public static void main(String[] args) throws Throwable {
//	FileUtility fp = new FileUtility();
//	ExcelUtility elib= new ExcelUtility();
//	WebDriver driver = null;
//	
//		String Browser = fp.getDataFromPropertiesFile("browser");
//		String URL = fp.getDataFromPropertiesFile("url");
//		String UN = fp.getDataFromPropertiesFile("un");
//		String PW = fp.getDataFromPropertiesFile("pw");
//		
//		
//		if(Browser.equals("edge")) {
//		  driver=new EdgeDriver();
//		  driver.manage().window().maximize();
//		  driver.get(URL);
//		}
//		
//		LoginPage lPage= new LoginPage(driver);
//		lPage.LoginToApp(UN, PW);
//		
//		String campName = elib.getDataFromExcel("Campaign", 1, 1);
//		String tarSize = elib.getDataFromExcel("Campaign", 1, 3);
//		
//		
//		
//		DeleteCampaignPage dPage = new DeleteCampaignPage(driver);
//		dPage.DeleteCampaignPagee(campName, tarSize);
//		
//		
//	}

	}
}
