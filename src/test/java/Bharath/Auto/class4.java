package Bharath.Auto;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.edge.EdgeDriver;

public class class4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EdgeDriver driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)");
		WebElement Table = driver.findElement(By.cssSelector(".tableFixHead"));
	//	js.executeScript("arguments[0].scrollTop += 200;", Table); 
		//js.executeScript("document.querySelector('.tableFixHead').scrollTop=500)");
		List<WebElement> values = driver.findElements(By.cssSelector(".table-display td:nth-child(3)"));
		int sum =0;
		for (int i=0; i<values.size();i++) {
			sum = sum + Integer.parseInt(values.get(i).getText());
			
		}
		System.out.println(sum);

	}

}
