package pageObjects;

import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	
	public LandingPage landingPage;
	public WebDriver driver;
	public OffersPage offersPage;
	public CheckoutPage checkoutPage;

	// this class responsible to give p
	// reason we called factory in the same pattern because this is the factory inn this class we are going create objects for all the pageobject files
	// pageobject manager pass the driver to all page induvisually
	//pageobjectmanager initilise in testcontextsetup
	
	public  PageObjectManager(WebDriver driver)
	{
		this.driver=driver;
	}
	public LandingPage getLandingPage()
	{
		//once you get object you can return
		landingPage=new LandingPage(driver);
		return landingPage;
	}
	
	public OffersPage OfferPage()
	{
		offersPage=new OffersPage(driver);
		return offersPage;
	}
	
	public CheckoutPage getCheckoutPage()
	{
		checkoutPage=new CheckoutPage(driver);
		return checkoutPage;
	}
	

}
