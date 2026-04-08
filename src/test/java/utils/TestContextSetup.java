package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import pageObjects.PageObjectManager;

public class TestContextSetup {
	public WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	public PageObjectManager pageObjectManager;
	public TestBase testBase;
	public GenericUtils genericUtils;
	
	// testContextsetUp we are actually initilise object of page manager
	// this how driver we pass driver WebDRiver manager give driver
	// we have pageobject manager take driver from webdriver manager
	// we can inject this class directly into step definitinos
	public TestContextSetup() throws IOException
	{
		testBase=new TestBase();
		driver=testBase.WebDriverManager();
		pageObjectManager=new PageObjectManager(driver);
		genericUtils =new GenericUtils(driver);
		
		
		 //how will get driver we have to call testBase.WebDriverManager
//		pageObjectManager =new PageObjectManager(testBase.WebDriverManager());
		// we can get driver from testBAse class we have to call 
//		genericUtils =new GenericUtils(testBase.WebDriverManager());
	}
}
