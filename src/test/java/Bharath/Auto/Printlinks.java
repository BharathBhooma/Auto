package Bharath.Auto;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class Printlinks {

	public static void main (String[] args) throws InterruptedException {
		EdgeDriver driver = new EdgeDriver();
		driver.get("http://qaclickacademy.com/practice.php");
		System.out.println(driver.findElements(By.tagName("a")).size());
		WebElement footer = driver.findElement(By.id("gf-BIG"));
		System.out.println(footer.findElements(By.tagName("a")).size());
		WebElement column = driver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(column.findElements(By.tagName("a")).size());
		for(int i=1;i<column.findElements(By.tagName("a")).size();i++) {
		String clickonlinkTab=	Keys.chord(Keys.CONTROL, Keys.ENTER );
		column.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
		Thread.sleep(5000L);
		
		}
		Set<String> abc =driver.getWindowHandles();
		Iterator<String> it =abc.iterator();
		while(it.hasNext()){
			driver.switchTo().window(it.next());
			System.out.println(driver.getTitle());
	}
	}
}


