package practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class Amazon {

	@Test
	public void pai() throws InterruptedException {
		System.setProperty("webdriver.edge.driver", "C://Users//v-bbharath//Downloads//edgedriver_win64 (1)//msedgedriver.exe/");
		WebDriver driver;
		EdgeOptions options = new EdgeOptions();
	    options.addArguments("--inprivate");
	     driver = new EdgeDriver(options);
		//driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://google.com");
		
}
}

