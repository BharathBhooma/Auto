package Bharath.Auto;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Addtocart {
	EdgeDriver driver;
	//String a=Cucumber,Brocli;

	@BeforeTest
	public void Addto() {
		driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		driver.manage().window().maximize();

	}

	@Test
	public void Ad() throws InterruptedException {
		String [] items = {"Cucumber","Brocolli"};
		List<WebElement> products = driver.findElements(By.cssSelector("h4.product-name"));
		for (int i=0;i<products.size();i++) {
			String name = products.get(i).getText().split("-")[0].trim();
			//String formattedname = name[0].trim();
			List<String> itemsNeededList = Arrays.asList(items);
			System.out.println(name);
			if (itemsNeededList.contains(name)) {
				
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();
				
	
				}

				

			}
		}
	}

