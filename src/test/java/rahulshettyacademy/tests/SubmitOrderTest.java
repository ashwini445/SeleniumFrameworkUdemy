package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.OrderPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class SubmitOrderTest extends BaseTest {
	String productName = "ADIDAS ORIGINAL";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		ProductCatalogue Productcatalogue = landingpage.loginApplication(input.get("email"), input.get("password"));
		Productcatalogue.addProductToCart(input.get("product"));
		CartPage cartpage = Productcatalogue.goToCartPage();
		// CartPage cartpage=new CartPage(driver);
		Boolean match = cartpage.VerifyProductDisplay(input.get("product"));
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartpage.goToCheckout();
		checkOutPage.selectCountry("india");
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		String comfirmmessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(comfirmmessage.equalsIgnoreCase("Thankyou for the order."));
	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalogue Productcatalogue = landingpage.loginApplication("Ashwini@gmail.com", "Chitti@2018");
		OrderPage orderpage = Productcatalogue.goToOrdersPage();
		Assert.assertTrue(orderpage.VerifyOrderDisplay(productName));
	}

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.data");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}
	
	

	@DataProvider
//	  public Object[][] getData()
//	  {
//	   return new Object[][] {{"Ashwini@gmail.com","Chitti@2018","ADIDAS ORIGINAL"},{"Aadvi@gmail.com","Chitti@2018","ZARA COAT 3"}};
//	    
//	  }
	/*
	 * HashMap<String,String> map = new HashMap<>(); map.put("email",
	 * "Ashwini@gmail.com"); map.put("password", "Chitti@2018"); map.put("product",
	 * "ADIDAS ORIGINAL");
	 * 
	 * HashMap<String,String> map1 = new HashMap<>(); map1.put("email",
	 * "Aadvi@gmail.com"); map1.put("password", "Chitti@123"); map1.put("product",
	 * "ZARA COAT 3");
	 * 
	 * return new Object[][] {{map},{map1}};
	 */

	public static void main(String[] args) throws InterruptedException, IOException {
	}

}
