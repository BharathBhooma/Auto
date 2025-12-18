package Vegetables;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Components.Components;

public class GreenKart extends Components {

	WebDriver driver;
	
	public GreenKart(WebDriver driver) {
		super(driver);
	
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		
	}
}
