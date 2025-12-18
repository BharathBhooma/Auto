package Bharath.Auto;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import org.apache.commons.io.FileUtils;

public class Screenshot {
	EdgeDriver driver;

	@BeforeTest
	public void Screensh() {
		driver = new EdgeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
	}

	@Test
	public void Screen() throws InterruptedException, IOException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");

		Thread.sleep(3000);
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src, new File("C:\\Users\\v-bbharath\\OneDrive - Microsoft\\Desktopscreenshot.png"));

		// FileUtils.copyFile(src,new File("C:\\Users\\v-bbharath\\OneDrive -
		// Microsoft\\Desktop"));
		
		//div[class='tableFixHead']
				
			WebElement table= driver.findElement(By.id("product"));
			// Get all rows in the table
	        List<WebElement> allRows = table.findElements(By.tagName("tr"));
	       System.out.println(allRows.size());
	       for(int i=0; i<allRows.size(); i++) {
	    	   //System.out.println(allRows.get(i).getText());
	    	   List<WebElement> cells = allRows.get(i).findElements(By.tagName("td"));
	    	  for(int j=0; j<cells.size();j++) {
	    		  if(cells.get(0).getText().trim().equalsIgnoreCase("Rahul Shetty")) {	
	    			 // String a =cells.get(2).getText();
	    			  int integerValue = Integer.parseInt(cells.get(2).getText());
	  				if(integerValue>25) {
	  						
	    		  System.out.println(cells.get(1).getText());
	    		  break;
	    	  }
	    	   
	    		//  int[] numbers = {10, 28, 18, 46, 31};
	    		  
	    		 
	    	  }
	    	  
	    	   
	       }

	     
	        	

	       }
	}
}

		

