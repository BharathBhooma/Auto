package Todoapp;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Components.Components;

public class Task extends Components{

	WebDriver driver;


	By add = By.id("baseAddInput-addTask-today");
	By create = By.cssSelector(".baseAdd-button.taskcreation");
//	WebElement = By.xpath("(//span[@class='taskItemInfo-title'])");
	//String t_Name = "taskNew";

	@FindBy(xpath="//span[@class='taskItem-title']")
	List <WebElement> Task_Names;	
	public Task(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);		
	}
	
	public  boolean isButtonVisible(String buttonId) {
		try {
	        WebElement button = driver.findElement(By.cssSelector(buttonId));
	        boolean visible = button.isDisplayed();
	        //String buttonText = button.getText().trim();
	        if (visible) {
	            String buttonText = button.getText().trim();
 
	            if (!buttonText.isEmpty()) {
	                System.out.println("Button is visible with text: " + buttonText);
	            } else {
	                System.out.println("Button is visible, but has no visible text.");
	            }
	        } else {
	            System.out.println("Button is found but not visible.");
	        }
	        return visible;
	    } catch (NoSuchElementException e) {
	        System.out.println("The button with XPath " + buttonId + " does not exist on the page.");
	        return false;
	    }
		
		
    }
	
	public void addTask() {
		
		//driver.findElement(add).sendKeys("jug13");
		//driver.findElement(create).click();
		
	}

	
   public void Task_Names() throws InterruptedException {
	   JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
	   for(int i=0; i<Task_Names.size(); i++) {
		   String name = Task_Names.get(i).getText().split(" ")[0].trim();
		System.out.println(Task_Names.get(i).getText().split(" ")[0].trim());
		if(name.equals("hello"))
		  System.out.println("task is created");

		else {
           System.out.println("not created");
          
		   
	   }
	   
	   
		   
	   }
 
   }

}



	


