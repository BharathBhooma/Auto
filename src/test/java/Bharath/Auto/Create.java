package Bharath.Auto;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Create {
	public static void main(String[] args) throws InterruptedException {
		EdgeDriver driver;
		 
		EdgeOptions options = new EdgeOptions();
		 driver = new EdgeDriver(options);	
			driver.get("https://rahulshettyacademy.com/AutomationPractice/");
			driver.manage().window().maximize();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			Thread.sleep(1000);
			js.executeScript("window.scrollBy(0,500)");
			Thread.sleep(2000);
			
	WebElement table=driver.findElement(By.id("product"));
	List<WebElement> allRows= table.findElements(By.tagName("tr"));
	System.out.println(allRows.size());
	//System.out.println(allRo);
	for(int i=0;i<allRows.size();i++) {
	//	List<WebElement> allcells =allRows.get(i).findElements(By.tagName("td"));
		System.out.println(allRows.get(i).getText());
	}
	}
}

		
//				for(int j=0;j<allcells.size();j++) { 
//					System.out.println(allcells.get(j).getText()+" "+allcells.get(j+1).getText()+" "+allcells.get(j+2).getText()+" ");
//				//	int IntegerVaue = Integer.parseInt(allcells.get(2).getText());
//					//if (IntegerVaue>25) {
//						//System.out.println(allcells.get(1).getText());
//						break;
//					}
//				}

			
			
			
			
			 
		 // WebDriver = new EdgeDriver(options);
		
	




