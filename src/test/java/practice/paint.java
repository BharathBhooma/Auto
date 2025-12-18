package practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;


public class paint {
	
	@Test
	public void pai() throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "C://Users//v-bbharath//Downloads//edgedriver_win64 (1)//msedgedriver.exe/");
		WebDriver driver;
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://onlinepainttool.com/");
		Actions a = new Actions(driver);
	WebElement b=	driver.findElement(By.id("canvas_minipaint"));
	System.out.println(b.getLocation());
	Thread.sleep(2000);
int b_x=b.getLocation().x+70;
int b_y = b.getLocation().y+70;
	
	a.moveByOffset(b_x,b_y).clickAndHold().moveByOffset(100,0).moveByOffset(0, 100).moveByOffset(-100, 0).moveByOffset(0, -100).release().build().perform();
		
		
		
	}
	

}
