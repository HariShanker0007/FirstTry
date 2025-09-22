package com.comcast.crm.CampaignsTest;

import org.testng.annotations.Test;

import com.comcast.crm.BaseClass.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.CreateCampaignPage;
import com.comcast.crm.ObjectRepositoryUtility.Homepage;
import com.comcast.crm.WebdriverUtility.JavaUtility;
import com.comcast.crm.genericUtility.ExcelUtility;

public class CreateCampaignTest extends BaseClass{
	
	@Test
	public void CreateCampaignTest() throws Throwable{
		JavaUtility jlib = new JavaUtility();
		int rn = jlib.getRandomNumber();
		
		ExcelUtility elib= new ExcelUtility();
		String campName = "Adweuyhwerty";/*elib.getDataFromExcel("Campaign", 1, 1)+rn;*/
		String tarSize = elib.getDataFromExcel("Campaign", 1, 3)+rn;
		
		Homepage hp = new Homepage(driver);
		hp.getCreateCampaignBtn().click();
		
		CreateCampaignPage cp = new CreateCampaignPage(driver);
		String msg = cp.createCampaignWithMandatoryDetails(campName, tarSize);
		
		System.out.println(msg);
		Thread.sleep(2000);
		hp.logOut(driver);			
	}
}
