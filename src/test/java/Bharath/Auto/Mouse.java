package Bharath.Auto;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class Mouse {
	EdgeDriver driver;
		@BeforeTest
		public void al() throws InterruptedException {
			 driver = new EdgeDriver();
			driver.get("https://www.google.com");
			driver.manage().window().maximize();
		}
		@Test
		public void h() throws InterruptedException {
			Actions a=new Actions(driver);
			Thread.sleep(2000);
	List <WebElement> t=	driver.findElements(By.cssSelector("._1XjE3T"));
	for(WebElement tt:t) {
		if(tt.getText().equalsIgnoreCase("Two Wheelers")) {
			a.moveToElement(driver.findElement(By.cssSelector("._1XjE3T"))).build().perform();
		}
	}
			
			
			//a.moveToElement(driver.findElement(By.xpath("/html/body/div[5]"))).build().perform();
			
		}

	}
