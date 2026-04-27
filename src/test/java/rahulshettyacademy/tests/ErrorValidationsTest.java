package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.retryTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class ErrorValidationsTest extends BaseTest {
	@Test(groups="ErrorHandling",retryAnalyzer=retryTest.class)
	public void LoginErrorValidation()
	{
		String productName = "ADIDAS ORIGINAL";
		ProductCatalogue Productcatalogue = landingpage.loginApplication("Ashwini@gmail.com", "Chitti@2028");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
	}
	@Test
	public void ProductErrorValidation() throws IOException, InterruptedException {
		String productName = "ADIDAS ORIGINAL";
		ProductCatalogue Productcatalogue = landingpage.loginApplication("manuA@gmail.com", "Chitti@123");
		List<WebElement> products = Productcatalogue.getProductList();
		Productcatalogue.addProductToCart(productName);
		CartPage cartpage = Productcatalogue.goToCartPage();
		Boolean match = cartpage.VerifyProductDisplay("ORIGINAL");
		Assert.assertFalse(match);
		
	}

}
