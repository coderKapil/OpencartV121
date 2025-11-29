package testCases;
import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationPage extends BaseClass {

	@Test(groups = {"regression","master"})
	public void verify_account_registration() {
		
		logger.info("***** Starting TC001_AccountRegistrationPage *****");
		
		try {
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		logger.info("Clicked on My Account link");
		hp.clickRegister();
		logger.info("Clicked on Register link");
		
		
        AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
        logger.info("Providing customer details...");
        regpage.setFirstName(randomString().toUpperCase());
        regpage.setLastName(randomString().toUpperCase());
        regpage.setEmail(randomString()+"@example.com");
        regpage.setPhone(randomNumbers());
        
        String password = randomAlphaNumberic();
        regpage.setPassword(password);
        regpage.setConfPassword(password);
        regpage.clicknewsletter();
        regpage.clickpolicy();
        regpage.clickcontinuebtn();

        logger.info("Validating expected message...");
        String confmsg = regpage.getConfirmationMsg();
        
        if(confmsg.equals("Your Account Has Been Created!")) {
        	Assert.assertTrue(true);
        }
        else {
        	logger.error("Test Failed...");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
        }
        
        //Assert.assertEquals(confmsg,"Your Account Has Been Created!!!!");	
    
		}
		catch(Exception e) {
			Assert.fail();//bcs if our catch block executed it means that our test case is failed 
		}
		
		logger.info("***** Finished TC001_AccountRegistrationPage *****");
	}
	
}
