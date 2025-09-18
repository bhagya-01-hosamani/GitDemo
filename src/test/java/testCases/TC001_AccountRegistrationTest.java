package testCases;

import java.time.Duration;


import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	@Test
	public void verify_account_registration()
	{
		
		logger.info("****Starting TC001_AccountRegistrationTest*****");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked On MyAccount Link...");
		hp.clickRegister();
		logger.info("Clicked On Regester Link...");
		
		
		
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		
		logger.info("Providing Customer Detailes....");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setlastname(randomString().toUpperCase());
		regpage.setemail(randomString()+"@gmail.com");   //randomly generated the email
		regpage.settelephone(randomNumber());
		
		String password=randomAlphanumeric();
        regpage.setpassword(password);   
		regpage.setconpassword(password);
	
		regpage.setprivecypolocy();
		regpage.setbtncontinue();
		
		logger.info("Validating expected messege...");
		String confmsg=regpage.getConfirmationmsg();
		if(confmsg.equals("Your Account Has Been Created!!!"));
		{
			Assert.assertTrue(true);
		}
		
		Assert.assertEquals(confmsg,"Your Account Has Been Created!");
		}
		catch(Exception e)
		{
			logger.error("Test failed");
			logger.debug("Debug logs...");
			Assert.fail();
			
		}
		logger.info("****Finished TC001_AccountRegistrationTest*********");
	}
	
		
}	
		


