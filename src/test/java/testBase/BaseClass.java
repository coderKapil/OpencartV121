package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.Browser;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;//log4J
import org.apache.logging.log4j.Logger;//log4J

public class BaseClass {
	
	public static WebDriver driver;
	public Logger logger;//log4J
	public Properties p;
	
	
	@BeforeClass(groups= {"sanity","regression","master"})
	@Parameters({"os","browser"})
	public void setup(String os, String browser) throws IOException {
		//Loading config.properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
//it will automatically fetch the log4j2.xml file from the resources bcs by-default it will fetch files from that folder only		
		logger = LogManager.getLogger(this.getClass());//for log4J2 code
	
//		if execution environment is remote. This all is for grid setup
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			//os
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			}
			else {
				System.out.println("No matching os");
				return;
			}
				
			//browser
		   switch(browser.toLowerCase()){
		   case "chrome": capabilities.setBrowserName("chrome"); break;
		   case "edge": capabilities.setBrowserName("MicrosoftEdge"); break;
		   case "firefox": capabilities.setBrowserName("firefox"); break;
		   default:
			   System.out.println("No matching browser"); return;
		   }
//this will automatically trigger the grid environment		   
		   driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),capabilities);
			
		}
		
		//this is if execution environment is  local
		if(p.getProperty("execution_env").equalsIgnoreCase("local")) {
			switch(browser.toLowerCase()) {
			case "chrome": driver = new ChromeDriver(); break;
			case "edge": driver = new EdgeDriver(); break;
			case "firefox": driver = new FirefoxDriver(); break;
			default:System.out.println("Invalid browser name");
			return;//if browser name is incorrect so there is no point to execute further so return will exit from the entire execution
			}	
		}
		
//this method will deletes all the cookies from the web page if u have store any cokies on the web page
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(p.getProperty("appURL2"));//reading url from properties file
		driver.manage().window().maximize();
	}
	@AfterClass(groups= {"sanity","regression","master"})
	public void teardown() {
		driver.quit();
	}
	
	
	//customised method to generate random string
		public String randomString() {
		  String generatedString = RandomStringUtils.randomAlphabetic(5);
		  return generatedString;
		}
		
	//i have no telephone column in my registration form i just use it for testing purpose
		public String randomNumbers() {
			  String generatedNumber = RandomStringUtils.randomNumeric(10);
			  return generatedNumber;
			}
		
	//Random alphanumeric this method will generate the combination of alphabets and numbers 
		public String randomAlphaNumberic() {
			 String generatedString = RandomStringUtils.randomAlphabetic(3);
			 String generatedNumber = RandomStringUtils.randomNumeric(5);
			  return (generatedString+generatedNumber);
			}	
	  
		public String captureScreen(String tname) throws IOException {
			String timestamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());//timestamp
			TakesScreenshot takesScreenshot = (TakesScreenshot)driver;
			File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
//bcs screensht is in .png format			
			String targetFilePath = System.getProperty("user.dir")+"\\screenshots\\"+tname+"_"+timestamp+".png";
			File targetFile = new File(targetFilePath);
			//copying the souce file into target file
			sourceFile.renameTo(targetFile);
			return targetFilePath;
		}
		
		
		
		

}
