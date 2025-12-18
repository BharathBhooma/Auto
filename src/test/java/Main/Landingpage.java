package Main;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Landingpage {
	WebDriver driver;
	
	public Landingpage(WebDriver driver) {
		//Super(driver);
		this.driver = driver;
				PageFactory.initElements(driver, this);
				
				
				
				

	}

	@FindBy(id="userEmail")
	WebElement userEmail;
	@FindBy(id="userpassPassword")
	WebElement userPassword;
	@FindBy(id="login")
	WebElement submit;
	public void loginApplication(String email,String password) {
		userEmail.sendKeys(email);
		userPassword.sendKeys(password);
		submit.click();
	}
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/auth/login");
	}
	}

