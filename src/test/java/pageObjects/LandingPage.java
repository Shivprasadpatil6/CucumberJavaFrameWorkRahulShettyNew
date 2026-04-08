package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.TestContextSetup;

public class LandingPage {
	public WebDriver driver;
	TestContextSetup testContextSetup;
 By serach=By.xpath("//input[@type='search']");
By prductName= By.cssSelector("h4.product-name");
By topDeals=By.linkText("Top Deals");
By increment=By.cssSelector("a.increment");
By addToCart=By.cssSelector(".product-action button") ;


// constructor except driver object when we  create object invoke constructor
public LandingPage(WebDriver driver)
{
	this.driver=driver;
}
public void searchItem(String name)
{
	driver.findElement(serach).sendKeys(name);
}
public void getSearchText()
{
	driver.findElement(serach).getText();
}
public void incrementQuantity(int quantity)
{
	int i=quantity-1;
	while(i>0) // 0>0 condition fall loop exit that code run three times 
	{
		driver.findElement(increment).click();
		i--;
	}
}

public void addToCart()
{
	driver.findElement(addToCart).click();
}
public String getProductName()
{
	return driver.findElement(prductName).getText();
}

public void selectTopDealsPage()
{
	driver.findElement(topDeals).click();
}

public String getTitleLandingPage()
{
	return driver.getTitle();
}




}
