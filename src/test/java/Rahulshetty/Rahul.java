package Rahulshetty;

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
		
		driver.findElement(By.id("userEmail")).sendKeys("anshika@gmail.com");
		driver.findElement(By.id("userPassword")).sendKeys("Iamking@000");
		driver.findElement(By.id("login")).click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		for (int i = 0; i < products.size(); i++) {
			String name = products.get(i).getText().split(" ")[0].trim();
			System.out.println(productName);
			if (name.equalsIgnoreCase("Zara")) {
				driver.findElement(By.cssSelector(".btn.w-10.rounded")).click();
				// WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(5));
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#toast-container")));
			String toast=driver.findElement(By.cssSelector("#toast-container")).getText();
			System.out.println(toast);
			 Thread.sleep(2000);
			wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
			driver.findElement(By.xpath("/html/body/app-root/app-dashboard/app-sidebar/nav/ul/li[4]/button")).click();
				Thread.sleep(2000);
				driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();
				Actions a = new Actions(driver);
				a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")),"india").build().perform();
				wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ng-star-inserted:nth-of-type(2)")));
				driver.findElement(By.cssSelector(".ng-star-inserted:nth-of-type(2)")).click();
				JavascriptExecutor js = (JavascriptExecutor) driver;
				Thread.sleep(2000);
				js.executeScript("window.scrollBy(1075,17000)");
				driver.findElement(By.xpath("//a[contains(text(),'Place Order')]")).click();
				
				String last = driver.findElement(By.cssSelector(".hero-primary")).getText();
				Assert.assertTrue(last.equalsIgnoreCase(" Thankyou for the order. "));
				

			}
		}
		
		//driver.findElement(By.xpath("//button[contains(text(),'Checkout')]")).click();
		
		//driver.findElement(By.xpath("//button[@routerlink='/dashboard/cart']")).click();
		//List<WebElement> cartProducts = driver.findElements(By.xpath("//div[@class='cartSection']"));
		//Boolean match = cartProducts.stream().anyMatch(cartProduct-> cartProduct.getText().equalsIgnoreCase(productName));
		//for (int i=0; i<cartProducts.size(); i++) {
			//String Cart =products.get(i).getText();
			//System.out.println(Cart);
			//if (Cart.equalsIgnoreCase("Zara")) {
				
			}
	
       
	}

