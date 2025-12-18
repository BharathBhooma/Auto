package utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Goldloan {


	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--inprivate");
		options.addArguments("--disable-notifications");
		EdgeDriver driver = new EdgeDriver(options);
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get("https://new-cp.gfau.augmont.com/");
		Thread.sleep(5);
		
		driver.findElement(By.cssSelector(".p-dialog-header-close-icon.p-icon")).click();
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".bg-white.rounded-xl.p-3.flex.items-start.justify-between")));
		driver.findElement(By.linkText("Log In / Sign Up")).click();
		//driver.switchTo().alert().dismiss();
		//
		driver.findElement(By.id("mobileNumber")).sendKeys("7307162252");
		driver.findElement(By.xpath("(//div[@class='col-span-12 ng-star-inserted'])[2]")).click();
	/*	WebElement popup = driver.findElement(By.cssSelector(".wrapper"));
		WebElement later = popup.findElement(By.id("deny"));
		later.click();*/
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@inputmode='tel'][1]")).sendKeys("1");
		driver.findElement(By.xpath("//input[@inputmode='tel'][2]")).sendKeys("2");
		driver.findElement(By.xpath("//input[@inputmode='tel'][3]")).sendKeys("3");
		driver.findElement(By.xpath("//input[@inputmode='tel'][4]")).sendKeys("4");
		driver.findElement(By.xpath("//input[@inputmode='tel'][5]")).sendKeys("5");
		driver.findElement(By.xpath("//input[@inputmode='tel'][6]")).sendKeys("6");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
		driver.findElement(By.xpath("//div[@class='col-span-12 ng-star-inserted']")).click();
	
		try {
		driver.findElement(By.xpath("//span[text()='Skip']")).click();
		System.out.println("skip clicked");
		}
		catch (NoSuchElementException e) {
			System.out.println("skip not shown moving");
		}
		WebElement dropdown = driver.findElement(By.xpath("//span[text()='Digital Gold ']"));
		dropdown.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[text()='Digital Silver'])[2]")).click();
		Thread.sleep(2000);
	js.executeScript("window.scrollBy(0,300)");
	Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Create SIP']")).click();
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,500)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[text()='Create SIP']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='text'])[1]")).sendKeys("ABCDE1234F");
		driver.findElement(By.xpath("(//input[@type='text'])[2]")).click();
		driver.findElement(By.xpath("//button[@aria-label='Choose Month']")).click();
		driver.findElement(By.xpath("//button[text()=' 2025 ']")).click();
		WebElement button = driver.findElement(By.cssSelector(".p-datepicker-prev-icon.p-icon"));
		for (int i = 0; i <3; i++) {
         button.click();
         Thread.sleep(1000);
         }
         driver.findElement(By.xpath("//span[text()=' 1999 ']")).click();
         driver.findElement(By.xpath("//span[text()=' May ']")).click();
         driver.findElement(By.xpath("//td[@aria-label='17']")).click();
		Thread.sleep(2000);
		js.executeScript("window.scrollBy(0,300)");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//span[@aria-label='Enter State']")).sendKeys("Tel");
		WebElement dropdown2 = driver.findElement(By.xpath("//span[text()='Telangana']"));
		dropdown2.click();
	//	dropdown2.sendKeys("Tela");
	//	dropdown2.click();
	//	select2.selectByContainsVisibleText("Telangana");
		driver.findElement(By.xpath("//span[text()='Enter City/District']")).click();
		driver.findElement(By.xpath("//span[text()='Hyderabad']")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("bharath@gmail.com");		
}
}

