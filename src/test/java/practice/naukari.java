package practice;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class naukari {

	@Test
	public void nau() {
		System.setProperty("webdriver.edge.driver", "C://Users//v-bbharath//Downloads//edgedriver_win64 (1)//msedgedriver.exe/");
		EdgeOptions options = new EdgeOptions();
		options.addArguments("--inprivate");	
		EdgeDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.naukri.com/mnjuser/homepage");
		
	}
}
