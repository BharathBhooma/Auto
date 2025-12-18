package Bharath.Auto;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class incognito {
	@BeforeTest
public void priva () {
	
	WebDriver driver;
	EdgeOptions options = new EdgeOptions();
    options.addArguments("--inprivate");
     driver = new EdgeDriver(options);
	driver.get("https://google.com");
	
	
	
}
	@Test
	public void inn () {
		
	}
	
}
