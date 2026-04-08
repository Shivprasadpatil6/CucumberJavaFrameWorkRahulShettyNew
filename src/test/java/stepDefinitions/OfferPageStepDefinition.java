package stepDefinitions;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferPageStepDefinition {
	
	public WebDriver driver;
	public String landingPageProductName;
	public String offerPageProductName;
	TestContextSetup testContextSetup;
	PageObjectManager pageObjectManager;
	public OffersPage offersPage;
	//Single responsibility
	//loosly coupled/
	//factory design pattern one sigle class repposnbility
	
	public  OfferPageStepDefinition(TestContextSetup testContextSetup)
	{
		this.testContextSetup=testContextSetup;
		
	}
	//same we have to provide cap and dollar dot + sigin for dynamic data
@Then("^user searched for (.+) shortname in offers page$")
	public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws InterruptedException {
		switchToOffersPage();
		OffersPage offerPage=new OffersPage(testContextSetup.driver);
		offerPage.searchItem(shortName);
        Thread.sleep(3000);
        offerPageProductName=  offerPage.getProductName();
  }
	public void switchToOffersPage()
	{
		//two window we store into set collection type
		// if switched to ofer page >skip below part
//	if(testContextSetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers"))
	// goal of step definition ask logic what you need	
		// Factory design pattern- we are going to create factory which responsible for create object all project
		//testContext setup dependency injection class
		   LandingPage landingPage=testContextSetup.pageObjectManager.getLandingPage();
		          landingPage.selectTopDealsPage();
		          testContextSetup.genericUtils.SwitchWindowToChild();
	}
	
@Then("validate product name in offers page matches with Landing Page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
	    Assert.assertEquals(offerPageProductName, testContextSetup.landingPageProductName);
	  
	}
}
