package Bharath.Auto;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeGroups;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class practice {
EdgeDriver driver;
@BeforeTest

public void pract() {
	driver = new EdgeDriver();
	driver.get("https://rahulshettyacademy.com/locatorspractice/");
	driver.manage().window().maximize();
	
}

@Test(dataProvider = ("getData"))
public void pra(String userName, String password) throws InterruptedException {
	driver.findElement(By.id("inputUsername")).sendKeys(userName);
	driver.findElement(By.cssSelector("input[type='password']")).sendKeys(password);
	driver.findElement(By.id("chkboxOne")).click();
	driver.findElement(By.id("chkboxTwo")).click();
	driver.findElement(By.cssSelector(".submit.signInBtn")).click();
	Thread.sleep(2000);
	String text1 = driver.findElement(By.cssSelector(".error")).getText();
	System.out.println(text1);
	//rahul password
	String text2=driver.findElement(By.cssSelector("//p[contains(text(),'You are successfully logged in.')]")).getText();
	System.out.println(text2);
}

   @DataProvider
   public Object[][] getData() {
	   Object[][] data = new Object[3][2];
			   data[0][0] = "1st user";
	           data[0][1] = "1st pass";
	           data[1][0]="hbj";
	           data[1][1]="hb";
	           data[2][0]="rahulshettyacademy";
	           data[2][1]="rahulshettyacademy";
	           
			return data;
   
			   
   }
}
