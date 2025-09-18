package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	
	public HomePage(WebDriver driver)
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	
	@FindBy(xpath="//span[normalize-space()='My Account']") 
	WebElement lnkaccount;
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement lnkregaccount;
	
	@FindBy(linkText="Login") 
	WebElement linklogin;
	
	public void clickMyAccount()
	{
		lnkaccount.click();
	}
	
	public void clickRegister()
	{
		lnkregaccount.click();
	}
	
	public void clicklogin()
	{
		linklogin.click();
	}

}
