package Vegetables;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Components.Components;

public class addtocart extends Components{

	WebDriver driver;
	@FindBy(xpath="(//a[@class='increment'])[1]")
	List<WebElement> products;
	By addToCart = By.xpath("(//button[contains(text(),'ADD TO CART')])[1]");
	By GoToCart = By.xpath("//img[@alt='Cart']");
	By proceedToCheckout = By.xpath("//button[contains(text(),'PROCEED TO CHECKOUT')]");
	By title = By.xpath("//p[@class='product-name']");
	public addtocart(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	
		
				
		
				
	}
	
	public void productName(String productName) {
		for(int i=0;i<products.size();i++){
			String h = products.get(i).getText().split("-")[0].trim();
			System.out.println(productName);
			if(h.contains("Brocolli"));
			driver.findElement(addToCart).click();
			driver.findElement(GoToCart).click();
			driver.findElement(proceedToCheckout).click();
			//driver.findElement(title).getText();
			//System.out.println(title);
					
			
		
			
		}
			
	}
		
	}


