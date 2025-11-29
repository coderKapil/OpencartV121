package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;


public class TC003_LoginDDT extends BaseClass {
	//here we are providing dataprovider name and in which class the data provider is present explicitly
//getting data provider from diff class , if data provider is in the same class then this parameter is not req i.e dataProviderClass
	@Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class , groups = "Datadriven")
	public void verify_loginDDT(String email, String pswd, String exp) throws InterruptedException {//exp means expected result
	
		logger.info("***** Starting TC003_LoginDDT *****");
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login Page
		LoginPage lp = new LoginPage(driver);
		//data coming from property file object
		lp.setemail(email);
		lp.setPassword(pswd);
		lp.clicklogin();
		
		//MyAccount page
		
		MyAccountPage map = new MyAccountPage(driver);
		boolean targetPage = map.isMyAccountPageExist();

//		validation starts here
/*
 Data is valid - success - test pass - logout
               - login failed - test failed
 
 Data is invalid - login success - test fail - logout
                 - login fail - test pass
 */
		if(exp.equalsIgnoreCase("Valid")) {
			//if target page is true means login is successful
			if(targetPage == true) {
			map.clickLogout();//after assertion no statement will be executed thats why it is put at the end
			Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("Invalid")) {
			if(targetPage == true) {
				map.clickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}
		}
		catch(Exception e) {
			Assert.fail();
		}
		Thread.sleep(3000);
		logger.info("***** Finished TC003_LoginDDT *****");
		
		
		
		
		
		
	}
	
}
