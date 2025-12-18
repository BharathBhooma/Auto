package Main;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class IRCTC {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		 EdgeOptions options = new EdgeOptions(); 
		 options.setExperimentalOption("debuggerAddress", "localhost:9292");
		 EdgeDriver driver = new EdgeDriver(options);
		 System.out.println(driver.getTitle());
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	WebElement search=	 driver.findElement(By.xpath("(//input[@role='searchbox'])[1]"));
	search.click();
	search.sendKeys("Jamikunta");
	//driver.findElement(By.cssSelector(".ng-tns-c68-8.ui-autocomplete.ui-widget")).click();
	Actions actions = new Actions(driver);
	actions.sendKeys(Keys.ARROW_DOWN)
    .sendKeys(Keys.ARROW_DOWN).sendKeys(Keys.ENTER)
    .perform();
	WebElement To =	 driver.findElement(By.xpath("(//input[@role='searchbox'])[2]"));
	To.click();
	To.sendKeys("Secunderabad");
actions.sendKeys(Keys.ARROW_DOWN).
sendKeys(Keys.ENTER).perform();
driver.findElement(By.id("journeyQuota")).click();
driver.findElement(By.xpath("//span[text()='TATKAL']")).click();
driver.findElement(By.xpath("(//span/input)[3]")).click();
driver.findElement(By.xpath("//a[text()='19']")).click();

	}

}
