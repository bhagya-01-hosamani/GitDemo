package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class) //getting data provider from different  
	 public void verify_loginDDT(String email, String pwd, String exp)
	 {
		
		logger.info("******starting TC003_LoginDDT***********");
	    try {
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
	
			
			/*Data is valid -Login success- test pass- logout
			 * Data is valid -- login failed -test fail
			 * 
			 * Data is invalid --login success  -test fail - logout
			 * Data is invalid - login failed -test pass
			 */
			
			if(exp.equalsIgnoreCase("Valid"))
			{
				
				if(targetpage==true) 
				{
					Assert.assertTrue(true);
					macc.clicklogout();
				}
				else
				{
					Assert.assertTrue(false);
				}
			}
			
		
				
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetpage==true) 
				{
					macc.clicklogout();
					Assert.assertTrue(false);
					
				}
				else
				{
					Assert.assertTrue(true);
				}

			}
	    }
	    catch(Exception e)
	    {
	    	Assert.fail();
	    }
	    
		logger.info("**************finished TE003_LoginTest*************");
	
}
}
