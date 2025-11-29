package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePage {

	public MyAccountPage(WebDriver driver) {
		super(driver);
	}
	
	//my account page heading
	@FindBy(xpath="//h2[normalize-space()='My Account']") WebElement msgHeading;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']") WebElement lnklogout;//Added in step6
	
	public boolean isMyAccountPageExist() {
        //if account page exist then return true
		try {
		return msgHeading.isDisplayed();
		}//if not then return false
		catch(Exception e) {
			return false;
		}
	}
	
	public void clickLogout() {
		lnklogout.click();
	}
	
}
