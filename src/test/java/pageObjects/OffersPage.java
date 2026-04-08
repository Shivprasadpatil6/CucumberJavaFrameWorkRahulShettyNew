package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.TestContextSetup;

public class OffersPage {

	public WebDriver driver;
	TestContextSetup testContextSetup;
	
	public OffersPage(WebDriver driver)
	{
		this.driver=driver;
		
	}
	
	// when you declare a variable as private then no other classes can modify your locators
	//only your public method is present in the same class are only eligible to modify or make an changes
	// you can only access them by method you can still bring our public private we called this as en encapsulation
	private  By serach=By.xpath("//input[@type='search']");
	private By productName=By.cssSelector("tr td:nth-child(1)");
	
	
	
	
	
	public void searchItem(String name)
	{
		driver.findElement(serach).sendKeys(name);
	}
	public void getSearchText()
	{
		driver.findElement(serach).getText();
	}
	
	public String getProductName()
	{
		return driver.findElement(productName).getText();
	}
}
