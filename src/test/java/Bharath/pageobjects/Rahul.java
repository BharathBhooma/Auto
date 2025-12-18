package Bharath.pageobjects;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Bharath.pageobjects.Landingpage1;
import Main.Landingpage;
import utils.TestC;

public class Rahul {
	
	

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver;
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		String productName = "Zara";
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/client/");
		Landingpage1 landingpageb = new Landingpage1(driver);
		landingpageb.goTo();
		productCatalogue ProductCatalogue = landingpageb.loginPage("anshika@gmail.com", "Iamking@000");
		//productCatalogue ProductCatalogue = new productCatalogue(driver);
		List<WebElement>products=ProductCatalogue.getProductList();
		System.out.println("hi");
		ProductCatalogue.addProductToCart(productName);
		System.out.println("hi");
		cartPage CartPage = ProductCatalogue.goToCart();
	    Boolean match = CartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(match);
		
		//CartPage.goToCheckout();
			
			CheckoutPage checkoutPage = CartPage.goToCheckout();
			checkoutPage.selectCountry("India");
			ConfirmationPage confirmationPage = checkoutPage.submitOrder();
				String confirmMessage = confirmationPage.getConfirmationMessage();
				
				Assert.assertTrue(confirmMessage.equalsIgnoreCase(" Thankyou for the order. "));
				

			}
		
}

	
       

