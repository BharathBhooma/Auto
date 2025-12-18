package Bharath.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Bharath.Abstractcomponents.AbstractComponents;

public class Landingpage1 extends AbstractComponents {
	
WebDriver driver;
public Landingpage1(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
	
}

//WebElement userEmail = driver.findElement(By.id("userEmail"));

  @FindBy(id="userEmail")
  WebElement userEmail;
  
  @FindBy(id="userPassword")
  WebElement passwordEl;
  
  @FindBy(id="login")
  WebElement submit;
    
  public productCatalogue loginPage(String email, String password) {
	  
	  userEmail.sendKeys(email);
	  passwordEl.sendKeys(password);
	  submit.click();
	  productCatalogue ProductCatalogue = new productCatalogue(driver);
	  return ProductCatalogue;
	  
	  
  }
  public void goTo() {
	  driver.get("https://rahulshettyacademy.com/client/");
	  
	  
  }
}

