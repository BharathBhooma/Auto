package Main;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class GoldLoan {
@Test
	 public void gold(){
		// TODO Auto-generated method stub

		System.setProperty("webdriver.edge.driver", "C:\\Users\\v-bbharath\\Downloads\\edgedriver_win64 (2)\\msedgedriver.exe");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--inprivate");
		EdgeDriver driver = new EdgeDriver(options);
		driver.manage().window().maximize();
		driver.get("https://new-cp.gfau.augmont.com/");
		driver.findElement(By.cssSelector(".p-dialog-header-close-icon.p-icon")).click();
		//driver.findElement(By.id("deny")).click();
		driver.findElement(By.linkText("Log In / Sign Up")).click();
		
		
		
		
	}

}
