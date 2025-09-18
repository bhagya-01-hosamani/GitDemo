package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass{

	
	@Test
	public void verify_login()
	{
		logger.info("****Starting TC002_loginTest******");
		
		try
		{
		//HomePage
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clicklogin();
		
		
		//Login
		LoginPage lp=new LoginPage(driver);
		lp.setemail("bhagyashreehosamani21@gmail.com");
		lp.setpassword("Vedansh@098");
		lp.clickLogin();
		
		
		//MyAccount
		MyAccountPage macc=new MyAccountPage(driver);
		boolean targetpage=macc.isMyAccountPageExists();
		
		Assert.assertTrue(targetpage);
		
		}
		catch(Exception e)
		{
			Assert.fail();
		}
			logger.info("****finished TC002_loginTest******");
			
	
		
	}
	
}
