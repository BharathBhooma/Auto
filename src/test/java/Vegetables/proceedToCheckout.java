package Vegetables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import Components.Components;

public class proceedToCheckout extends Components{
WebDriver driver;
By proceedToCheckout = By.xpath("//*[@id=\"root\"]/div/div/div/div/button");
private By DropDown = By.xpath("//option[@value='India']");
private By select = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/select");
By Country = By.xpath("//*[@id=\"root\"]/div/div/div/div/div/select/option[89]");
//*[@id="root"]/div/div/div/div/div/select/option[89]
	public proceedToCheckout(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
		
	}
	
public void checkout() {
	
	driver.findElement(proceedToCheckout).click();
	driver.findElement(select).click();
	driver.findElement(Country).sendKeys("India");
	
}
public void SelectCountry(String Country) {
	WebElement dropDownElememt = driver.findElement(DropDown);
	Select dropdown = new Select(dropDownElememt);
	dropdown.selectByVisibleText(Country);
	
	
	
	
}
	
}
