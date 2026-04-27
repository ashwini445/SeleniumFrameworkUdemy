package rahulshettyacademy.pageobjects;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.support.ui.WebDriverWait;

import rahulshettyacademy.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents{
	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		super(driver);
		this.driver=driver;//initialization
		PageFactory.initElements(driver, this);
	}
	//WebElement userEmails = driver.findElement(By.id("userEmail")); //pom
		//PageFactory
		
		@FindBy(id="userEmail")
		WebElement userEmail;
		
		@FindBy(id="userPassword")
		WebElement passwordEle;
		
		@FindBy(id="login")
		WebElement submit;
		@FindBy(css="[class*='flyInOut']")
		WebElement errorMessage;
		public ProductCatalogue loginApplication(String email,String password)
		{
			userEmail.sendKeys(email);
			passwordEle.sendKeys(password);
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.visibilityOf(submit));
		wait.until(ExpectedConditions.elementToBeClickable(submit));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submit);
		try {
			submit.click();
		} catch (org.openqa.selenium.ElementClickInterceptedException e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
		}
			//submit.click();
			ProductCatalogue productCatalogue = new ProductCatalogue(driver);
			return productCatalogue;
		}
		public String getErrorMessage()
		{
			waitForWebElementToAppear(errorMessage);
			return errorMessage.getText();
		}
		public void goTo()
		{
			driver.get("https://rahulshettyacademy.com/client/#/auth/login");// login
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
