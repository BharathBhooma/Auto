package Todoapp;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Components.Components;

public class logging extends Components {

	WebDriver driver;
	@FindBy (css="(todayToolbar-title)")
	WebElement Wait;
	By getStarted = By.id("actionButton");
	//By ButtonLocator = By.id("//span[contains(text(),'Get started')]");
	By Signin = By.xpath("//input[@type='email']");
	By next = By.id("idSIButton9");
	By password = By.id("passwordEntry");
	By submit = By.xpath("//button[@type='submit']");
	By cross = By.id("close-button");
	public logging(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	public void Goto() throws InterruptedException {
		driver.get("https://to-do.office.com/tasks/");

	driver.findElement(getStarted).click();
	Thread.sleep(2000);
	driver.findElement(Signin).sendKeys("junefork1234@outlook.com");
	driver.findElement(next).click();
	Thread.sleep(2000);
	//driver.findElement(password).click();
	driver.findElement(password).sendKeys("password131");
	driver.findElement(submit).click();
	driver.findElement(cross).click();
	
	
		
	}
	private WebElement waitForElementToAppear(WebElement wait2) {
		waitForElementToAppear(Wait);
		return Wait;
		
	}
}
