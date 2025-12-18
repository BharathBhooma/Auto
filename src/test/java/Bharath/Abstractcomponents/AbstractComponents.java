package Bharath.Abstractcomponents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Bharath.pageobjects.cartPage;

public class AbstractComponents   {
WebDriver driver;
	public AbstractComponents(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}

	@FindBy(css= "[routerlink*cart']")
	WebElement cartHeader;
	


public void waitForElementToAppear(By findBy) {
	
	WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(5));
    wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(findBy));
    
   
    
}
public cartPage goToCartPage()
{
	cartHeader.click();
	cartPage CartPage = new cartPage(driver);
	return CartPage;
}
public void waitForElementToDisappear(WebElement spinner) {
	WebDriverWait wait = new  WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
}

}
