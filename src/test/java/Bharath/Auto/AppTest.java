package Bharath.Auto;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AppTest {
	public WebDriver driver;
	   @BeforeTest 	
	public void n() {
		 driver = new EdgeDriver();
		
	driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
	driver.manage().window().maximize();
    
	
	}
	   /*
	   @Test
	   public void hd() throws InterruptedException {
		   
		   driver.findElement(By.id("divpaxinfo")).click();
		   Thread.sleep(1000);
		   for(int i=0;i<=4;i++) {
			   
			  driver.findElement(By.id("hrefIncAdt")).click(); 
			
		   }
		   driver.findElement(By.id("btnclosepaxoption")).click();
		 String B = driver.findElement(By.id("divpaxinfo")).getText();
		 System.out.println(B);
		 Assert.assertEquals(B, "6 Adult");
		  

		   
	   }
	   @Test
	   public void DropDown() throws InterruptedException
	   {
		 WebElement staticDropdown = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));
		 Select Dropdown = new Select(staticDropdown);
		 Thread.sleep(2000);
		 Dropdown.selectByIndex(2);
		 String C = driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency")).getText();
		 System.out.println(C);
		 WebElement selectedOption = Dropdown.getFirstSelectedOption();
		 System.out.println("Selected option: " + selectedOption.getText());
	   
			
	   
		  
	   }

	  @Test 
	  public void Auto() throws InterruptedException {
		  
		  driver.findElement(By.xpath("//*[@id=\"autosuggest\"]")).sendKeys("ind");
		  Thread.sleep(3000);
		  List<WebElement> options =driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		  for(WebElement option :options)
		
		  {
	  if(option.getText().equalsIgnoreCase("India"))
	  {
		option.click();
		  break;
	  }
	  
	  
		  }
	  }
	  */
	  @Test (priority = 0)
	  
	  public void windowshandling() {
		 String text= driver.getTitle();  
		 System.out.println(text);
		 driver.findElement(By.partialLinkText("QA Meetup with Rahul Shetty")).click();
	Set<String> q=driver.getWindowHandles();
	Iterator<String> w=q.iterator();
	String parentid= w.next();
	String childid=w.next();
	driver.switchTo().window(childid);
	 String text1= driver.getTitle();  
	 System.out.println(text1);
	
	
	  }
	  @AfterTest
	  public void hg() {
		  driver.close();
	  }
		  
	
	  }


