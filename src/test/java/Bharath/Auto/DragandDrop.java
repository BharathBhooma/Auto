package Bharath.Auto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class DragandDrop {
	EdgeDriver driver;
	
@BeforeTest
public void DragandDrop() {
	driver = new EdgeDriver();
	driver.get("https://jqueryui.com/droppable/");
	driver.manage().window().maximize();
	
}

@Test
public void Drag() {
	driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));
	Actions a = new Actions(driver);
	WebElement Source = driver.findElement(By.id("draggable"));
	WebElement Target = driver.findElement(By.id("droppable"));
	a.dragAndDrop(Source, Target).build().perform();
	
	

	
}
@AfterTest
public void g() {
	driver.close();
}
}