package Vegetables;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.Assert;

public class Main {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver;
		driver = new EdgeDriver();
		//driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		GreenKart g=new GreenKart(driver);
		EdgeOptions options= new EdgeOptions();
		options.addArguments("--inprivate");
		
		g.goTo();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		addtocart addToCart = new addtocart(driver);
		addToCart.productName("Brocolli");
		proceedToCheckout checkout= new proceedToCheckout(driver);
		//Thread.sleep(1000);
		checkout.checkout();
		Thread.sleep(2000);
		checkout.SelectCountry("India");
		//checkout.Country("India");
		
//	boolean match = title.equals(productName);
	//Assert.assertTrue(match);
		
		
		
		
		
	}
}
