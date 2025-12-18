package Pageobject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import RahulShettyAbstractcomponents.Abstractcomponents;

public class ProductCatalogue extends Abstractcomponents {
 public WebDriver driver;
 public ProductCatalogue(WebDriver driver) {
	 super(driver);
	 this.driver=driver;
	 PageFactory.initElements(driver, this);
 }
 
 @FindBy(css=".mb-3")
 List<WebElement> products;
 By productsBy =By.cssSelector(".mb-3");
 public List<WebElement> getProductList(){
	 waitforElementToAppear(productsBy);
		 return products;
	 }
	 
 }

//public void 