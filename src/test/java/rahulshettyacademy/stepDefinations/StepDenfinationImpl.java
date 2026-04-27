package rahulshettyacademy.stepDefinations;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class StepDenfinationImpl extends BaseTest {
	public LandingPage landingpage;
	public ProductCatalogue Productcatalogue;
	public ConfirmationPage confirmationPage;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException
	{
		landingpage=launchApplication();
	}
	@Given("^Logged in with username (.+) and password (.+)$") //(.+) means any value or character regular expression
	public void logged_in_with_username_and_password(String username, String password) {
	    Productcatalogue = landingpage.loginApplication(username, password);
	}
	@When("^I add product (.+) to cart$")
	public void I_add_product_to_cart(String productname) throws InterruptedException
	{
		List<WebElement> products = Productcatalogue.getProductList();
		Productcatalogue.addProductToCart(productname);
	}
	@When("^Checkout (.+) and submit the order$")
	public void Checkout_submit_the_order(String productname)
	{
		CartPage cartpage = Productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay(productname);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartpage.goToCheckout();
		checkOutPage.selectCountry("india");
		//checkOutPage.submitOrder();
		confirmationPage = checkOutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_conformationPage(String string)
	{
		String comfirmmessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(comfirmmessage.equalsIgnoreCase(string));
		driver.close();
	}
	@Then("{string} message is displayed")
	public void message_is_displayed(String stringarg1)
	{
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
		driver.close();
	}
}
