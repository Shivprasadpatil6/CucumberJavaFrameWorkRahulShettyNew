package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utils.TestContextSetup;

public class CheckoutPage {
	public WebDriver driver;
	TestContextSetup testContextSetup;
	//img[@alt='Cart']
	 By cartBag= By.xpath("//img[@alt='Cart']");
	  By checkOutButton =By.xpath("//button[normalize-space()='PROCEED TO CHECKOUT']");
	  By promoBtn=By.xpath("//button[@class='promoBtn']");
	  By placeOrder=By.xpath("//button[contains(text(),'Place Order')]");
	
	//button[contains(text(),'Apply')]



// constructor except driver object when we  create object invoke constructor
public CheckoutPage(WebDriver driver)
{
	this.driver=driver;
}
public void CheckoutItems()
{
	driver.findElement(cartBag).click();
    driver.findElement(checkOutButton).click();
}
//here we have to verified applied button is present place order button present

public boolean VerifyPromoBtn()
{
	return driver.findElement(promoBtn).isDisplayed();
}

public boolean VerifyPlaceOrder()
{
	return driver.findElement(placeOrder).isDisplayed();
}

}
