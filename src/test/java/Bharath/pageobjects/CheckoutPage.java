package Bharath.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAbstractcomponents.Abstractcomponents;

public class CheckoutPage extends Abstractcomponents {

	WebDriver driver;
	public CheckoutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}

	@FindBy(css= ".action_submit")
	WebElement submit;
	@FindBy(css = "[placeholder ='Select Country']")
	WebElement Country;
	@FindBy(xpath = "//button[contains(@class,'ta-item')])[2]")
	WebElement selectCountry;
	By results = By.cssSelector(".ta-results");
	
	public void selectCountry(String countryName) {
		Actions a = new Actions(driver);
		a.sendKeys(Country, countryName).build().perform();
		waitforElementToAppear(By.cssSelector(".ta-results"));
		
	}
	public ConfirmationPage submitOrder()
	{
		submit.click();
		return new ConfirmationPage(driver);
		 
		
				
				
	}
	
	
}
