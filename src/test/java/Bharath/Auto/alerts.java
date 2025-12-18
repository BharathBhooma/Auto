package Bharath.Auto;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class alerts {
	@BeforeTest
	public void al() throws InterruptedException {
		
		EdgeDriver driver = new EdgeDriver();
		System.setProperty("webdriver.edge.driver", "C://Users//v-bbharath//Downloads//edgedriver_win64 (1)//msedgedriver.exe/");
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.cssSelector("input[id='name']")).sendKeys("bhh");
		driver.findElement(By.id("confirmbtn")).click();
		Thread.sleep(2000);
		String S=driver.switchTo().alert().getText();
		System.out.println(S);
		driver.switchTo().alert().accept();
	}
 @Test 
public void aler() {
	 EdgeDriver driver = new EdgeDriver();
	 driver.findElement(By.cssSelector(".blinkingText")).click();
     Set<String> q=driver.getWindowHandles();
    Iterator<String> w=q.iterator();
    String parentid =w.next();
    String childid =w.next();
    driver.switchTo().window(childid);
    driver.quit();
}
}
