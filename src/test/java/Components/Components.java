package Components;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Components {

	WebDriver driver;

	public Components(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		

		
		
	}
	public void Wait() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
	}
}

