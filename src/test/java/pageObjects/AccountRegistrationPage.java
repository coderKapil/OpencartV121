package pageObjects;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath="//input[@id='input-firstname']") WebElement txtfirstname;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement txtlastname;
	@FindBy(xpath="//input[@id='input-email']") WebElement txtemail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement txtTelephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement txtpassword;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement confpassword;
    @FindBy(xpath="//label[normalize-space()='Yes']") WebElement newsletter;
    @FindBy(xpath="//input[@name='agree']") WebElement chkpolicy;
    @FindBy(xpath="//input[@value='Continue']") WebElement btncontinue;
    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") 
    WebElement msgconfirmation;
    
    public void setFirstName(String fname) {
    	txtfirstname.sendKeys(fname);
    }
    public void setLastName(String lname) {
    	txtlastname.sendKeys(lname);
    }
	
    public void setEmail(String email) {
    	txtemail.sendKeys(email);
    }
    
    public void setPhone(String phone) {
    	txtTelephone.sendKeys(phone);
    }
    
    public void setPassword(String pswd) {
    	txtpassword.sendKeys(pswd);
    }
    
    public void setConfPassword(String confpswd) {
    	confpassword.sendKeys(confpswd);
    }
    
    public void clicknewsletter() {
    	newsletter.click();
    }
    
    public void clickpolicy() {
    	chkpolicy.click();
    }
    
    public void clickcontinuebtn() {
    	//sol1
    	btncontinue.click();
    	
    	//sol2
//    	btncontinue.submit();
    	
    	//sol3
//    	Actions act = new Actions(driver);
//    	act.moveToElement(btncontinue).click().perform();
    	
    	//sol4
//    JavascriptExecutor js = (JavascriptExecutor)driver;
//    js.executeScript("arguments[0].click();", btncontinue);
    	
    	//sol5
//    btncontinue.sendKeys(Keys.RETURN);
    	
    	//sol6
//  WebDriverWait mywait = new WebDriverWait(driver,Duration.ofSeconds(10));	
//  mywait.until(ExpectedConditions.elementToBeClickable(btncontinue)).click();	
    }
    
    public String getConfirmationMsg() {
//it will capture the text message then return it we will use it for validation 
//if it fails to return the text then it will throw a exception which will be handled by this catch block  	
    	try {
    		return (msgconfirmation.getText());
    	}
    	catch(Exception e) {
    		return (e.getMessage());
    	}
    }
    
    
	
}
