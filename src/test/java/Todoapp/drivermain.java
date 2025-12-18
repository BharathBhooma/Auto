package Todoapp;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class drivermain {
	
	public static String taskName;
	public static String Task;

	//@FindBy(xpath="//button[@class= 'taskItem-titleWrapper']/span")
	//static
	//List <WebElement> Task_Names;
	public static void main (String[] args) throws InterruptedException {
	
		WebDriver driver;
		
		EdgeOptions options = new EdgeOptions();
	    options.addArguments("--inprivate");
	     driver = new EdgeDriver(options);
	     driver.manage().window().maximize();
	     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	     logging run = new logging(driver);
	    
	     run.Goto();
	     Task t=new Task(driver);
	     Thread.sleep(3000);
	     t.isButtonVisible(".todayToolbar-title");
	     t.isButtonVisible(".date");
	     Thread.sleep(2000);
	     t.addTask();
	     Thread.sleep(2000);
	    t.Task_Names();
	    Thread.sleep(2000);
	     System.out.println(t.Task_Names);
	     
	    
	         
	}
	}
			
	

