package com.comcast.crm.ObjectRepositoryUtility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.comcast.crm.WebdriverUtility.WebDriverUtility;

public class DeleteCampaignPage {
     WebDriver driver;
	public DeleteCampaignPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}
	
	
	@FindBy(xpath = "//option[text()='Search by Campaign Id']")
	private WebElement SearchCampaign;
	
	@FindBy(xpath = "//option[text()='Search by Campaign Id']")
	private WebElement SearchCampaign1;
	
	@FindBy(xpath = "//input[@value='Delete']")
	private WebElement confirmDeletebtn;
	
	@FindBy(xpath = "(//button[@aria-label='close'])[2]")
	private WebElement closebtn;
	



	public WebElement getClosebtn() {
		return closebtn;
	}



	public WebElement getSearchCampaign() {
		return SearchCampaign;
	}



	public WebElement getSearchCampaign1() {
		return SearchCampaign1;
	}



	public WebElement getConfirmDeletebtn() {
		return confirmDeletebtn;
	}



	public String DeleteCampaignPagee(String Campaignname,String targetSize) throws Throwable {
		CreateCampaignPage cp= new CreateCampaignPage(driver);	
		cp.createCampaignWithMandatoryDetails(Campaignname, targetSize);
		Thread.sleep(1000);
		driver.findElement(By.xpath("//td[text()='"+Campaignname+"']/..//i[@title='Delete']")).click();
		Thread.sleep(1000);
		confirmDeletebtn.click();
		Thread.sleep(1000);
		WebElement recheck = driver.findElement(By.xpath("//div[text()='"+Campaignname+" Campaign Successfully Deleted ']"));
		closebtn.click();
		System.out.println(recheck.getText());
		
		return recheck.getText();
		
	}

}
