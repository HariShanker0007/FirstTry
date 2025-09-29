package com.comcast.crm.CampaignsTest;

import org.testng.annotations.Test;

import com.comcast.crm.BaseClass.BaseClass;
import com.comcast.crm.ObjectRepositoryUtility.CreateCampaignPage;
import com.comcast.crm.ObjectRepositoryUtility.Homepage;
import com.comcast.crm.WebdriverUtility.JavaUtility;
import com.comcast.crm.genericUtility.ExcelUtility;

public class CreateCampaignTest extends BaseClass {

	@Test
	public void createCampaign() throws Throwable {
	    System.out.println("---- Create Campaign Test Started ----");

	    JavaUtility jlib = new JavaUtility();
	    int rn = jlib.getRandomNumber();

	    String campName = elib.getDataFromExcel("Campaign", 1, 0) ;
	    String tarSize = elib.getDataFromExcel("Campaign", 1, 1) + rn;

	    Homepage hp = new Homepage(driver);
	    System.out.println("Clicking Create Campaign button...");
	    hp.getCreateCampaignBtn().click();

	    CreateCampaignPage cp = new CreateCampaignPage(driver);
	    System.out.println("Filling campaign details...");
	    String msg = cp.createCampaignWithMandatoryDetails(campName, tarSize);

	    System.out.println("✅ Campaign Created Successfully: " + msg);
	}

}
