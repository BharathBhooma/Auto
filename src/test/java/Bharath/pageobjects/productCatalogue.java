package Bharath.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v133.page.Page;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Bharath.Abstractcomponents.AbstractComponents;

public class productCatalogue extends AbstractComponents{

	WebDriver driver;
	public productCatalogue(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".mb-3")
	List <WebElement> products;
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	
	By productsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".btn.w-10.rounded");
	By toastMessage = By.cssSelector("#toast-container");
	By Cart =By.xpath("//button[@routerlink='/dashboard/cart']");
	
	public List<WebElement> getProductList() {
		
		waitForElementToAppear(productsBy);
		return products;
		
	}
	public WebElement getProductByName(String productName) {
		for (int i = 0; i < products.size(); i++) {
			String name = products.get(i).getText().split(" ")[0].trim();
			System.out.println(productName);
			
			if (name.equalsIgnoreCase("Zara")) {
			 driver.findElement(addToCart).click();
			}
	}
		return null;
		
		
		
		}
	public WebElement addProductToCart(String productName) {
		
		WebElement  prod = getProductByName(productName);
		prod.findElement(addToCart).click();
		waitForElementToAppear(toastMessage);
		waitForElementToDisappear(spinner);
		return prod;
		
}
	public cartPage goToCart() {
		driver.findElement(Cart).click();
		return goToCart();
	}
}