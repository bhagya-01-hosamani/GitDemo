package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) 
	{
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(xpath="//input[@id='input-firstname']") 
	WebElement txtfname;
	
	@FindBy(xpath="//input[@id='input-lastname']") 
	WebElement txtlname;
	
	@FindBy(xpath="//input[@id='input-email']") 
	WebElement txtemail;
	
	@FindBy(xpath="//input[@id='input-telephone']") 
	WebElement txttelephone;

	@FindBy(xpath="//input[@id='input-password']") 
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@id='input-confirm']") 
	WebElement txtconpassword;
	
	@FindBy(xpath="//input[@name='agree']") 
	WebElement clkprivacypol;
	
	@FindBy(xpath="//input[@value='Continue']") 
	WebElement btncontinuebtn;
	
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgconfirmation;
	
	

	public void setFirstName(String firstname) {
		txtfname.sendKeys(firstname);
		
	}
	
	public void setlastname(String lastname) {
		txtlname.sendKeys(lastname);
	}
	
	public void setemail(String txtemailadd) {
		txtemail.sendKeys(txtemailadd);
	}
	
	public void settelephone(String tel) {
		txttelephone.sendKeys(tel);
	}
	
	public void setpassword(String pwd) {
		txtpassword.sendKeys(pwd);
	}
	
	public void setconpassword(String pwd) {
		txtconpassword.sendKeys(pwd);
	}
	
	public void setprivecypolocy() {
		clkprivacypol.click();
	}
	
	public void setbtncontinue() {
		btncontinuebtn.click();
		
	}
	
	public String getConfirmationmsg() {
		try {
			return(msgconfirmation.getText());
		}catch(Exception e) {
			return(e.getMessage());
		}
		
	}
	
	
	
}
