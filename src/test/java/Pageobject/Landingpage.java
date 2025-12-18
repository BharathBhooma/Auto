package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAbstractcomponents.Abstractcomponents;

public class Landingpage extends Abstractcomponents {
 public WebDriver driver;
 public Landingpage(WebDriver driver) {
	 super(driver);
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
 }
 
 @FindBy(id="useremail")
 WebElement useremail;
 
 @FindBy(id="userPassword")
 WebElement passwordEl;
 
 @FindBy(id="login")
 WebElement submit;
 
 public void loginApplication(String email,String Password) {
	 useremail.sendKeys(email);
	 passwordEl.sendKeys(Password);
	 submit.click();
	 
	 
	 
 }
 public void goTo() {
	 driver.get("https://rahulshettyacademy.com/client/");
 }
}
