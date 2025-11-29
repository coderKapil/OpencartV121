package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

	@Test(groups = {"sanity","master"})
	public void verify_account_login() {
		logger.info("***** Starting TC_002_LoginTest *****");
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login Page
		LoginPage lp = new LoginPage(driver);
		//data coming from property file object
		lp.setemail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clicklogin();
		
		//MyAccount page
		
		MyAccountPage map = new MyAccountPage(driver);
		boolean targetPage = map.isMyAccountPageExist();
//in the first two param it will comapre the value if it is passed TC will pass else it fail 
//it will print login failed message
		//Assert.assertEquals(targetPage,true,"Login Failed");
		//OR
		Assert.assertTrue(targetPage);
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("***** Finished TC_002_LoginTest *****");
	}
}
