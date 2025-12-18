package Bharath.Auto;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Spice {

	public static void main(String[]args) throws InterruptedException {
		WebDriver driver;
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("autosuggest")).sendKeys("IND");
		Thread.sleep(1000);
		driver.findElement(By.id("ui-id-4")).click();
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[@text='Chennai (MAA)']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("(//a[@text='Amritsar (ATQ)'])[2]")).click();
		driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
		String A = "catpcha 4 + 7 = ";
		String b=A.split(" ")[1];
		System.out.println(b);
		
		
		
	}
}
