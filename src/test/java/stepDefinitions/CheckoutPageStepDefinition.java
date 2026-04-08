package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CheckoutPage;
import utils.TestContextSetup;

public class CheckoutPageStepDefinition {
	public CheckoutPage checkoutPage;
	TestContextSetup testContextSetup;
	public CheckoutPageStepDefinition(TestContextSetup testContextSetup)
	{
		this.testContextSetup=testContextSetup;
		this.checkoutPage=  testContextSetup.pageObjectManager.getCheckoutPage();
	}
	

	@Then("verify user has ability to enter promo code and place the order")
	public void verify_user_has_ability_to_enter_promo_code_and_place_the_order() {
//	checkoutPage=  testContextSetup.pageObjectManager.getCheckoutPage();
	Assert.assertTrue(checkoutPage.VerifyPromoBtn());
	Assert.assertTrue(checkoutPage.VerifyPlaceOrder());
	}
	@Then("^User proceeds to Checkout and validate the (.+) items in checkout page$")
	public void user_proceeds_to_checkout_and_validate_the_name_items_in_checkout_page(String name) throws InterruptedException {
		
		checkoutPage.CheckoutItems();
		
	}
	

}
