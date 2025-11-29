package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

//Constructor	
	public HomePage(WebDriver driver){
//invoking immediate parent class constructor using super keyword
		super(driver);//passing this driver to the parent class constructor to initiate the driver
	}
	
//Locators	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement lnkMyAccount;
	@FindBy(xpath = "//a[normalize-space()='Register']") WebElement linkRegister;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement linkLogin;
	
//Action methods	
	public void clickMyAccount() {
		lnkMyAccount.click();
	}
	
	public void clickRegister() {
		linkRegister.click();
	}
	
	public void clickLogin() {
		linkLogin.click();
	}
	
}
