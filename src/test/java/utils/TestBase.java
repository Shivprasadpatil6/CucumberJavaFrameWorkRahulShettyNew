package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {
	
	public WebDriver driver;
	// jisko driver chaihye they will call webdriverManager method
	public WebDriver WebDriverManager() throws IOException
	{
		// those class has ability read properties file
		FileInputStream fis=new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\resources\\global.properties") ;
		Properties prop=new Properties();
		prop.load(fis);
		String url=prop.getProperty("QAurl");
	    String browser_properties=	prop.getProperty("browser");
	 String browser_maven=   System.getProperty("browser");
	 //result=testCondition ? value1 :value2
	 //browser null means something coming from terminal condition is true value 1 would be print and store in result  if it is false value2 would be print and
	 // store into result variable nothing come from your terminal 
	 String browser= browser_maven !=null ? browser_maven:browser_properties;
	 
		
		
		if(driver==null)
		{
			
			if(browser.equalsIgnoreCase("chrome"))
			{
				driver =new ChromeDriver();
			}
			if(browser.equalsIgnoreCase("firefox"))
			{
				driver =new FirefoxDriver();
			}
			if(browser.equalsIgnoreCase("edge"))
			{
				// geko driver 
				driver =new EdgeDriver();
			}
			
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			
		   driver.get(url);
		}
		// if driver initilise you simply return driver
		return driver;
	}

}
